package co.com.reactive.api;

import co.com.reactive.model.bootcamp.BootcampRequest;
import co.com.reactive.usecase.bootcamp.BootcampUseCase;
import org.junit.jupiter.api.Test;
import org.springframework.http.HttpMethod;
import org.springframework.http.MediaType;
import org.springframework.mock.web.reactive.function.server.MockServerRequest;
import org.springframework.web.reactive.function.server.ServerResponse;
import reactor.core.publisher.Mono;

import java.net.URI;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

class HandlerTest {

    @Test
    void listenPOSTBootcampUseCaseTest() {
        BootcampUseCase useCase = mock(BootcampUseCase.class);
        when(useCase.saveBootcamp(any())).thenReturn(Mono.empty());

        Handler handler = new Handler(useCase);

        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
        String futureDate = LocalDateTime.now().plusDays(2).format(formatter);
        BootcampRequest bootcampRequest = new BootcampRequest();
        bootcampRequest.setName("name");
        bootcampRequest.setDescription("descripcion");
        bootcampRequest.setDateLauncher(futureDate);
        bootcampRequest.setDuration(8);
        bootcampRequest.setCapacitiesIds(List.of(1L, 2L));
        MockServerRequest request = MockServerRequest.builder()
                .method(HttpMethod.POST)
                .uri(URI.create("/api/v1/bootcamp"))
                .header("Content-Type", MediaType.APPLICATION_JSON_VALUE)
                .body(Mono.just(bootcampRequest));

        Mono<ServerResponse> responseMono = handler.listenPOSTBootcampUseCase(request);

        ServerResponse response = responseMono.block();

        assertThat(response).isNotNull();
        assertThat(response.statusCode().value()).isEqualTo(201);
    }

}