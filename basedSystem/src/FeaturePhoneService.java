import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class FeaturePhoneService {
    public static Scanner scanner = new Scanner(System.in);
    public static List<FeaturePhone> featurePhoneList = new ArrayList<>();

    public static FeaturePhone addPhone() {
        System.out.println("Adding New FeaturePhone");
        FeaturePhone featurePhone = new FeaturePhone();
        System.out.println("Enter the phone id");
        Integer id = scanner.nextInt();
        while (id < 0 || checkId(id)) {
            System.out.println("Input is not accepted, please enter another Id");
            id = scanner.nextInt();
        }
        featurePhone.setId(id);
        scanner.nextLine();
        System.out.println("Enter SIM Type:");
        String simType = scanner.nextLine();
        featurePhone.setSimType(simType);
        System.out.println("Enter Screen Size:");
        Double screenSize = scanner.nextDouble();
        scanner.nextLine();
        featurePhone.setScreenSize(screenSize);
        System.out.println("Has Flashlight (true/false):");
        String flashlight = scanner.nextLine();
        while (!flashlight.equalsIgnoreCase("true") && !flashlight.equalsIgnoreCase("false")){
            flashlight = scanner.nextLine();
        }
        Boolean hasFlashlight = Boolean.parseBoolean(flashlight);
        scanner.nextLine();
        featurePhone.setHasFlashlight(hasFlashlight);

        return featurePhone;
    }

    public static void save(FeaturePhone featurePhone) {
        featurePhoneList.add(featurePhone);
        System.out.println("The phone successfully added");
    }

    public static FeaturePhone editPhoneInput() {
        if (featurePhoneList.isEmpty()) {
            System.out.println("No phones to edit");
            return null;
        }
        System.out.println("Enter ID of Phone to Edit: ");
        Integer idPhone = scanner.nextInt();
        while (!checkId(idPhone)) {
            System.out.println("Please Enter Valid Id");
            idPhone = scanner.nextInt();
        }
        FeaturePhone selectedPhone = null;
        for (FeaturePhone featurePhone : featurePhoneList) {
            if (featurePhone.getId().equals(idPhone)) {
                selectedPhone = featurePhone;
                break;
            }
        }
        if (selectedPhone == null) {
            System.out.println("Phone not found.");
            return null;
        }
        System.out.println("Which attribute you want to edit: ");
        System.out.println("""
                1. SIM Type
                2. Screen Size
                3. Has Flashlight
                4. Exit
                """);
        System.out.println("Enter Your Choice:");
        int choice = scanner.nextInt();
        scanner.nextLine();
        switch (choice) {
            case 1 -> {
                System.out.println("Edit SIM Type:");
                String newSimType = scanner.nextLine();
                selectedPhone.setSimType(newSimType);
            }
            case 2 -> {
                System.out.println("Edit Screen Size:");
                Double newScreenSize = scanner.nextDouble();
                scanner.nextLine();
                selectedPhone.setScreenSize(newScreenSize);
            }
            case 3 -> {
                System.out.println("Edit Has Flashlight (true/false):");
                String newHasFlashlight = scanner.nextLine();
                while (!newHasFlashlight.equalsIgnoreCase("true") && !newHasFlashlight.equalsIgnoreCase("false")) {
                    newHasFlashlight = scanner.nextLine();
                }
                Boolean hasFlashlight = Boolean.parseBoolean(newHasFlashlight);
                scanner.nextLine();
                selectedPhone.setHasFlashlight(hasFlashlight);
            }
            case 4 -> {
                System.out.println("Exiting the menu");
                return selectedPhone;
            }
            default -> System.out.println("Invalid option, please enter a number from menu");
        }
        return selectedPhone;
    }

    public static void update(FeaturePhone updatedFeaturePhone) {
        if (updatedFeaturePhone == null) {
            System.out.println("No updates to save.");
            return;
        }
        for (int i = 0; i < featurePhoneList.size(); i++) {
            if (featurePhoneList.get(i).getId().equals(updatedFeaturePhone.getId())) {
                featurePhoneList.set(i, updatedFeaturePhone);
                System.out.println("Phone updated successfully.");
                return;
            }
        }
        System.out.println("Updated Phone not found in list.");
    }

    public static Integer getPhoneToRemove() {
        if (featurePhoneList.isEmpty()) {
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
            featurePhoneList.removeIf(phone -> phone.getId().equals(removePhone));
            System.out.println("Phone removed successfully.");
        } else {
            System.out.println("Phone not found.");
        }
    }

    public static void displayAllPhone() {
        if (featurePhoneList.isEmpty()) {
            System.out.println("No phones in the list");
        } else {
            System.out.println("Display All FeaturePhone");
            for (FeaturePhone displayFeaturePhone : featurePhoneList) {
                System.out.println(displayFeaturePhone);
            }
        }
    }

    public static boolean checkId(Integer idToCheck) {
        for (FeaturePhone featurePhone : featurePhoneList) {
            if (featurePhone.getId().equals(idToCheck)) {
                return true;
            }
        }
        return false;
    }
}