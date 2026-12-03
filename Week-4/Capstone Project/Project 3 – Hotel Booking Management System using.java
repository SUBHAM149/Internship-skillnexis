1. Project overview
Project Name: Hotel Booking Management System

Objective: Develop a Java application to manage hotel room reservations, customer details, booking cancellations, and total booking costs.
Main features
1. Add new hotel bookings.
2. View all bookings.
3. Search booking by ID.
4. Cancel bookings.
5. Calculate total booking cost.
6. Check room availability.
7. Save booking records in a text file.
8. Load saved records when the application restarts.
2. Project folder structure
HotelBookingManagement/
│
├── src/
│   ├── model/
│   │   └── Booking.java
│   │
│   ├── service/
│   │   └── HotelService.java
│   │
│   ├── file/
│   │   └── FileManager.java
│   │
│   └── Main.java
│
├── data/
│   └── bookings.txt
│
└── README.md


3. Step 1 – Create Booking.java
Location: src/model/Booking.java

package model;

public class Booking {

    private int bookingId;
    private String customerName;
    private String roomType;
    private int days;
    private double pricePerDay;
    private boolean cancelled;

    public Booking(int bookingId, String customerName,
                   String roomType, int days,
                   double pricePerDay, boolean cancelled) {

        this.bookingId = bookingId;
        this.customerName = customerName;
        this.roomType = roomType;
        this.days = days;
        this.pricePerDay = pricePerDay;
        this.cancelled = cancelled;
    }

    public int getBookingId() {
        return bookingId;
    }

    public String getCustomerName() {
        return customerName;
    }

    public String getRoomType() {
        return roomType;
    }

    public int getDays() {
        return days;
    }

    public double getPricePerDay() {
        return pricePerDay;
    }

    public boolean isCancelled() {
        return cancelled;
    }

    public void setCancelled(boolean cancelled) {
        this.cancelled = cancelled;
    }

    public double calculateTotalCost() {
        return days * pricePerDay;
    }

    @Override
    public String toString() {
        return "Booking ID: " + bookingId +
               " | Customer: " + customerName +
               " | Room: " + roomType +
               " | Days: " + days +
               " | Total: Rs. " + calculateTotalCost() +
               " | Status: " +
               (cancelled ? "Cancelled" : "Confirmed");
    }
}



4. Step 2 – Create HotelService.java
Location: src/service/HotelService.java

This class manages all hotel booking operations.

package service;

import model.Booking;
import java.util.ArrayList;

public class HotelService {

    private ArrayList<Booking> bookings = new ArrayList<>();

    public void addBooking(Booking booking) {

        if (findBooking(booking.getBookingId()) != null) {
            System.out.println("Booking ID already exists!");
            return;
        }

        bookings.add(booking);
        System.out.println("Booking added successfully!");
    }

    public void viewBookings() {

        if (bookings.isEmpty()) {
            System.out.println("No bookings available!");
            return;
        }

        for (Booking booking : bookings) {
            System.out.println(booking);
        }
    }

    public Booking findBooking(int id) {

        for (Booking booking : bookings) {

            if (booking.getBookingId() == id) {
                return booking;
            }
        }

        return null;
    }

    public void cancelBooking(int id) {

        Booking booking = findBooking(id);

        if (booking == null) {
            System.out.println("Booking not found!");
        } else if (booking.isCancelled()) {
            System.out.println("Booking already cancelled!");
        } else {
            booking.setCancelled(true);
            System.out.println("Booking cancelled successfully!");
        }
    }

    public double calculateBookingCost(int id) {

        Booking booking = findBooking(id);

        if (booking == null || booking.isCancelled()) {
            return -1;
        }

        return booking.calculateTotalCost();
    }

    public boolean isRoomAvailable(String roomType) {

        for (Booking booking : bookings) {

            if (booking.getRoomType().equalsIgnoreCase(roomType)
                    && !booking.isCancelled()) {
                return false;
            }
        }

        return true;
    }

    public ArrayList<Booking> getBookings() {
        return new ArrayList<>(bookings);
    }

    public void loadBookings(ArrayList<Booking> savedBookings) {
        bookings.clear();
        bookings.addAll(savedBookings);
    }
}



