package com.pgmanagement.PGManagementHibernate;

import java.util.List;
import java.util.Scanner;

import dao.FacilityDAO;
import dao.PGDAO;
import dao.RoomDAO;
import dao.TenantDAO;
import entity.Facility;
import entity.PG;
import entity.Room;
import entity.Tenant;

public class App {

    private static Scanner scanner = new Scanner(System.in);
    private static PGDAO pgDAO = new PGDAO();
    private static RoomDAO roomDAO = new RoomDAO();
    private static TenantDAO tenantDAO = new TenantDAO();
    private static FacilityDAO facilityDAO = new FacilityDAO();

    public static void main(String[] args) {

        boolean exit = false;

        while (!exit) {
            System.out.println("\n===== PG Management System =====");
            System.out.println("1. PG Operations");
            System.out.println("2. Room Operations");
            System.out.println("3. Tenant Operations");
            System.out.println("4. Facility Operations");
            System.out.println("5. Exit");
            System.out.print("Choose option: ");
            int choice = scanner.nextInt();
            scanner.nextLine(); // consume newline

            switch (choice) {
                case 1 -> pgMenu();
                case 2 -> roomMenu();
                case 3 -> tenantMenu();
                case 4 -> facilityMenu();
                case 5 -> exit = true;
                default -> System.out.println("Invalid option!");
            }
        }

        System.out.println("Exiting system. Goodbye!");
    }

    // ================= PG MENU =================
    private static void pgMenu() {
        boolean back = false;

        while (!back) {
            System.out.println("\n--- PG Menu ---");
            System.out.println("1. Add PG");
            System.out.println("2. Update PG");
            System.out.println("3. Delete PG");
            System.out.println("4. Show all PGs");
            System.out.println("5. Show Facilities available in the PG");
            System.out.println("6. Add Facility to PG");
            System.out.println("7. Back");

            System.out.print("Choose option: ");
            int choice = scanner.nextInt();
            scanner.nextLine();

            switch (choice) {
                case 1 -> addPG();
                case 2 -> updatePG();
                case 3 -> deletePG();
                case 4 -> showAllPGs();
                case 5 -> showFacilitiesByPG();
                case 6 -> addFacilityToPG();
                case 7 -> back = true;
                default -> System.out.println("Invalid option!");
            }
        }
    }

    private static void addPG() {
        System.out.print("Enter PG Name: ");
        String name = scanner.nextLine();
        System.out.print("Enter Address: ");
        String address = scanner.nextLine();
        System.out.print("Enter Owner Name: ");
        String owner = scanner.nextLine();

        PG pg = new PG();
        pg.setName(name);
        pg.setAddress(address);
        pg.setOwnerName(owner);

        if (pgDAO.addPG(pg)) {
            System.out.println("PG added successfully!");
        }
    }

    private static void updatePG() {
        List<PG> pgList = pgDAO.getAllPGs();

        if (pgList.isEmpty()) {
            System.out.println("No PGs available to update.");
            return;
        }

        System.out.println("Existing PGs:");
        for (PG pg : pgList) {
            System.out.println(pg.getId() + ". " + pg.getName() + " (" + pg.getAddress() + ")");
        }

        System.out.print("Enter PG ID to update: ");
        int id = scanner.nextInt();
        scanner.nextLine();

        PG selectedPG = null;
        for (PG pg : pgList) {
            if (pg.getId() == id) {
                selectedPG = pg;
                break;
            }
        }

        if (selectedPG == null) {
            System.out.println("PG not found.");
            return;
        }

        System.out.print("Enter new name (current: " + selectedPG.getName() + "): ");
        String newName = scanner.nextLine();
        System.out.print("Enter new address (current: " + selectedPG.getAddress() + "): ");
        String newAddress = scanner.nextLine();
        System.out.print("Enter new owner name (current: " + selectedPG.getOwnerName() + "): ");
        String newOwner = scanner.nextLine();

        selectedPG.setName(newName);
        selectedPG.setAddress(newAddress);
        selectedPG.setOwnerName(newOwner);

        pgDAO.updatePG(selectedPG);
        System.out.println("PG updated successfully!");
    }

    private static void deletePG() {
        showAllPGs();
        System.out.print("Enter PG ID to delete: ");
        int pgId = scanner.nextInt();
        pgDAO.deletePG(pgId);
    }

    private static void showAllPGs() {
        List<PG> pgList = pgDAO.getAllPGs();
        if (pgList.isEmpty()) {
            System.out.println("No PGs found.");
            return;
        }
        System.out.println("--- All PGs ---");
        for (PG pg : pgList) {
            System.out.println(pg.getId() + ". " + pg.getName() + " | " + pg.getAddress() + " | Owner: " + pg.getOwnerName());
        }
    }
    
