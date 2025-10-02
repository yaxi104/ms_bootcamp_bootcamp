package co.com.reactive.api;

import co.com.reactive.usecase.bootcamp.BootcampUseCase;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.reactive.WebFluxTest;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.MediaType;
import org.springframework.test.context.ContextConfiguration;
import org.springframework.test.web.reactive.server.WebTestClient;
import reactor.core.publisher.Mono;

import static org.mockito.ArgumentMatchers.any;

@ContextConfiguration(classes = {RouterRest.class, RouterRestTest.HandlerTestConfig.class})
@WebFluxTest
class RouterRestTest {

    @Autowired
    private WebTestClient webTestClient;

    @Test
    void testListenPOSTUseCase() {
        webTestClient.post()
                .uri("/api/v1/bootcamp")
                .contentType(MediaType.APPLICATION_JSON)
                .bodyValue("{}")
                .exchange()
                .expectStatus().isCreated()
                .expectBody().isEmpty();
    }

    @Configuration
    static class HandlerTestConfig {
        @Bean
        public BootcampUseCase bootcampUseCase() {
            BootcampUseCase mockUseCase = Mockito.mock(BootcampUseCase.class);
            Mockito.when(mockUseCase.saveBootcamp(any())).thenReturn(Mono.empty());
            return mockUseCase;
        }

        @Bean
        public Handler handler(BootcampUseCase bootcampUseCase) {
            return new Handler(bootcampUseCase);
        }
    }
}