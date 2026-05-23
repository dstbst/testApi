package com.mycompany.booking.models;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
public class BookingResponse {
    private Integer bookingid;
    private Booking booking;
}
