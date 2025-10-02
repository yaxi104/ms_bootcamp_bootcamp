package co.com.reactive.usecase.bootcamp.utils;

import co.com.reactive.usecase.bootcamp.exception.BadRequestException;
import org.junit.jupiter.api.Test;
import reactor.test.StepVerifier;

import java.lang.reflect.Constructor;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

import static org.junit.jupiter.api.Assertions.assertNotNull;

class DateHelperTest {

    private static final DateTimeFormatter FORMATTER = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");

    @Test
    void constructorIsPrivate() throws Exception {
        Constructor<DateHelper> constructor = DateHelper.class.getDeclaredConstructor();
        constructor.setAccessible(true);

        DateHelper instance = constructor.newInstance();
        assertNotNull(instance);
    }

    @Test
    void shouldConvertValidFutureDate() {
        String validDateStr = LocalDateTime.now().plusDays(1).format(FORMATTER);

        StepVerifier.create(DateHelper.validateAndConvertReactive(validDateStr))
                .expectNextMatches(date -> date.isAfter(LocalDateTime.now()))
                .verifyComplete();
    }

    @Test
    void shouldFailOnPastDate() {
        String pastDateStr = LocalDateTime.now().minusDays(1).format(FORMATTER);

        StepVerifier.create(DateHelper.validateAndConvertReactive(pastDateStr))
                .expectError(BadRequestException.class)
                .verify();
    }

    @Test
    void shouldFailOnInvalidFormat() {
        String invalidFormat = "2025/10/01 18:30:00"; // incorrect format

        StepVerifier.create(DateHelper.validateAndConvertReactive(invalidFormat))
                .expectError(BadRequestException.class)
                .verify();
    }
}
