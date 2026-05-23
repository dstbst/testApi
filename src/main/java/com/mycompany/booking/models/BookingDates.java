package com.mycompany.booking.models;
import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data // Генерирует геттеры, сеттеры, toString, equals, hashCode
@NoArgsConstructor // Генерирует конструктор без аргументов
@AllArgsConstructor // Генерирует конструктор со всеми аргументами
public class BookingDates {

    @JsonFormat(pattern = "yyyy-MM-dd")
    private String checkin;

    @JsonFormat(pattern="yyyy-MM-dd")
    private String checkout;

}
