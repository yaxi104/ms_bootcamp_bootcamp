package co.com.reactive.usecase.bootcamp.utils;

import co.com.reactive.usecase.bootcamp.exception.BadRequestException;
import reactor.core.publisher.Mono;

import java.time.LocalDateTime;
import java.time.ZoneId;
import java.time.ZonedDateTime;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;

import static co.com.reactive.usecase.bootcamp.utils.Constants.DATE_FORMAT;
import static co.com.reactive.usecase.bootcamp.utils.Constants.ZONA_BOGOTA;


public class DateHelper {

    private DateHelper() {
    }

    public static Mono<LocalDateTime> validateAndConvertReactive(String dateTimeStr) {
        return Mono.fromCallable(() -> {
            DateTimeFormatter formatter = DateTimeFormatter.ofPattern(DATE_FORMAT);
            LocalDateTime parsedDateTime = LocalDateTime.parse(dateTimeStr, formatter);
            LocalDateTime now = ZonedDateTime.now(ZoneId.of(ZONA_BOGOTA)).toLocalDateTime();

            if (parsedDateTime.isBefore(now)) {
                throw new BadRequestException();
            }

            return parsedDateTime;
        }).onErrorMap(DateTimeParseException.class, e ->
                new BadRequestException()
        );
    }
}
