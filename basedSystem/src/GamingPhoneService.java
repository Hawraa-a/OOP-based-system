import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class GamingPhoneService {
    public static Scanner scanner = new Scanner(System.in);
    public static List<GamingPhone> gamingPhoneList = new ArrayList<>();

    public static void addPhone() {
        System.out.println("Adding New GamingPhone");
        boolean flag = true;
        while (flag) {
            GamingPhone gamingPhone = new GamingPhone();
            boolean isUnique = true;
            if (isUnique) {
                System.out.println("Enter the phone id");
                Integer id = scanner.nextInt();
                while (id == null || id < 0 || checkId(id)) {
                    System.out.println("Input is not accepted, please enter another Id");
                    id = scanner.nextInt();
                }
                gamingPhone.setId(id);
            }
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
            System.out.println("Do you want to continue press (c) or press anything else to exit!");
            String userInput = scanner.nextLine();
            if (!userInput.equalsIgnoreCase("c")) {
                flag = false;
            }
        }
    }

    public static void editExistingPhone() {
        System.out.println("Enter ID of Phone to Edit: ");
        Integer idPhone = scanner.nextInt();
        while (idPhone == null || !checkId(idPhone)) {
            System.out.println("Please Enter Valid Id");
            idPhone = scanner.nextInt();
        }
        for (GamingPhone gamingPhone : gamingPhoneList) {
            if (gamingPhone.getId().equals(idPhone)) {
                System.out.println(gamingPhone);
                scanner.nextLine();
                System.out.println("Edit GPU:");
                String newGpu = scanner.nextLine();
                gamingPhone.setGpu(newGpu);
                System.out.println("Edit Charging Speed:");
                Integer newChargingSpeed = scanner.nextInt();
                gamingPhone.setChargingSpeed(newChargingSpeed);
                System.out.println("Edit Refresh Rate:");
                Integer newRefreshRate = scanner.nextInt();
                gamingPhone.setRefreshRate(newRefreshRate);
                System.out.println("GamingPhone Updated");
            }
        }
    }

    public static void removePhone() {
        System.out.println("Choose an ID of a Phone to Remove: ");
        Integer id = scanner.nextInt();
        while (id < 0) {
            System.out.println("Invalid ID, Please Enter Another ID");
            id = scanner.nextInt();
        }
        final Integer finalId = id;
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
