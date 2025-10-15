import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class CloudGamingPhoneService {
    public static Scanner scanner = new Scanner(System.in);
    public static List<CloudGamingPhone> cloudGamingPhoneList = new ArrayList<>();

    public static CloudGamingPhone addPhoneInput() {
        System.out.println("Adding New CloudGamingPhone");
        CloudGamingPhone cloudGamingPhone = new CloudGamingPhone();
        System.out.println("Enter the phone id");
        Integer id = scanner.nextInt();
        while (id < 0 || checkId(id)) {
            System.out.println("Input is not accepted, please enter another Id");
            id = scanner.nextInt();
        }
        cloudGamingPhone.setId(id);
        scanner.nextLine();
        System.out.println("Enter Wifi Standard:");
        String wifiStandard = scanner.nextLine();
        cloudGamingPhone.setWifiStandard(wifiStandard);
        System.out.println("Enter 5G BandSupport:");
        String g5BandSupport = scanner.nextLine();
        cloudGamingPhone.setG5BandSupport(g5BandSupport);
        System.out.println("Enter Subscription Bundle:");
        String subscriptionBundle = scanner.nextLine();
        cloudGamingPhone.setSubscriptionBundle(subscriptionBundle);

        return cloudGamingPhone;
    }

    public static void save(CloudGamingPhone cloudGamingPhone) {
        cloudGamingPhoneList.add(cloudGamingPhone);
        System.out.println("The phone successfully added");
    }

    public static CloudGamingPhone editPhoneInput() {
        if (cloudGamingPhoneList.isEmpty()) {
            System.out.println("No phones to edit");
            return null;
        }
        System.out.println("Enter ID of Phone to edit: ");
        Integer idPhone = scanner.nextInt();
        while (!checkId(idPhone)) {
            System.out.println("Please Enter Valid id");
            idPhone = scanner.nextInt();
        }
        CloudGamingPhone selectedPhone = null;
        for (CloudGamingPhone cloudGamingPhone : cloudGamingPhoneList) {
            if (cloudGamingPhone.getId().equals(idPhone)) {
                selectedPhone = cloudGamingPhone;
                break;
            }
        }
        if (selectedPhone == null) {
            System.out.println("Phone not found.");
            return null;
        }
        System.out.println("Which attribute you want to edit: ");
        System.out.println("""
                1. Wifi Standard
                2. 5G Band Support
                3. Subscription Bundle
                4. Exit
                """);
        System.out.println("Enter Your Choice:");
        int choice = scanner.nextInt();
        scanner.nextLine();
        switch (choice) {
            case 1 -> {
                System.out.println("Edit Wifi Standard:");
                String newWifiStandard = scanner.nextLine();
                selectedPhone.setWifiStandard(newWifiStandard);
                System.out.println("Updated Successfully");
            }
            case 2 -> {
                System.out.println("Edit 5G Band Support:");
                String new5GBandSupport = scanner.nextLine();
                selectedPhone.setG5BandSupport(new5GBandSupport);
                System.out.println("Updated Successfully");
            }
            case 3 -> {
                System.out.println("Edit Subscription Bundle:");
                String newSubscriptionBundle = scanner.nextLine();
                selectedPhone.setSubscriptionBundle(newSubscriptionBundle);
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

    public static void update(CloudGamingPhone updatedPhone) {
        if (updatedPhone == null) {
            System.out.println("No updates to save.");
            return;
        }
        for (int i = 0; i < cloudGamingPhoneList.size(); i++) {
            if (cloudGamingPhoneList.get(i).getId().equals(updatedPhone.getId())) {
                cloudGamingPhoneList.set(i, updatedPhone);
                System.out.println("Phone updated successfully.");
                return;
            }
        }
        System.out.println("Updated Phone not found in list.");
    }

    public static Integer getPhoneToRemove() {
        if (cloudGamingPhoneList.isEmpty()) {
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
            cloudGamingPhoneList.removeIf(phone -> phone.getId().equals(removePhone));
            System.out.println("Phone removed successfully.");
        } else {
            System.out.println("Phone not found.");
        }
    }

    public static void displayAllPhone() {
        if (cloudGamingPhoneList.isEmpty()) {
            System.out.println("No phones in the list");
        } else {
            System.out.println("Display All CloudGamingPhone");
            for (CloudGamingPhone displayCloudGamingPhone : cloudGamingPhoneList) {
                System.out.println(displayCloudGamingPhone);
            }
        }
    }

    public static boolean checkId(Integer idToCheck) {
        for (CloudGamingPhone cloudGamingPhone : cloudGamingPhoneList) {
            if (cloudGamingPhone.getId().equals(idToCheck)) {
                return true;
            }
        }
        return false;
    }
}