Note: This beginner version treats each room type as having one available room. Real hotel booking systems need individual room numbers and date-overlap checks.
5. Step 3 – Create FileManager.java
Location: src/file/FileManager.java

This class saves and loads hotel booking records.

package file;

import model.Booking;
import java.io.*;
import java.util.ArrayList;

public class FileManager {

    private static final String FILE_NAME =
            "data/bookings.txt";

    public static void saveBookings(
            ArrayList<Booking> bookings) {

        File directory = new File("data");
        directory.mkdirs();

        try (BufferedWriter writer =
                new BufferedWriter(new FileWriter(FILE_NAME))) {

            for (Booking booking : bookings) {

                writer.write(
                    booking.getBookingId() + "," +
                    booking.getCustomerName() + "," +
                    booking.getRoomType() + "," +
                    booking.getDays() + "," +
                    booking.getPricePerDay() + "," +
                    booking.isCancelled()
                );

                writer.newLine();
            }

            System.out.println("Booking records saved!");

        } catch (IOException e) {
            System.out.println("File saving error: "
                    + e.getMessage());
        }
    }

    public static ArrayList<Booking> loadBookings() {

        ArrayList<Booking> bookings = new ArrayList<>();

        File file = new File(FILE_NAME);

        if (!file.exists()) {
            return bookings;
        }

        try (BufferedReader reader =
                new BufferedReader(new FileReader(file))) {

            String line;

            while ((line = reader.readLine()) != null) {

                String[] data = line.split(",", -1);

                if (data.length == 6) {

                    Booking booking = new Booking(
                        Integer.parseInt(data[0]),
                        data[1],
                        data[2],
                        Integer.parseInt(data[3]),
                        Double.parseDouble(data[4]),
                        Boolean.parseBoolean(data[5])
                    );

                    bookings.add(booking);
                }
            }

        } catch (IOException | NumberFormatException e) {
            System.out.println("File loading error: "
                    + e.getMessage());
        }

        return bookings;
    }
}



6. Step 4 – Create Main.java
Location: src/Main.java

This is the main application with a menu-driven interface.

import model.Booking;
import service.HotelService;
import file.FileManager;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        HotelService hotel = new HotelService();

        hotel.loadBookings(FileManager.loadBookings());

        while (true) {

            System.out.println("\n================================");
            System.out.println("  HOTEL BOOKING MANAGEMENT");
            System.out.println("================================");

            System.out.println("1. Add Booking");
            System.out.println("2. View All Bookings");
            System.out.println("3. Search Booking");
            System.out.println("4. Cancel Booking");
            System.out.println("5. Calculate Total Cost");
            System.out.println("6. Check Room Availability");
            System.out.println("7. Exit");

            System.out.print("Enter your choice: ");

            String choice = sc.nextLine();

            try {

                switch (choice) {

                    case "1":

                        System.out.print("Enter Booking ID: ");
                        int id = Integer.parseInt(sc.nextLine());

                        if (hotel.findBooking(id) != null) {
                            System.out.println("Booking ID already exists!");
                            break;
                        }

                        System.out.print("Enter Customer Name: ");
                        String name = sc.nextLine().trim();

                        System.out.println(
                            "Room Types: Single, Double, Deluxe, Suite");

                        System.out.print("Enter Room Type: ");
                        String room = sc.nextLine().trim();

                        System.out.print("Enter Number of Days: ");
                        int days = Integer.parseInt(sc.nextLine());

                        System.out.print("Enter Price Per Day: ");
                        double price =
                                Double.parseDouble(sc.nextLine());

                        if (name.isEmpty() || name.contains(",")
                                || !room.matches(
                                "(?i)Single|Double|Deluxe|Suite")
                                || days <= 0 || !Double.isFinite(price)
                                || price <= 0) {

                            System.out.println("Invalid booking details!");
                            break;
                        }

                        if (!hotel.isRoomAvailable(room)) {
                            System.out.println(
                                    "Room type is currently unavailable!");
                            break;
                        }

                        Booking booking = new Booking(
                            id, name, room, days, price, false
                        );

                        hotel.addBooking(booking);

                        FileManager.saveBookings(
                                hotel.getBookings());
                        break;

                    case "2":

                        hotel.viewBookings();
                        break;

                    case "3":

                        System.out.print("Enter Booking ID: ");
                        int searchId =
                                Integer.parseInt(sc.nextLine());

                        Booking found = hotel.findBooking(searchId);

                        if (found != null) {
                            System.out.println(found);
                        } else {
                            System.out.println("Booking not found!");
                        }
                        break;

                    case "4":

                        System.out.print("Enter Booking ID: ");
                        int cancelId =
                                Integer.parseInt(sc.nextLine());

                        hotel.cancelBooking(cancelId);

                        FileManager.saveBookings(
                                hotel.getBookings());
                        break;

                    case "5":

                        System.out.print("Enter Booking ID: ");
                        int costId =
                                Integer.parseInt(sc.nextLine());

                        double total =
                                hotel.calculateBookingCost(costId);

                        if (total >= 0) {
                            System.out.println(
                                    "Total Booking Cost: Rs. " + total);
                        } else {
                            System.out.println(
                                    "Booking not found or cancelled!");
                        }
                        break;

                    case "6":

                        System.out.print("Enter Room Type: ");
                        String roomType = sc.nextLine().trim();

                        if (!roomType.matches(
                                "(?i)Single|Double|Deluxe|Suite")) {
                            System.out.println("Invalid room type!");
                        } else if (hotel.isRoomAvailable(roomType)) {
                            System.out.println("Room type is available!");
                        } else {
                            System.out.println("Room type is unavailable!");
                        }
                        break;

                    case "7":

                        FileManager.saveBookings(
                                hotel.getBookings());

                        System.out.println(
                                "Thank you for using our hotel system!");

                        sc.close();
                        return;

                    default:

                        System.out.println("Invalid choice!");
                }

            } catch (NumberFormatException e) {

                System.out.println(
                        "Please enter valid numeric values!");
            }
        }
    }
}



