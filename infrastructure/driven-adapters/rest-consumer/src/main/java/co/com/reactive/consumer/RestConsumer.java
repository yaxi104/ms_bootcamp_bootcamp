package co.com.reactive.consumer;

import co.com.reactive.model.bootcamp.BootcampCapacity;
import co.com.reactive.model.bootcamp.gateways.ICapacityBootcampServiceClient;
import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@Service
@RequiredArgsConstructor
public class RestConsumer implements ICapacityBootcampServiceClient {
    private final WebClient client;

    @Override
    @CircuitBreaker(name = "createCapacityBootcamp")
    public Mono<Void> createBootcampCapacityRelations(Flux<BootcampCapacity> relations) {
        return relations
                .map(domain -> new CapacityBootcampRequest(domain.getCapacityId(), domain.getBootcampId()))
                .collectList()
                .flatMap(requestList ->
                        client.post()
                                .uri("/bootcamp")
                                .bodyValue(requestList)
                                .retrieve()
                                .onStatus(status -> status.is4xxClientError() || status.is5xxServerError(),
                                        response -> response.bodyToMono(String.class)
                                                .then(Mono.error(new RuntimeException("Error al enviar relaciones")))
                                )
                                .bodyToMono(Void.class)
                );
    }

}