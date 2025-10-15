import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class RuggedFeaturePhoneService {
    public static Scanner scanner = new Scanner(System.in);
    public static List<RuggedFeaturePhone> ruggedFeaturePhoneList = new ArrayList<>();

    public static RuggedFeaturePhone addPhoneInput() {
        System.out.println("Adding New ProGamingPhone");
        RuggedFeaturePhone ruggedFeaturePhone = new RuggedFeaturePhone();
        System.out.println("Enter the phone id");
        int id = scanner.nextInt();
        while (id < 0 || checkId(id)) {
            System.out.println("Input is not accepted, please enter another Id");
            id = scanner.nextInt();
        }
        ruggedFeaturePhone.setId(id);
        scanner.nextLine();
        System.out.println("Enter IP Rating:");
        String ipRating = scanner.nextLine();
        ruggedFeaturePhone.setIpRating(ipRating);
        System.out.println("Enter Drop Test Height:");
        Double dropTestHeight = scanner.nextDouble();
        ruggedFeaturePhone.setDropTestHeight(dropTestHeight);
        scanner.nextLine();
        System.out.println("Enter Battery Standby Days:");
        Integer batteryStandbyDays = scanner.nextInt();
        ruggedFeaturePhone.setBatteryStandbyDays(batteryStandbyDays);
        scanner.nextLine();

        return ruggedFeaturePhone;
    }

    public static void save(RuggedFeaturePhone ruggedFeaturePhone) {
        ruggedFeaturePhoneList.add(ruggedFeaturePhone);
        System.out.println("The phone successfully added");
    }

    public static RuggedFeaturePhone editPhoneInput() {
        if (ruggedFeaturePhoneList.isEmpty()) {
            System.out.println("No phones to edit");
            return null;
        }
        System.out.println("Enter ID of Phone to edit: ");
        Integer idPhone = scanner.nextInt();
        while (!checkId(idPhone)) {
            System.out.println("Please Enter Valid id");
            idPhone = scanner.nextInt();
        }
        RuggedFeaturePhone selectedPhone = null;
        for (RuggedFeaturePhone ruggedFeaturePhone : ruggedFeaturePhoneList) {
            if (ruggedFeaturePhone.getId().equals(idPhone)) {
                selectedPhone = ruggedFeaturePhone;
                break;
            }
        }
        if (selectedPhone == null) {
            System.out.println("Phone not found.");
            return null;
        }
        System.out.println("Which attribute you want to edit: ");
        System.out.println("""
                1. IP Rating
                2. Drop Test Height
                3. Battery Standby
                4. Exit
                """);
        System.out.println("Enter Your Choice:");
        int choice = scanner.nextInt();
        scanner.nextLine();
        switch (choice) {
            case 1 -> {
                System.out.println("Enter New IP Rating:");
                String newIpRating = scanner.nextLine();
                selectedPhone.setIpRating(newIpRating);
                System.out.println("Updated Successfully");
            }
            case 2 -> {
                System.out.println("Enter New Drop Test Height:");
                Double newDropTestHeight = scanner.nextDouble();
                scanner.nextLine();
                selectedPhone.setDropTestHeight(newDropTestHeight);
                System.out.println("Updated Successfully");
            }
            case 3 -> {
                System.out.println("Enter New Battery Standby Days:");
                Integer newBatteryStandbyDays = scanner.nextInt();
                scanner.nextLine();
                selectedPhone.setBatteryStandbyDays(newBatteryStandbyDays);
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

    public static void update(RuggedFeaturePhone updatedPhone) {
        if (updatedPhone == null) {
            System.out.println("No updates to save.");
            return;
        }
        for (int i = 0; i < ruggedFeaturePhoneList.size(); i++) {
            if (ruggedFeaturePhoneList.get(i).getId().equals(updatedPhone.getId())) {
                ruggedFeaturePhoneList.set(i, updatedPhone);
                System.out.println("Phone updated successfully.");
                return;
            }
        }
        System.out.println("Updated Phone not found in list.");
    }

    public static Integer getPhoneToRemove() {
        if (ruggedFeaturePhoneList.isEmpty()) {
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
            ruggedFeaturePhoneList.removeIf(phone -> phone.getId().equals(removePhone));
            System.out.println("Phone removed successfully.");
        } else {
            System.out.println("Phone not found.");
        }
    }

    public static void displayAllPhone() {
        if (ruggedFeaturePhoneList.isEmpty()) {
            System.out.println("No phones in the list");
        } else {
            System.out.println("Display All RuggedFeaturePhone");
            for (RuggedFeaturePhone displayRuggedFeaturePhone : ruggedFeaturePhoneList) {
                System.out.println(displayRuggedFeaturePhone);
            }
        }
    }

    public static boolean checkId(Integer idToCheck) {
        for (RuggedFeaturePhone ruggedFeaturePhone : ruggedFeaturePhoneList) {
            if (ruggedFeaturePhone.getId().equals(idToCheck)) {
                return true;
            }
        }
        return false;
    }
}