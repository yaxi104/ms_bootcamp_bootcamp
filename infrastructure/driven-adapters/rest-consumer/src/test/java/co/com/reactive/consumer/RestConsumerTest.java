package co.com.reactive.consumer;

import co.com.reactive.model.bootcamp.BootcampCapacity;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Answers;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import org.springframework.web.reactive.function.BodyInserter;
import org.springframework.web.reactive.function.client.WebClient;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;
import reactor.test.StepVerifier;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

class RestConsumerTest {

    @Mock(answer = Answers.RETURNS_DEEP_STUBS)
    private WebClient mockWebClient;

    @Mock
    private WebClient.RequestBodyUriSpec requestBodyUriSpec;

    @Mock
    private WebClient.RequestBodySpec requestBodySpec;

    @Mock
    private WebClient.RequestHeadersSpec<?> requestHeadersSpec;

    @Mock
    private WebClient.ResponseSpec responseSpec;

    @InjectMocks
    private RestConsumer restConsumer;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
    }

//    @Test
//    void createCapacityTechnologyRelationsSuccess() {
//        BootcampCapacity relation1 = new BootcampCapacity(1L, 100L);
//        BootcampCapacity relation2 = new BootcampCapacity(2L, 101L);
//
//        when(mockWebClient.post()).thenReturn(requestBodyUriSpec);
//        when(requestBodyUriSpec.uri("/capacity/bootcamp")).thenReturn(requestBodySpec);
//        when(requestBodySpec.body(any(BodyInserter.class))).thenReturn(requestHeadersSpec);
//        when(requestHeadersSpec.retrieve()).thenReturn(responseSpec);
//        when(responseSpec.bodyToMono(Void.class)).thenReturn(Mono.empty());
//
//        Mono<Void> result = restConsumer.createBootcampCapacityRelations(Flux.just(relation1, relation2));
//
//        StepVerifier.create(result)
//                .verifyComplete();
//
//        verify(mockWebClient).post();
//        verify(requestBodyUriSpec).uri("/capacity/bootcamp");
//        verify(requestBodySpec).body(any(BodyInserter.class));
//        verify(requestHeadersSpec).retrieve();
//        verify(responseSpec).bodyToMono(Void.class);
//    }
//
//    @Test
//    void createCapacityTechnologyRelationsError() {
//        BootcampCapacity relation = new BootcampCapacity(1L, 100L);
//
//        when(mockWebClient.post()).thenReturn(requestBodyUriSpec);
//        when(requestBodyUriSpec.uri("/capacity/bootcamp")).thenReturn(requestBodySpec);
//        when(requestBodySpec.body(any(BodyInserter.class))).thenReturn(requestHeadersSpec);
//        when(requestHeadersSpec.retrieve()).thenReturn(responseSpec);
//        when(responseSpec.bodyToMono(Void.class)).thenReturn(Mono.error(new RuntimeException("Failed")));
//
//        Mono<Void> result = restConsumer.createBootcampCapacityRelations(Flux.just(relation));
//
//        StepVerifier.create(result)
//                .expectError(RuntimeException.class)
//                .verify();
//
//        verify(mockWebClient).post();
//        verify(requestBodyUriSpec).uri("/capacity/bootcamp");
//        verify(requestBodySpec).body(any(BodyInserter.class));
//        verify(requestHeadersSpec).retrieve();
//        verify(responseSpec).bodyToMono(Void.class);
//    }

}