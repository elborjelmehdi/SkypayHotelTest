package org.example.Services;

import org.example.Enum.RoomType;
import org.example.Models.Booking;
import org.example.Models.Room;
import org.example.Models.User;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class Service {
    private final List<Room> rooms = new ArrayList<>();
    private final List<User> users = new ArrayList<>();
    private final List<Booking> bookings = new ArrayList<>();

    public void setRoom(int roomNumber, RoomType roomType, int pricePerNight) {
        Room existing = findRoom(roomNumber);
        if (existing == null) {
            rooms.add(new Room(roomNumber, roomType, pricePerNight));
        } else {
            rooms.remove(existing);
            rooms.add(new Room(roomNumber, roomType, pricePerNight));
        }
    }

    public void setUser(int userId, int balance) {
        if (findUser(userId) == null) {
            users.add(new User(userId, balance));
        }
    }

    public void bookRoom(int userId, int roomNumber,
                         LocalDate checkIn, LocalDate checkOut) {

        User user = findUser(userId);
        Room room = findRoom(roomNumber);

        if (user == null || room == null) {
            throw new IllegalArgumentException("User or Room not found");
        }

        for (Booking b : bookings) {
            if (b.getRoom().getRoomNumber() == roomNumber &&
                    b.overlaps(checkIn, checkOut)) {
                throw new IllegalStateException("Room already booked");
            }
        }

        Booking booking = new Booking(user, room, checkIn, checkOut);
        user.debit(booking.totalPrice);
        bookings.add(booking);
    }

    public void printAll() {
        bookings.stream()
                .sorted((a, b) -> b.checkIn.compareTo(a.checkIn))
                .forEach(b -> System.out.println(
                        "User " + b.getUser().getId() +
                                " booked room " + b.getRoom().getRoomNumber()
                ));
    }

    public void printAllUsers() {
        users.stream()
                .sorted((a, b) -> b.getId() - a.getId())
                .forEach(u -> System.out.println(
                        "User " + u.getId() +
                                " balance = " + u.getBalance()
                ));
    }

    private Room findRoom(int roomNumber) {
        return rooms.stream()
                .filter(r -> r.getRoomNumber() == roomNumber)
                .findFirst()
                .orElse(null);
    }

    private User findUser(int userId) {
        return users.stream()
                .filter(u -> u.getId() == userId)
                .findFirst()
                .orElse(null);
    }
}