    private static void showFacilitiesByPG() {
        showAllPGs();
        System.out.print("Enter PG ID: ");
        int id = scanner.nextInt();

        PG pg = pgDAO.getPGWithFacilities(id);

        if (pg == null) {
            System.out.println("PG not found");
            return;
        }

        System.out.println("Facilities:");
        for (Facility f : pg.getFacilities()) {
            System.out.println("- " + f.getName());
        }
    }
    
    private static void addFacilityToPG() {
        showAllPGs();
        System.out.print("Enter PG ID: ");
        int pgId = scanner.nextInt();
        scanner.nextLine();

        List<Facility> facilities = facilityDAO.getAllFacilities();
        if (facilities.isEmpty()) {
            System.out.println("No facilities available. Add facilities first.");
            return;
        }

        System.out.println("Available Facilities:");
        for (Facility f : facilities) {
            System.out.println(f.getId() + ". " + f.getName());
        }

        System.out.print("Enter Facility ID to add: ");
        int facilityId = scanner.nextInt();

        Facility facility = null;
        for (Facility f : facilities) {
            if (f.getId() == facilityId) {
                facility = f;
                break;
            }
        }

        if (facility == null) {
            System.out.println("Facility not found.");
            return;
        }

        pgDAO.addFacilityToPG(pgId, facility);
    }

    // ================= ROOM MENU =================
    private static void roomMenu() {
        boolean back = false;

        while (!back) {
            System.out.println("\n--- Room Menu ---");
            System.out.println("1. Add Room");
            System.out.println("2. Update Room");
            System.out.println("3. Delete Room");
            System.out.println("4. Get Rooms in a PG");
            System.out.println("5. Back");
            System.out.print("Choose option: ");
            int choice = scanner.nextInt();
            scanner.nextLine();

            switch (choice) {
                case 1 -> addRoom();
                case 2 -> updateRoom();
                case 3 -> deleteRoom();
                case 4 -> getRoomsByPG();
                case 5 -> back = true;
                default -> System.out.println("Invalid option!");
            }
        }
    }

    private static void addRoom() {
        List<PG> pgList = pgDAO.getAllPGs();
        if (pgList.isEmpty()) {
            System.out.println("No PGs available. Add PG first.");
            return;
        }

        System.out.println("Select PG for the Room:");
        for (PG pg : pgList) {
            System.out.println(pg.getId() + ". " + pg.getName());
        }

        System.out.print("Enter PG ID: ");
        int pgId = scanner.nextInt();
        scanner.nextLine();

        PG selectedPG = null;
        for (PG pg : pgList) {
            if (pg.getId() == pgId) {
                selectedPG = pg;
                break;
            }
        }

        if (selectedPG == null) {
            System.out.println("PG not found.");
            return;
        }

        System.out.print("Enter Room Number: ");
        String roomNumber = scanner.nextLine();
        System.out.print("Enter Capacity: ");
        int capacity = scanner.nextInt();
        scanner.nextLine();

        roomDAO.addRoom(roomNumber, selectedPG, capacity);
    }

    private static void updateRoom() {
        showAllPGs();
        System.out.print("Enter PG ID: ");
        int pgId = scanner.nextInt();
        scanner.nextLine();

        List<Room> rooms = roomDAO.getRoomByPG(pgId);

        if (rooms.isEmpty()) {
            System.out.println("No rooms found in this PG.");
            return;
        }

        System.out.println("Rooms:");
        for (Room room : rooms) {
            System.out.println(
                "ID: " + room.getId() +
                " | Room No: " + room.getRoomNumber() +
                " | Capacity: " + room.getCapacity()
            );
        }

        System.out.print("Enter Room ID to update: ");
        int roomId = scanner.nextInt();
        scanner.nextLine();

        Room selectedRoom = null;
        for (Room room : rooms) {
            if (room.getId() == roomId) {
                selectedRoom = room;
                break;
            }
        }

        if (selectedRoom == null) {
            System.out.println("Room not found.");
            return;
        }

        System.out.print(
            "Enter new capacity (current: " + selectedRoom.getCapacity() + "): "
        );
        int newCapacity = scanner.nextInt();
        scanner.nextLine();

        selectedRoom.setCapacity(newCapacity);
        roomDAO.updateRoom(selectedRoom);
    }

    private static void deleteRoom() {
        List<PG> pgList = pgDAO.getAllPGs();
        if (pgList.isEmpty()) {
            System.out.println("No PGs available.");
            return;
        }

        System.out.println("Select PG of the Room to delete:");
        for (PG pg : pgList) {
            System.out.println(pg.getId() + ". " + pg.getName());
        }

        System.out.print("Enter PG ID: ");
        int pgId = scanner.nextInt();
        scanner.nextLine();

        PG selectedPG = null;
        for (PG pg : pgList) {
            if (pg.getId() == pgId) {
                selectedPG = pg;
                break;
            }
        }

        if (selectedPG == null) {
            System.out.println("PG not found.");
            return;
        }

        List<Room> rooms = roomDAO.getRoomByPG(selectedPG.getId());
        if (rooms.isEmpty()) {
            System.out.println("No rooms available in this PG.");
            return;
        }

        System.out.println("Rooms:");
        for (Room room : rooms) {
            System.out.println(room.getRoomNumber());
        }

        System.out.print("Enter Room Number to delete: ");
        String roomNumber = scanner.nextLine();

        roomDAO.deleteRoom(roomNumber, selectedPG);
    }
    
