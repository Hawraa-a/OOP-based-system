import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class BasicFeaturePhoneService {
    public static Scanner scanner = new Scanner(System.in);
    public static List<BasicFeaturePhone> basicFeaturePhoneList = new ArrayList<>();

    public static BasicFeaturePhone addPhoneInput() {
        System.out.println("Adding New BasicFeaturePhone");
        BasicFeaturePhone basicFeaturePhone = new BasicFeaturePhone();
        System.out.println("Enter the phone id");
        Integer id = scanner.nextInt();
        while (id < 0 || checkId(id)) {
            System.out.println("Input is not accepted, please enter another Id");
            id = scanner.nextInt();
        }
        basicFeaturePhone.setId(id);
        scanner.nextLine();
        basicFeaturePhone.setPrimaryFunction("Calls and text messages");
        System.out.println("Enter color Screen(true/false):");
        String colorScreen = scanner.nextLine();
        while (!colorScreen.equalsIgnoreCase("true") && !colorScreen.equalsIgnoreCase("false")) {
            colorScreen = scanner.nextLine();
        }
        Boolean hasColorScreen = Boolean.parseBoolean(colorScreen);
        basicFeaturePhone.setColorScreen(hasColorScreen);
        scanner.nextLine();
        System.out.println("Has FM Radio (true/false):");
        String fmRadio = scanner.nextLine();
        while (!fmRadio.equalsIgnoreCase("true") && !fmRadio.equalsIgnoreCase("false")) {
            fmRadio = scanner.nextLine();
        }
        Boolean hasFmRadio = Boolean.parseBoolean(fmRadio);
        basicFeaturePhone.setFmRadio(hasFmRadio);
        basicFeaturePhoneList.add(basicFeaturePhone);
        System.out.println("The phone successfully added");
        return basicFeaturePhone;
    }

    public static void save(BasicFeaturePhone basicFeaturePhone) {
        basicFeaturePhoneList.add(basicFeaturePhone);
        System.out.println("The phone successfully added");
    }

    public static BasicFeaturePhone editPhoneInput() {
        if (basicFeaturePhoneList.isEmpty()) {
            System.out.println("No phones to edit");
            return null;
        }
        System.out.println("Enter ID of Phone to Edit: ");
        Integer idPhone = scanner.nextInt();
        while (!checkId(idPhone)) {
            System.out.println("Please Enter Valid Id");
            idPhone = scanner.nextInt();
        }
        BasicFeaturePhone selectedPhone = null;
        for (BasicFeaturePhone basicFeaturePhone : basicFeaturePhoneList) {
            if (basicFeaturePhone.getId().equals(idPhone)) {
                selectedPhone = basicFeaturePhone;
                break;
            }
        }
        if (selectedPhone == null) {
            System.out.println("Phone not found.");
            return null;
        }
        System.out.println("Which attribute you want to edit: ");
        System.out.println("""
                1. Color Screen
                2. FM Radio
                3. Exit
                """);
        System.out.println("Enter Your Choice:");
        int choice = scanner.nextInt();
        scanner.nextLine();
        switch (choice) {
            case 1 -> {
                System.out.println("Edit Color Screen(true/false):");
                String newColorScreen = scanner.nextLine();
                while (!newColorScreen.equalsIgnoreCase("true") && !newColorScreen.equalsIgnoreCase("false")) {
                    newColorScreen = scanner.nextLine();
                }
                Boolean colorScreen = Boolean.parseBoolean(newColorScreen);
                selectedPhone.setColorScreen(colorScreen);
                System.out.println("Updated Successfully");
            }
            case 2 -> {
                System.out.println("Edit FM Radio(true/false):");
                String newFmRadio = scanner.nextLine();
                while (!newFmRadio.equalsIgnoreCase("true") && !newFmRadio.equalsIgnoreCase("false")) {
                    newFmRadio = scanner.nextLine();
                }
                Boolean fmRadio = Boolean.parseBoolean(newFmRadio);
                selectedPhone.setFmRadio(fmRadio);
                System.out.println("Updated Successfully");
            }
            case 3 -> {
                System.out.println("Exiting the menu");
                return selectedPhone;
            }
            default -> System.out.println("Invalid option, please enter a number from menu");
        }
        return selectedPhone;
    }

    public static void update(BasicFeaturePhone updatedPhone) {
        if (updatedPhone == null) {
            System.out.println("No updates to save.");
            return;
        }
        for (int i = 0; i < basicFeaturePhoneList.size(); i++) {
            if (basicFeaturePhoneList.get(i).getId().equals(updatedPhone.getId())) {
                basicFeaturePhoneList.set(i, updatedPhone);
                System.out.println("Phone updated successfully.");
                return;
            }
        }
        System.out.println("Updated Phone not found in list.");
    }

    public static Integer getPhoneToRemove() {
        if (basicFeaturePhoneList.isEmpty()) {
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
            basicFeaturePhoneList.removeIf(phone -> phone.getId().equals(removePhone));
            System.out.println("Phone removed successfully.");
        } else {
            System.out.println("Phone not found.");
        }
    }

    public static void displayAllPhone() {
        if (basicFeaturePhoneList.isEmpty()) {
            System.out.println("No phones in the list");
        } else {
            System.out.println("Display All FeaturePhone");
            for (BasicFeaturePhone displayBasicFeaturePhone : basicFeaturePhoneList) {
                System.out.println(displayBasicFeaturePhone);
            }
        }
    }

    public static boolean checkId(Integer idToCheck) {
        for (BasicFeaturePhone basicFeaturePhone : basicFeaturePhoneList) {
            if (basicFeaturePhone.getId().equals(idToCheck)) {
                return true;
            }
        }
        return false;
    }
}