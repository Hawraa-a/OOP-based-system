import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class PhoneService {
    public static Scanner scanner = new Scanner(System.in);
    public static List<Phone> phoneList = new ArrayList<>();

    public static Phone addPhoneInput() {
        System.out.println("Adding New Phone");
        Phone phone = new Phone();
        System.out.println("Enter the phone id");
        Integer id = scanner.nextInt();
        while (id < 0 || checkId(id)) {
            System.out.println("Input is not accepted, please enter another Id");
            id = scanner.nextInt();
        }
        phone.setId(id);
        scanner.nextLine();
        System.out.println("Enter the phone brand");
        String brand = scanner.nextLine();
        phone.setBrand(brand);
        System.out.println("Enter the phone model");
        String model = scanner.nextLine();
        phone.setModel(model);
        System.out.println("Enter the phone storage");
        Integer storage = scanner.nextInt();
        phone.setStorage(storage);
        scanner.nextLine();
        System.out.println("Enter the phone color");
        String color = scanner.nextLine();
        phone.setColor(color);
        System.out.println("Enter the phone price");
        Double price = scanner.nextDouble();
        phone.setPrice(price);
        scanner.nextLine();

        return phone;
    }

    public static void save(Phone phone) {
        phoneList.add(phone);
        System.out.println("The phone successfully added");
    }

    public static Phone editPhoneInput() {
        if (phoneList.isEmpty()) {
            System.out.println("No phones to edit");
            return null;
        }
        System.out.println("Enter ID of Phone to edit: ");
        Integer idPhone = scanner.nextInt();
        while (!checkId(idPhone)) {
            System.out.println("Please Enter Valid id");
            idPhone = scanner.nextInt();
        }
        Phone selectedPhone = null;
        for (Phone phone : phoneList) {
            if (phone.getId().equals(idPhone)) {
                selectedPhone = phone;
                break;
            }
        }
        if (selectedPhone == null) {
            System.out.println("Phone not found.");
            return null;
        }
        System.out.println("Which attribute you want to edit: ");
        System.out.println("""
                1. Model
                2. Color
                3. Price
                4. Exit
                """);
        System.out.println("Enter Your Choice:");
        int choice = scanner.nextInt();
        scanner.nextLine();
        switch (choice) {
            case 1 -> {
                System.out.println("Edit the phone model");
                String newModel = scanner.nextLine();
                selectedPhone.setModel(newModel);
                System.out.println("Updated Successfully");
            }
            case 2 -> {
                System.out.println("Edit the phone color");
                String newColor = scanner.nextLine();
                selectedPhone.setColor(newColor);
                System.out.println("Updated Successfully");
            }
            case 3 -> {
                System.out.println("Edit the phone price");
                Double newPrice = scanner.nextDouble();
                scanner.nextLine();
                selectedPhone.setPrice(newPrice);
                System.out.println("Updated Successfully");
            }
            case 4 -> {
                System.out.println("Exiting the menu");
                return selectedPhone;
            }
            default -> System.out.println("Invalid option, please enter a number from menu");
        }
        return selectedPhone;
    }

    public static void update(Phone updatedPhone) {
        if (updatedPhone == null) {
            System.out.println("No updates to save.");
            return;
        }
        for (int i = 0; i < phoneList.size(); i++) {
            if (phoneList.get(i).getId().equals(updatedPhone.getId())) {
                phoneList.set(i, updatedPhone);
                System.out.println("Phone updated successfully.");
                return;
            }
        }
        System.out.println("Updated Phone not found in list.");
    }

    public static Integer getPhoneToRemove() {
        if (phoneList.isEmpty()) {
            System.out.println("No Phone In The List.");
            return null;
        }
        System.out.println("Choose an ID of a Phone to Remove: ");
        int id = scanner.nextInt();
        while (id < 0 || !checkId(id)) {
            System.out.println("Invalid ID, Please Enter Another ID");
            id = scanner.nextInt();
        }
        return id;
    }

    public static void remove(Integer removePhone) {
        if (removePhone == null) {
            System.out.println("Invalid input. No Phone removed.");
            return;
        }
        if (checkId(removePhone)) {
            phoneList.removeIf(phone -> phone.getId().equals(removePhone));
            System.out.println("Phone removed successfully.");
        } else {
            System.out.println("Phone not found.");
        }
    }

    public static void displayAllPhone() {
        if (phoneList.isEmpty()) {
            System.out.println("No phones in the list");
        } else {
            System.out.println("Display All Phones");
            for (Phone displayPhone : phoneList) {
                System.out.println(displayPhone);
            }
        }
    }

    public static boolean checkId(Integer idToCheck) {
        for (Phone phone : phoneList) {
            if (phone.getId().equals(idToCheck)) {
                return true;
            }
        }
        return false;
    }
}