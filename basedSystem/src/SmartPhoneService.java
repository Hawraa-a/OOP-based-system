import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class SmartPhoneService {
    public static Scanner scanner = new Scanner(System.in);
    public static List<SmartPhone> smartPhoneList = new ArrayList<>();

    public static SmartPhone addPhoneInput() {
        System.out.println("Adding New SmartPhone");

        SmartPhone smartPhone = new SmartPhone();
        System.out.println("Enter The Phone Id");
        Integer id = scanner.nextInt();
        while (id < 0 || checkId(id)) {
            System.out.println("Input is not accepted, please enter another Id");
            id = scanner.nextInt();
        }
        smartPhone.setId(id);
        scanner.nextLine();
        System.out.println("Enter The Operating System:");
        String operatingSystem = scanner.nextLine();
        smartPhone.setOperatingSystem(operatingSystem);
        System.out.println("Enter Camera Mp:");
        Integer cameraMp = scanner.nextInt();
        smartPhone.setCameraMp(cameraMp);
        System.out.println("Enter Battery Capacity:");
        Integer batteryCapacity = scanner.nextInt();
        smartPhone.setBatteryCapacity(batteryCapacity);
        scanner.nextLine();

        return smartPhone;
    }

    public static void save(SmartPhone smartPhone) {
        smartPhoneList.add(smartPhone);
        System.out.println("The phone successfully added");
    }

    public static SmartPhone editPhoneInput() {
        if (smartPhoneList.isEmpty()) {
            System.out.println("No phones to edit");
            return null;
        }
        System.out.println("Enter ID of Phone to Edit: ");
        Integer idPhone = scanner.nextInt();
        while (!checkId(idPhone)) {
            System.out.println("Please Enter Valid Id");
            idPhone = scanner.nextInt();
        }
        SmartPhone selectedPhone = null;
        for (SmartPhone smartPhone : smartPhoneList) {
            if (selectedPhone.getId().equals(idPhone)) {
                selectedPhone = smartPhone;
                break;
            }
        }
        if (selectedPhone == null) {
            System.out.println("Phone not found.");
            return null;
        }
        System.out.println("Which attribute you want to edit: ");
        System.out.println("""
                1. Operating System
                2. Camera MP
                3. Battery Capacity
                4. Exit
                """);
        System.out.println("Enter Your Choice:");
        int choice = scanner.nextInt();
        scanner.nextLine();
        switch (choice) {
            case 1 -> {
                System.out.println("Edit Operating System:");
                String newOperatingSystem = scanner.nextLine();
                selectedPhone.setOperatingSystem(newOperatingSystem);
                System.out.println("Updated Successfully");
            }
            case 2 -> {
                System.out.println("Edit Camera Mp:");
                Integer newCameraMp = scanner.nextInt();
                scanner.nextLine();
                selectedPhone.setCameraMp(newCameraMp);
                System.out.println("Updated Successfully");
            }
            case 3 -> {
                System.out.println("Edit Battery Capacity:");
                Integer newBatteryCapacity = scanner.nextInt();
                scanner.nextLine();
                selectedPhone.setBatteryCapacity(newBatteryCapacity);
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

    public static void update(SmartPhone updatedSmartPhone) {
        if (updatedSmartPhone == null) {
            System.out.println("No updates to save.");
            return;
        }
        for (int i = 0; i < smartPhoneList.size(); i++) {
            if (smartPhoneList.get(i).equals(updatedSmartPhone)) {
                smartPhoneList.set(i, updatedSmartPhone);
                System.out.println("Phone updated successfully.");
                return;
            }
        }
        System.out.println("Updated Phone not found in list.");
    }

    public static Integer getPhoneToRemove() {
        if (smartPhoneList.isEmpty()) {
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
            smartPhoneList.removeIf(phone -> phone.getId().equals(removePhone));
            System.out.println("Phone removed successfully.");
        } else {
            System.out.println("Phone not found.");
        }
    }

    public static void displayAllPhone() {
        if (smartPhoneList.isEmpty()) {
            System.out.println("No phones in the list");
        } else {
            System.out.println("Display All SmartPhone");
            for (SmartPhone displaySmartPhone : smartPhoneList) {
                System.out.println(displaySmartPhone);
            }
        }
    }

    public static boolean checkId(Integer idToCheck) {
        for (SmartPhone smartPhone : smartPhoneList) {
            if (smartPhone.getId().equals(idToCheck)) {
                return true;
            }
        }
        return false;
    }
}