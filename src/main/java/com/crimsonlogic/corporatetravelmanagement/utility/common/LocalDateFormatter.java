package com.crimsonlogic.corporatetravelmanagement.utility.common;

import org.springframework.format.Formatter;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.Locale;

public class LocalDateFormatter
        implements Formatter<LocalDate> {

    private static final DateTimeFormatter FORMATTER =
            DateTimeFormatter.ISO_LOCAL_DATE;

    @Override
    public LocalDate parse(
            String text,
            Locale locale)
            throws DateTimeParseException {

        if (text == null ||
                text.trim().isEmpty()) {

            return null;
        }

        return LocalDate.parse(
                text,
                FORMATTER
        );
    }

    @Override
    public String print(
            LocalDate object,
            Locale locale) {

        if (object == null) {
            return "";
        }

        return object.format(FORMATTER);
    }
}