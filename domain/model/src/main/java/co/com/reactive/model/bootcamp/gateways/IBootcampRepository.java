package co.com.reactive.model.bootcamp.gateways;

import co.com.reactive.model.bootcamp.Bootcamp;
import reactor.core.publisher.Mono;

public interface IBootcampRepository {
    Mono<Bootcamp> saveBootcamp(Bootcamp bootcamp);

    Mono<Boolean> existsByName(String name);
}
