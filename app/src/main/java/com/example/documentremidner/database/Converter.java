package com.example.documentremidner.database;

import androidx.room.TypeConverter;
import java.time.LocalDate;

public class Converter {

    @TypeConverter
    public static Long fromLocalDate(LocalDate date) {
        return date == null ? null : date.toEpochDay();
    }

    @TypeConverter
    public static LocalDate toLocalDate(Long value) {
        return value == null ? null : LocalDate.ofEpochDay(value);
    }
}