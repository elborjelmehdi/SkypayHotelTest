package org.example;

import org.example.Enum.RoomType;
import org.example.Services.Service;

import java.time.LocalDate;

public class Main {
    public static void main(String[] args) {
        Service service = new Service();

        System.out.println("=== CREATE ROOMS ===");
        service.setRoom(1, RoomType.STANDARD, 1000);
        service.setRoom(2, RoomType.JUNIOR, 2000);
        service.setRoom(3, RoomType.SUITE, 3000);

        System.out.println("\n=== CREATE USERS ===");
        service.setUser(1, 5000);
        service.setUser(2, 10000);

        System.out.println("\n=== BOOKINGS ===");

        try {
            service.bookRoom(1, 2,
                    LocalDate.of(2026, 6, 30),
                    LocalDate.of(2026, 7, 7));
        } catch (Exception e) {
            System.out.println("Booking 1 failed: " + e.getMessage());
        }

        try {
            service.bookRoom(1, 2,
                    LocalDate.of(2026, 7, 7),
                    LocalDate.of(2026, 6, 30));
        } catch (Exception e) {
            System.out.println("Booking 2 failed: " + e.getMessage());
        }

        try {
            service.bookRoom(1, 1,
                    LocalDate.of(2026, 7, 7),
                    LocalDate.of(2026, 7, 8));
        } catch (Exception e) {
            System.out.println("Booking 3 failed: " + e.getMessage());
        }

        try {
            service.bookRoom(2, 1,
                    LocalDate.of(2026, 7, 7),
                    LocalDate.of(2026, 7, 9));
        } catch (Exception e) {
            System.out.println("Booking 4 failed: " + e.getMessage());
        }

        try {
            service.bookRoom(2, 3,
                    LocalDate.of(2026, 7, 7),
                    LocalDate.of(2026, 7, 8));
        } catch (Exception e) {
            System.out.println("Booking 5 failed: " + e.getMessage());
        }

        System.out.println("\n=== UPDATE ROOM 1 ===");
        service.setRoom(1, RoomType.SUITE, 10000);

        System.out.println("\n=== PRINT ALL BOOKINGS ===");
        service.printAll();

        System.out.println("\n=== PRINT ALL USERS ===");
        service.printAllUsers();
    }
}