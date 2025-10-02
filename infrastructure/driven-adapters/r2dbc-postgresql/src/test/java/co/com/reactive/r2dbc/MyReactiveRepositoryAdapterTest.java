package co.com.reactive.r2dbc;

import co.com.reactive.model.bootcamp.Bootcamp;
import co.com.reactive.r2dbc.entities.BootcampEntity;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.reactivecommons.utils.ObjectMapper;
import reactor.core.publisher.Mono;
import reactor.test.StepVerifier;

import java.time.LocalDateTime;

import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class MyReactiveRepositoryAdapterTest {

    @InjectMocks
    MyReactiveRepositoryAdapter repositoryAdapter;

    @Mock
    MyReactiveRepository repository;

    @Mock
    ObjectMapper mapper;

    @Test
    void saveBootcampTest() {
        Bootcamp bootcamp = new Bootcamp(1L, "Arquitectura de microservicios", "Capacidad para diseñar e implementar microservicios", LocalDateTime.now().plusDays(1), 8);
        BootcampEntity bootcampEntity = new BootcampEntity(1L, bootcamp.getName(), bootcamp.getDescription(), LocalDateTime.now().plusDays(1), 8);

        when(mapper.map(bootcamp, BootcampEntity.class)).thenReturn(bootcampEntity);
        when(repository.save(bootcampEntity)).thenReturn(Mono.just(bootcampEntity));
        when(mapper.map(bootcampEntity, Bootcamp.class)).thenReturn(bootcamp);

        Mono<Bootcamp> result = repositoryAdapter.saveBootcamp(bootcamp);

        StepVerifier.create(result)
                .expectNext(bootcamp)
                .verifyComplete();

        verify(mapper).map(bootcamp, BootcampEntity.class);
        verify(mapper).map(bootcampEntity, Bootcamp.class);
        verify(repository).save(bootcampEntity);
    }

    @Test
    void existsByNameTest() {
        when(repository.existsByName("Name")).thenReturn(Mono.just(true));

        Mono<Boolean> result = repositoryAdapter.existsByName("Name");

        StepVerifier.create(result)
                .expectNext(true)
                .verifyComplete();
    }

}
