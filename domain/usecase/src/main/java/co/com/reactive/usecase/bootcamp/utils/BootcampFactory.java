package co.com.reactive.usecase.bootcamp.utils;

import co.com.reactive.model.bootcamp.Bootcamp;
import co.com.reactive.model.bootcamp.BootcampRequest;
import reactor.core.publisher.Mono;

public class BootcampFactory {

    private BootcampFactory() {
    }

    public static Mono<Bootcamp> toBootcampDomainReactive(BootcampRequest request) {
        return DateHelper.validateAndConvertReactive(request.getDateLauncher())
                .map(validDate -> {
                    Bootcamp bootcamp = new Bootcamp();
                    bootcamp.setName(request.getName());
                    bootcamp.setDescription(request.getDescription());
                    bootcamp.setDateLauncher(validDate);
                    bootcamp.setDuration(request.getDuration());
                    return bootcamp;
                });
    }
}
