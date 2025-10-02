package co.com.reactive.usecase.bootcamp.utils;

import co.com.reactive.model.bootcamp.BootcampRequest;
import co.com.reactive.usecase.bootcamp.exception.BadRequestException;
import org.junit.jupiter.api.Test;
import reactor.test.StepVerifier;

import java.lang.reflect.Constructor;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

import static org.junit.jupiter.api.Assertions.assertNotNull;

class BootcampFactoryTest {
    private static final DateTimeFormatter FORMATTER = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");

    @Test
    void constructorIsPrivate() throws Exception {
        Constructor<BootcampFactory> constructor = BootcampFactory.class.getDeclaredConstructor();
        constructor.setAccessible(true);

        BootcampFactory instance = constructor.newInstance();
        assertNotNull(instance);
    }

    @Test
    void toBootcampDomainReactiveSuccessTest() {
        BootcampRequest request = new BootcampRequest();
        request.setName("Java Bootcamp");
        request.setDescription("Backend training");
        request.setDateLauncher(LocalDateTime.now().plusDays(1).format(FORMATTER));
        request.setDuration(30);

        var resultMono = BootcampFactory.toBootcampDomainReactive(request);

        StepVerifier.create(resultMono)
                .expectNextMatches(bootcamp ->
                        bootcamp.getName().equals("Java Bootcamp") &&
                                bootcamp.getDescription().equals("Backend training") &&
                                bootcamp.getDuration() == 30 &&
                                bootcamp.getDateLauncher().isAfter(LocalDateTime.now())
                )
                .verifyComplete();
    }

    @Test
    void toBootcampDomainReactive_shouldFailOnInvalidDate() {
        BootcampRequest request = new BootcampRequest();
        request.setName("Expired Bootcamp");
        request.setDescription("Old training");
        request.setDateLauncher(LocalDateTime.now().minusDays(1).format(FORMATTER));
        request.setDuration(15);

        var resultMono = BootcampFactory.toBootcampDomainReactive(request);

        StepVerifier.create(resultMono)
                .expectError(BadRequestException.class)
                .verify();
    }
}
