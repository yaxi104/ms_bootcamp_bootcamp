package co.com.reactive.usecase.bootcamp;

import co.com.reactive.model.bootcamp.Bootcamp;
import co.com.reactive.model.bootcamp.BootcampRequest;
import co.com.reactive.model.bootcamp.gateways.IBootcampRepository;
import co.com.reactive.model.bootcamp.gateways.ICapacityBootcampServiceClient;
import co.com.reactive.usecase.bootcamp.exception.BootcampAlreadyExistsException;
import org.junit.jupiter.api.Test;
import reactor.core.publisher.Mono;
import reactor.test.StepVerifier;

import java.time.LocalDateTime;
import java.util.List;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

class BootcampUseCaseTest {

    @Test
    void saveBootcampSuccessTest() {
        IBootcampRepository bootcampRepository = mock(IBootcampRepository.class);
        ICapacityBootcampServiceClient capacityClient = mock(ICapacityBootcampServiceClient.class);
        BootcampUseCase useCase = new BootcampUseCase(bootcampRepository, capacityClient);

        BootcampRequest request = new BootcampRequest();
        request.setName("Java Bootcamp");
        request.setDescription("Backend training");
        request.setDateLauncher("2025-10-10 10:00:00");
        request.setDuration(30);
        request.setCapacitiesIds(List.of(1L, 2L));

        Bootcamp bootcamp = new Bootcamp();
        bootcamp.setId(100L);
        bootcamp.setName(request.getName());
        bootcamp.setDescription(request.getDescription());
        bootcamp.setDateLauncher(LocalDateTime.now().plusDays(1));
        bootcamp.setDuration(request.getDuration());

        when(bootcampRepository.existsByName(request.getName())).thenReturn(Mono.just(false));
        when(bootcampRepository.saveBootcamp(any())).thenReturn(Mono.just(bootcamp));
        when(capacityClient.createBootcampCapacityRelations(any())).thenReturn(Mono.empty());

        Mono<Void> result = useCase.saveBootcamp(Mono.just(request));

        StepVerifier.create(result)
                .verifyComplete();

        verify(bootcampRepository).existsByName(request.getName());
        verify(bootcampRepository).saveBootcamp(any());
        verify(capacityClient).createBootcampCapacityRelations(any());
    }

    @Test
    void saveBootcampAlreadyExistsTest() {
        IBootcampRepository bootcampRepository = mock(IBootcampRepository.class);
        ICapacityBootcampServiceClient capacityClient = mock(ICapacityBootcampServiceClient.class);
        BootcampUseCase useCase = new BootcampUseCase(bootcampRepository, capacityClient);

        BootcampRequest request = new BootcampRequest();
        request.setName("Java Bootcamp");
        request.setDateLauncher("2025-10-10 10:00:00");
        request.setDescription("Description test");
        request.setDuration(8);
        request.setCapacitiesIds(List.of(1L, 2L));

        when(bootcampRepository.existsByName(request.getName())).thenReturn(Mono.just(true));

        Mono<Void> result = useCase.saveBootcamp(Mono.just(request));

        StepVerifier.create(result)
                .expectError(BootcampAlreadyExistsException.class)
                .verify();

        verify(bootcampRepository).existsByName(request.getName());
        verify(bootcampRepository, never()).saveBootcamp(any());
        verify(capacityClient, never()).createBootcampCapacityRelations(any());
    }
}