7. Sample output
================================
  HOTEL BOOKING MANAGEMENT
================================

1. Add Booking
2. View All Bookings
3. Search Booking
4. Cancel Booking
5. Calculate Total Cost
6. Check Room Availability
7. Exit

Enter your choice: 1

Enter Booking ID: 101
Enter Customer Name: Subham Behera
Room Types: Single, Double, Deluxe, Suite
Enter Room Type: Deluxe
Enter Number of Days: 3
Enter Price Per Day: 2500

Booking added successfully!
Booking records saved!


Total cost example:
Enter your choice: 5

Enter Booking ID: 101

Total Booking Cost: Rs. 7500.0


8. Run the project in VS Code
Compile:
javac -d out src/model/Booking.java src/service/HotelService.java src/file/FileManager.java src/Main.java


Run:
java -cp out Main


9. GitHub README
🏨 Hotel Booking Management System
A Java-based Hotel Booking Management System developed using Object-Oriented Programming, Collections Framework, and File Handling.
🚀 Features
- 🏨 Add Hotel Bookings
- 📋 View All Bookings
- 🔍 Search Booking by ID
- ❌ Cancel Bookings
- 💰 Calculate Total Booking Cost
- 🛏️ Check Room Availability
- 💾 Save and Load Booking Records
- ⚠️ Exception Handling
🛠️ Technologies Used
- Java
- OOP
- ArrayList
- File Handling
- Exception Handling
- Scanner
📂 Project Modules
- Model – Booking information
- Service – Booking management operations
- File – Save and retrieve booking records
- Main – User interaction and application menu
🎯 Project Objective
To develop a simple hotel reservation application that manages customer bookings, room availability, cancellations, and booking costs.
👨‍💻 Developer
Subham Behera
📌 Internship
Java Development – Week 4 Capstone Project
🏁 Conclusion
This project demonstrates practical Java programming skills, including OOP, Collections, ArrayList, File Handling, and exception handling through a menu-driven hotel booking application.
🔮 Future Enhancements
- Multiple rooms per room type
- Check-in and check-out dates
- Customer login
- MySQL database integration
- Java Swing graphical interface




10. Final testing checklist
Project progress
0%



[ ] Create all four Java files
[ ] Compile and run the project
[ ] Add a hotel booking
[ ] View all bookings
[ ] Search a booking by ID
[ ] Calculate booking cost
[ ] Cancel a booking
[ ] Check room availability
[ ] Restart and verify saved bookings
[ ] Prepare GitHub README and screenshots
