import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class FeaturePhoneService {
    public static Scanner scanner = new Scanner(System.in);
    public static List<FeaturePhone> featurePhoneList = new ArrayList<>();

    public static void addPhone() {
        System.out.println("Adding New FeaturePhone");
        boolean flag = true;
        while (flag) {
            FeaturePhone featurePhone = new FeaturePhone();
            boolean isUnique = true;
            if (isUnique) {
                System.out.println("Enter the phone id");
                Integer id = scanner.nextInt();
                while (id == null || id < 0 || checkId(id)) {
                    System.out.println("Input is not accepted, please enter another Id");
                    id = scanner.nextInt();
                }
                featurePhone.setId(id);
            }
            scanner.nextLine();
            System.out.println("Enter SIM Type:");
            String simType = scanner.nextLine();
            featurePhone.setSimType(simType);
            System.out.println("Enter Screen Size:");
            Double screenSize = scanner.nextDouble();
            featurePhone.setScreenSize(screenSize);
            System.out.println("Has Flashlight (true/false):");
            Boolean hasFlashlight = scanner.nextBoolean();
            scanner.nextLine();
            featurePhone.setHasFlashlight(hasFlashlight);
            featurePhoneList.add(featurePhone);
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
        for (FeaturePhone featurePhone : featurePhoneList) {
            if (featurePhone.getId().equals(idPhone)) {
                System.out.println(featurePhone);
                scanner.nextLine();
                System.out.println("Edit SIM Type:");
                String newSimType = scanner.nextLine();
                featurePhone.setSimType(newSimType);
                System.out.println("Edit Screen Size:");
                Double newScreenSize = scanner.nextDouble();
                scanner.nextLine();
                featurePhone.setScreenSize(newScreenSize);
                System.out.println("Edit Has Flashlight (true/false):");
                Boolean newHasFlashlight = scanner.nextBoolean();
                scanner.nextLine();
                featurePhone.setHasFlashlight(newHasFlashlight);
                System.out.println("FeaturePhone Updated");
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
        boolean removed = featurePhoneList.removeIf(featurePhone -> featurePhone.getId().equals(finalId));

        if (removed) {
            System.out.println("FeaturePhone Removed");
        } else {
            System.out.println("There is no phone with this ID");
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