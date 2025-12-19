package org.example.Models;

import java.time.LocalDate;

public class Booking {
    private final User user;
    private final Room room;
    public final LocalDate checkIn;
    private final LocalDate checkOut;
    public final int totalPrice;

    public Booking(User user, Room room,
                   LocalDate checkIn, LocalDate checkOut) {

        this.user = user;
        this.room = room;
        this.checkIn = checkIn;
        this.checkOut = checkOut;

        long nights = checkOut.toEpochDay() - checkIn.toEpochDay();
        this.totalPrice = (int) nights * room.getPricePerNight();
    }

    public boolean overlaps(LocalDate start, LocalDate end) {
        return !(end.isBefore(checkIn) || start.isAfter(checkOut.minusDays(1)));
    }

    public Room getRoom() {
        return room;
    }

    public User getUser() {
        return user;
    }
}
