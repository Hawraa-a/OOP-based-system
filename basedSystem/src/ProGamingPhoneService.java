import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class ProGamingPhoneService {
    public static Scanner scanner = new Scanner(System.in);
    public static List<ProGamingPhone> proGamingPhoneList = new ArrayList<>();

    public static ProGamingPhone addPhoneInput() {
        System.out.println("Adding New ProGamingPhone");
        ProGamingPhone proGamingPhone = new ProGamingPhone();
        System.out.println("Enter the phone id");
        int id = scanner.nextInt();
        while (id < 0 || checkId(id)) {
            System.out.println("Input is not accepted, please enter another Id");
            id = scanner.nextInt();
        }
        proGamingPhone.setId(id);
        scanner.nextLine();
        System.out.println("Enter Shoulder Triggers(Physical/touch-sensitive):");
        String shoulderTriggers = scanner.nextLine();
        proGamingPhone.setShoulderTriggers(shoulderTriggers);
        System.out.println("Enter Cooling System Type:");
        String CoolingSystemType = scanner.nextLine();
        proGamingPhone.setCoolingSystemType(CoolingSystemType);
        System.out.println("Enter Refresh Rate:");
        Integer DisplayRefreshRate = scanner.nextInt();
        scanner.nextLine();
        proGamingPhone.setDisplayRefreshRate(DisplayRefreshRate);

        return proGamingPhone;
    }

    public static void save(ProGamingPhone proGamingPhone) {
        proGamingPhoneList.add(proGamingPhone);
        System.out.println("The phone successfully added");
    }

    public static ProGamingPhone editPhoneInput() {
        if (proGamingPhoneList.isEmpty()) {
            System.out.println("No phones to edit");
            return null;
        }
        System.out.println("Enter ID of Phone to edit: ");
        Integer idPhone = scanner.nextInt();
        while (!checkId(idPhone)) {
            System.out.println("Please Enter Valid id");
            idPhone = scanner.nextInt();
        }
        ProGamingPhone selectedPhone = null;
        for (ProGamingPhone proGamingPhone : proGamingPhoneList) {
            if (proGamingPhone.getId().equals(idPhone)) {
                selectedPhone = proGamingPhone;
                break;
            }
        }
        if (selectedPhone == null) {
            System.out.println("Phone not found.");
            return null;
        }
        System.out.println("Which attribute you want to edit: ");
        System.out.println("""
                1. Shoulder Triggers
                2. Cooling System Type
                3. Display Refresh Rate
                4. Exit
                """);
        System.out.println("Enter Your Choice:");
        int choice = scanner.nextInt();
        scanner.nextLine();
        switch (choice) {
            case 1 -> {
                System.out.println("Edit Shoulder Triggers(Physical OR touch-sensitive)");
                String newShoulderTriggers = scanner.nextLine();
                selectedPhone.setShoulderTriggers(newShoulderTriggers);
                System.out.println("Updated Successfully");
            }
            case 2 -> {
                System.out.println("Edit Cooling System Type");
                String newCoolingSystemType = scanner.nextLine();
                selectedPhone.setCoolingSystemType(newCoolingSystemType);
                System.out.println("Updated Successfully");
            }
            case 3 -> {
                System.out.println("Edit Display Refresh Rate");
                Integer newDisplayRefreshRate = scanner.nextInt();
                scanner.nextLine();
                selectedPhone.setDisplayRefreshRate(newDisplayRefreshRate);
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

    public static void update(ProGamingPhone updatedPhone) {
        if (updatedPhone == null) {
            System.out.println("No updates to save.");
            return;
        }
        for (int i = 0; i < proGamingPhoneList.size(); i++) {
            if (proGamingPhoneList.get(i).getId().equals(updatedPhone.getId())) {
                proGamingPhoneList.set(i, updatedPhone);
                System.out.println("Phone updated successfully.");
                return;
            }
        }
        System.out.println("Updated Phone not found in list.");
    }

    public static Integer getPhoneToRemove() {
        if (proGamingPhoneList.isEmpty()) {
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
            proGamingPhoneList.removeIf(phone -> phone.getId().equals(removePhone));
            System.out.println("Phone removed successfully.");
        } else {
            System.out.println("Phone not found.");
        }
    }

    public static void displayAllPhone() {
        if (proGamingPhoneList.isEmpty()) {
            System.out.println("No phones in the list");
        } else {
            System.out.println("Display All ProGamingPhone");
            for (ProGamingPhone displayProGamingPhone : proGamingPhoneList) {
                System.out.println(displayProGamingPhone);
            }
        }
    }

    public static boolean checkId(Integer idToCheck) {
        for (ProGamingPhone proGamingPhone : proGamingPhoneList) {
            if (proGamingPhone.getId().equals(idToCheck)) {
                return true;
            }
        }
        return false;
    }
}