package co.com.reactive.usecase.bootcamp.utils;


import co.com.reactive.model.bootcamp.BootcampRequest;
import co.com.reactive.usecase.bootcamp.exception.BadRequestException;
import reactor.core.publisher.Mono;

import java.util.List;

import static co.com.reactive.usecase.bootcamp.utils.Constants.MAX_SIZE_CAPACITY;

public class ValidateRequest {

    private ValidateRequest() {
    }

    public static Mono<Void> checkNotBlank(String value) {
        if (value == null || value.trim().isEmpty()) {
            return Mono.error(new BadRequestException());
        }
        return Mono.empty();
    }

    public static Mono<Void> checkNotNullInteger(Integer value) {
        if (value == null || value < 0) {
            return Mono.error(new BadRequestException());
        }
        return Mono.empty();
    }

    public static Mono<Void> checkId(Long value) {
        if (value == null || value <= 0) {
            return Mono.error(new BadRequestException());
        }
        return Mono.empty();
    }

    public static Mono<Void> checkCapacities(List<Long> capacities) {
        if (capacities == null || capacities.isEmpty() || capacities.size() > MAX_SIZE_CAPACITY) {
            return Mono.error(new BadRequestException());
        }

        long uniqueCount = capacities.stream().distinct().count();
        if (uniqueCount != capacities.size()) {
            return Mono.error(new BadRequestException());
        }

        return Mono.empty();
    }

    public static Mono<Void> validateCapacityRequest(BootcampRequest request) {
        return checkNotBlank(request.getName())
                .then(checkNotBlank(request.getDescription()))
                .then(checkNotBlank(request.getDateLauncher()))
                .then(checkNotNullInteger(request.getDuration()))
                .then(checkCapacities(request.getCapacitiesIds()));
    }
}