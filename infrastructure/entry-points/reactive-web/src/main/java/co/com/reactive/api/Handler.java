package co.com.reactive.api;

import co.com.reactive.model.bootcamp.BootcampRequest;
import co.com.reactive.usecase.bootcamp.BootcampUseCase;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;
import org.springframework.web.reactive.function.server.ServerRequest;
import org.springframework.web.reactive.function.server.ServerResponse;
import reactor.core.publisher.Mono;

@Component
@RequiredArgsConstructor
public class Handler {
    private final BootcampUseCase bootcampUseCase;

    public Mono<ServerResponse> listenPOSTBootcampUseCase(ServerRequest serverRequest) {
        return serverRequest.bodyToMono(BootcampRequest.class)
                .flatMap(bootcampRequest ->
                        bootcampUseCase.saveBootcamp(Mono.just(bootcampRequest))
                                .then(ServerResponse.status(201).build())
                );
    }

}
