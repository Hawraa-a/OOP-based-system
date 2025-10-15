import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class GamingPhoneService {
    public static Scanner scanner = new Scanner(System.in);
    public static List<GamingPhone> gamingPhoneList = new ArrayList<>();

    public static GamingPhone addPhoneInput() {
        System.out.println("Adding New GamingPhone");
            GamingPhone gamingPhone = new GamingPhone();
            System.out.println("Enter the phone id");
            Integer id = scanner.nextInt();
            while (id < 0 || checkId(id)) {
                System.out.println("Input is not accepted, please enter another Id");
                id = scanner.nextInt();
            }
            gamingPhone.setId(id);
            scanner.nextLine();
            System.out.println("Enter GPU:");
            String gpu = scanner.nextLine();
            gamingPhone.setGpu(gpu);
            System.out.println("Enter Charging Speed:");
            Integer chargingSpeed = scanner.nextInt();
            gamingPhone.setChargingSpeed(chargingSpeed);
            System.out.println("Enter Refresh Rate:");
            Integer refreshRate = scanner.nextInt();
            gamingPhone.setRefreshRate(refreshRate);
            gamingPhoneList.add(gamingPhone);
            System.out.println("The phone successfully added");

            return gamingPhone;
    }

    public static void save(GamingPhone gamingPhone) {
        gamingPhoneList.add(gamingPhone);
        System.out.println("The phone successfully added");
    }

    public static GamingPhone editPhoneInput() {
        if (gamingPhoneList.isEmpty()) {
            System.out.println("No phones to edit");
            return null;
        }
        System.out.println("Enter ID of Phone to Edit: ");
        Integer idPhone = scanner.nextInt();
        while (!checkId(idPhone)) {
            System.out.println("Please Enter Valid Id");
            idPhone = scanner.nextInt();
        }
        GamingPhone selectedPhone = null;
        for (GamingPhone gamingPhone : gamingPhoneList) {
            if (selectedPhone.getId().equals(idPhone)) {
                selectedPhone = gamingPhone;
                break;
            }
        }
        if (selectedPhone == null) {
            System.out.println("Phone not found.");
            return null;
        }
        System.out.println("Which attribute you want to edit: ");
        System.out.println("""
                1. GPU
                2. Charging Speed
                3. Refresh Rate
                4. Exit
                """);
        System.out.println("Enter Your Choice:");
        int choice = scanner.nextInt();
        scanner.nextLine();
        switch (choice) {
            case 1 -> {
                System.out.println("Edit GPU:");
                String newGpu = scanner.nextLine();
                selectedPhone.setGpu(newGpu);
                System.out.println("Updated Successfully");
            }
            case 2 -> {
                System.out.println("Edit Charging Speed:");
                Integer newChargingSpeed = scanner.nextInt();
                scanner.nextLine();
                selectedPhone.setChargingSpeed(newChargingSpeed);
                System.out.println("Updated Successfully");
            }
            case 3 -> {
                System.out.println("Edit Refresh Rate:");
                Integer newRefreshRate = scanner.nextInt();
                scanner.nextLine();
                selectedPhone.setRefreshRate(newRefreshRate);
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

    public static void update(GamingPhone updatedGamingPhone) {
        if (updatedGamingPhone == null) {
            System.out.println("No updates to save.");
            return;
        }
        for (int i = 0; i < gamingPhoneList.size(); i++) {
            if (gamingPhoneList.get(i).getId().equals(updatedGamingPhone.getId())) {
                gamingPhoneList.set(i, updatedGamingPhone);
                System.out.println("Phone updated successfully.");
                return;
            }
        }
        System.out.println("Updated Phone not found in list.");
    }

    public static Integer getPhoneToRemove() {
        if (gamingPhoneList.isEmpty()) {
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
            gamingPhoneList.removeIf(phone -> phone.getId().equals(removePhone));
            System.out.println("Phone removed successfully.");
        } else {
            System.out.println("Phone not found.");
        }
    }

    public static void removePhone() {
        System.out.println("Choose an ID of a Phone to Remove: ");
        Integer id = scanner.nextInt();
        while (id < 0 || !checkId(id)) {
            System.out.println("Invalid ID, Please Enter Another ID");
            id = scanner.nextInt();
        }
        int finalId = id;
        boolean removed = gamingPhoneList.removeIf(gamingPhone -> gamingPhone.getId().equals(finalId));

        if (removed) {
            System.out.println("GamingPhone Removed");
        } else {
            System.out.println("There is no phone with this ID");
        }
    }

    public static void displayAllPhone() {
        if (gamingPhoneList.isEmpty()) {
            System.out.println("No phones in the list");
        } else {
            System.out.println("Display All GamingPhone");
            for (GamingPhone displayGamingPhone : gamingPhoneList) {
                System.out.println(displayGamingPhone);
            }
        }
    }

    public static boolean checkId(Integer idToCheck) {
        for (GamingPhone gamingPhone : gamingPhoneList) {
            if (gamingPhone.getId().equals(idToCheck)) {
                return true;
            }
        }
        return false;
    }
}