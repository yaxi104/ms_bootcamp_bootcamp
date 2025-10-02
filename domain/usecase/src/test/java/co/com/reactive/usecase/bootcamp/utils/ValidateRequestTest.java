package co.com.reactive.usecase.bootcamp.utils;

import co.com.reactive.model.bootcamp.BootcampRequest;
import co.com.reactive.usecase.bootcamp.exception.BadRequestException;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.NullAndEmptySource;
import org.junit.jupiter.params.provider.NullSource;
import org.junit.jupiter.params.provider.ValueSource;
import reactor.test.StepVerifier;

import java.lang.reflect.Constructor;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertNotNull;

class ValidateRequestTest {

    @Test
    void constructorIsPrivate() throws Exception {
        Constructor<ValidateRequest> constructor = ValidateRequest.class.getDeclaredConstructor();
        constructor.setAccessible(true);

        ValidateRequest instance = constructor.newInstance();
        assertNotNull(instance);
    }

    @Test
    void checkNotBlankSuccessTest() {
        StepVerifier.create(ValidateRequest.checkNotBlank("Java Bootcamp"))
                .verifyComplete();
    }

    @ParameterizedTest
    @NullAndEmptySource
    void checkNotBlankFailTest(String arg) {
        StepVerifier.create(ValidateRequest.checkNotBlank(arg))
                .expectError(BadRequestException.class)
                .verify();
    }

    @Test
    void checkNotNullIntegerSuccessTest() {
        StepVerifier.create(ValidateRequest.checkNotNullInteger(10))
                .verifyComplete();
    }

    @ParameterizedTest
    @NullSource
    @ValueSource(ints = {-5})
    void checkNotNullIntegerFailTest(Integer arg) {
        StepVerifier.create(ValidateRequest.checkNotNullInteger(arg))
                .expectError(BadRequestException.class)
                .verify();
    }

    @Test
    void checkIdSuccessTest() {
        StepVerifier.create(ValidateRequest.checkId(1L))
                .verifyComplete();
    }

    @ParameterizedTest
    @NullSource
    @ValueSource(longs = {0, -5})
    void checkIdFailTest(Long arg) {
        StepVerifier.create(ValidateRequest.checkId(arg))
                .expectError(BadRequestException.class)
                .verify();
    }

    @Test
    void checkCapacitiesSuccessTest() {
        StepVerifier.create(ValidateRequest.checkCapacities(List.of(1L, 2L, 3L)))
                .verifyComplete();
    }

    @Test
    void checkCapacitiesFailOnNullOrEmpty() {
        StepVerifier.create(ValidateRequest.checkCapacities(null))
                .expectError(BadRequestException.class)
                .verify();

        StepVerifier.create(ValidateRequest.checkCapacities(List.of()))
                .expectError(BadRequestException.class)
                .verify();
    }

    @Test
    void checkCapacitiesFailOnDuplicates() {
        StepVerifier.create(ValidateRequest.checkCapacities(List.of(1L, 2L, 2L)))
                .expectError(BadRequestException.class)
                .verify();
    }

    @Test
    void checkCapacitiesFailOnExceedingMaxSize() {
        List<Long> tooManyIds = List.of(1L, 2L, 3L, 4L, 5L, 6L);
        StepVerifier.create(ValidateRequest.checkCapacities(tooManyIds))
                .expectError(BadRequestException.class)
                .verify();
    }

    @Test
    void validateCapacityRequestSuccessTest() {
        BootcampRequest request = new BootcampRequest(
                "Java Bootcamp",
                "Backend training",
                "2025-10-10 10:00:00",
                30,
                List.of(1L, 2L)
        );

        StepVerifier.create(ValidateRequest.validateCapacityRequest(request))
                .verifyComplete();
    }

    @Test
    void validateCapacityRequestFailOnInvalidFields() {
        BootcampRequest request = new BootcampRequest(
                "",
                "Backend training",
                "2025-10-10 10:00:00",
                30,
                List.of(1L, 2L)
        );

        StepVerifier.create(ValidateRequest.validateCapacityRequest(request))
                .expectError(BadRequestException.class)
                .verify();
    }
}