    private static void getRoomsByPG() {
    	showAllPGs();
    	System.out.println("Enter PG ID to show rooms:");
    	int pgId = scanner.nextInt();
    	List<Room> rooms = roomDAO.getRoomByPG(pgId);
    	
    	for(Room room: rooms) {
    		System.out.println("Room No.: " + room.getRoomNumber() + "| Capacity: " + room.getCapacity());
    	}
    }

    // ================= TENANT MENU =================
    private static void tenantMenu() {
        boolean back = false;

        while (!back) {
            System.out.println("\n--- Tenant Menu ---");
            System.out.println("1. Add Tenant");
            System.out.println("2. Delete Tenant");
            System.out.println("3. Show Tenants by PG");
            System.out.println("4. Back");
            System.out.print("Choose option: ");
            int choice = scanner.nextInt();
            scanner.nextLine();

            switch (choice) {
                case 1 -> addTenant();
                case 2 -> deleteTenant();
                case 3 -> getTenantsByPG();
                case 4 -> back = true;
                default -> System.out.println("Invalid option!");
            }
        }
    }

    private static void addTenant() {
        List<PG> pgList = pgDAO.getAllPGs();
        if (pgList.isEmpty()) {
            System.out.println("No PGs available.");
            return;
        }

        System.out.println("Select PG for Tenant:");
        for (PG pg : pgList) {
            System.out.println(pg.getId() + ". " + pg.getName());
        }

        System.out.print("Enter PG ID: ");
        int pgId = scanner.nextInt();
        scanner.nextLine();

        PG selectedPG = null;
        for (PG pg : pgList) {
            if (pg.getId() == pgId) {
                selectedPG = pg;
                break;
            }
        }

        if (selectedPG == null) {
            System.out.println("PG not found.");
            return;
        }

        List<Room> rooms = roomDAO.getRoomByPG(selectedPG.getId());
        if (rooms.isEmpty()) {
            System.out.println("No rooms available in this PG.");
            return;
        }

        System.out.println("Select Room:");
        for (Room room : rooms) {
            System.out.println(room.getRoomNumber());
        }

        System.out.print("Enter Room Number: ");
        String roomNumber = scanner.nextLine();

        Room selectedRoom = null;
        for (Room room : rooms) {
            if (room.getRoomNumber().equals(roomNumber)) {
                selectedRoom = room;
                break;
            }
        }

        if (selectedRoom == null) {
            System.out.println("Room not found.");
            return;
        }

        System.out.print("Enter Tenant Name: ");
        String name = scanner.nextLine();
        System.out.print("Enter Tenant Mobile: ");
        String mobile = scanner.nextLine();

        tenantDAO.addTenant(name, mobile, selectedRoom);
    }

   
    private static void deleteTenant() {
        System.out.print("Enter Tenant ID to delete: ");
        int tenantId = scanner.nextInt();
        scanner.nextLine();

        tenantDAO.deleteTenant(tenantId);
    }
    
    private static void getTenantsByPG() {
    	showAllPGs();
    	System.out.println("Enter PG ID to show tenants:");
    	int pgId = scanner.nextInt();
    	List<Tenant> tenants = tenantDAO.getTenantByPG(pgId);
    	for(Tenant tenant: tenants) {
    		System.out.println("Name: " + tenant.getName() + "| Mobile: " +tenant.getMobile());
    	}	
    }

    // ================= FACILITY MENU =================
    private static void facilityMenu() {
        boolean back = false;

        while (!back) {
            System.out.println("\n--- Facility Menu ---");
            System.out.println("1. Add Facility");
            System.out.println("2. Show all Facilities");
            System.out.println("3. Back");
            System.out.print("Choose option: ");
            int choice = scanner.nextInt();
            scanner.nextLine();

            switch (choice) {
                case 1 -> {
                    System.out.print("Enter Facility Name: ");
                    String name = scanner.nextLine();
                    facilityDAO.addFacility(name);
                }
                case 2 -> {
                    List<Facility> facilities = facilityDAO.getAllFacilities();
                    System.out.println("--- Facilities ---");
                    for (Facility f : facilities) {
                        System.out.println(f.getId() + ". " + f.getName());
                    }
                }
                case 3 -> back = true;
                default -> System.out.println("Invalid option!");
            }
        }
    }
}
