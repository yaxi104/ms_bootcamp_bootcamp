package co.com.reactive.model.bootcamp.gateways;

import co.com.reactive.model.bootcamp.BootcampCapacity;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

public interface ICapacityBootcampServiceClient {
    Mono<Void> createBootcampCapacityRelations(Flux<BootcampCapacity> relations);

}
