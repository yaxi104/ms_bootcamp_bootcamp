package co.com.reactive.usecase.bootcamp;

import co.com.reactive.model.bootcamp.BootcampCapacity;
import co.com.reactive.model.bootcamp.BootcampRequest;
import co.com.reactive.model.bootcamp.gateways.IBootcampRepository;
import co.com.reactive.model.bootcamp.gateways.ICapacityBootcampServiceClient;
import co.com.reactive.usecase.bootcamp.exception.BootcampAlreadyExistsException;
import co.com.reactive.usecase.bootcamp.utils.BootcampFactory;
import co.com.reactive.usecase.bootcamp.utils.ValidateRequest;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

import java.util.List;

public class BootcampUseCase {

    private final IBootcampRepository bootcampRepository;
    private final ICapacityBootcampServiceClient capacityBootcampServiceClient;

    public BootcampUseCase(IBootcampRepository bootcampRepository,
                           ICapacityBootcampServiceClient capacityBootcampServiceClient) {
        this.bootcampRepository = bootcampRepository;
        this.capacityBootcampServiceClient = capacityBootcampServiceClient;
    }

    public Mono<Void> saveBootcamp(Mono<BootcampRequest> bootcampRequestMono) {
        return bootcampRequestMono
                .flatMap(request ->
                        ValidateRequest.validateCapacityRequest(request)
                                .then(bootcampRepository.existsByName(request.getName())
                                        .flatMap(exists -> {
                                            if (Boolean.TRUE.equals(exists)) {
                                                return Mono.error(new BootcampAlreadyExistsException());
                                            }
                                            return Mono.just(request);
                                        })
                                )
                )
                .flatMap(request ->
                        BootcampFactory.toBootcampDomainReactive(request)
                                .flatMap(bootcamp -> {
                                    List<Long> capacitiesIds = request.getCapacitiesIds();

                                    return bootcampRepository.saveBootcamp(bootcamp)
                                            .flatMap(savedBootcamp -> {
                                                List<BootcampCapacity> relations = capacitiesIds.stream()
                                                        .map(capacityId -> new BootcampCapacity(capacityId, savedBootcamp.getId()))
                                                        .toList();

                                                return capacityBootcampServiceClient
                                                        .createBootcampCapacityRelations(Flux.fromIterable(relations));
                                            });
                                })
                );
    }
}
