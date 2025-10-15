import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class SeniorFeaturePhoneService {
    public static Scanner scanner = new Scanner(System.in);
    public static List<SeniorFeaturePhone> seniorFeaturePhoneList = new ArrayList<>();

    public static SeniorFeaturePhone addPhoneInput() {
        System.out.println("Adding New SeniorFeaturePhone");
        SeniorFeaturePhone seniorFeaturePhone = new SeniorFeaturePhone();
        System.out.println("Enter the phone id");
        int id = scanner.nextInt();
        while (id < 0 || checkId(id)) {
            System.out.println("Input is not accepted, please enter another Id");
            id = scanner.nextInt();
        }
        seniorFeaturePhone.setId(id);
        scanner.nextLine();
        System.out.println("Enter Large Button Size(true/false):");
        String largeButtonSize = scanner.nextLine();
        while (!largeButtonSize.equalsIgnoreCase("true") && !largeButtonSize.equalsIgnoreCase("false")) {
            largeButtonSize = scanner.nextLine();
        }
        Boolean hasLargeButtonSize = Boolean.parseBoolean(largeButtonSize);
        seniorFeaturePhone.setLargeButtonSize(hasLargeButtonSize);
        System.out.println("Enter SOS Button(true/false):");
        String sosButton = scanner.nextLine();
        while (!sosButton.equalsIgnoreCase("true") && !sosButton.equalsIgnoreCase("false")) {
            sosButton = scanner.nextLine();
        }
        Boolean hasSosButton = Boolean.parseBoolean(sosButton);
        seniorFeaturePhone.setSosButton(hasSosButton);
        scanner.nextLine();
        System.out.println("Enter Hearing Aid Compatibility(true/false):");
        String hearingAidCompatibility = scanner.nextLine();
        while (!hearingAidCompatibility.equalsIgnoreCase("true") && !hearingAidCompatibility.equalsIgnoreCase("false")){
            hearingAidCompatibility = scanner.nextLine();
        }
        Boolean hasHearingAidCompatibility = Boolean.parseBoolean(hearingAidCompatibility);
        seniorFeaturePhone.setHearingAidCompatibility(hasHearingAidCompatibility);
        scanner.nextLine();
        return seniorFeaturePhone;
    }

    public static void save(SeniorFeaturePhone seniorFeaturePhone) {
        seniorFeaturePhoneList.add(seniorFeaturePhone);
        System.out.println("The phone successfully added");
    }

    public static SeniorFeaturePhone editPhoneInput() {
        if (seniorFeaturePhoneList.isEmpty()) {
            System.out.println("No phones to edit");
            return null;
        }
        System.out.println("Enter ID of Phone to edit: ");
        Integer idPhone = scanner.nextInt();
        while (!checkId(idPhone)) {
            System.out.println("Please Enter Valid id");
            idPhone = scanner.nextInt();
        }
        SeniorFeaturePhone selectedPhone = null;
        for (SeniorFeaturePhone seniorFeaturePhone : seniorFeaturePhoneList) {
            if (seniorFeaturePhone.getId().equals(idPhone)) {
                selectedPhone = seniorFeaturePhone;
                break;
            }
        }
        if (selectedPhone == null) {
            System.out.println("Phone not found.");
            return null;
        }
        System.out.println("Which attribute you want to edit: ");
        System.out.println("""
                1. Large Button Size
                2. SOS Button
                3. Hearing Aid Compatibility
                4. Exit
                """);
        System.out.println("Enter Your Choice:");
        int choice = scanner.nextInt();
        scanner.nextLine();
        switch (choice) {
            case 1 -> {
                System.out.println("Enter New Large Button Size(true/false):");
                String newLargeButtonSize = scanner.nextLine();
                while (!newLargeButtonSize.equalsIgnoreCase("true") && !newLargeButtonSize.equalsIgnoreCase("false")) {
                    System.out.println("Please Enter (true OR false):");
                    newLargeButtonSize = scanner.nextLine();
                }
                Boolean largeButtonSize = Boolean.parseBoolean(newLargeButtonSize);
                selectedPhone.setLargeButtonSize(largeButtonSize);
                System.out.println("Updated Successfully");
            }
            case 2 -> {
                System.out.println("Enter New SOS Button(true/false):");
                String newSosButton = scanner.nextLine();
                while (!newSosButton.equalsIgnoreCase("true") && !newSosButton.equalsIgnoreCase("false")) {
                    System.out.println("Please Enter (true OR false):");
                    newSosButton = scanner.nextLine();
                }
                Boolean sosButton = Boolean.parseBoolean(newSosButton);
                selectedPhone.setSosButton(sosButton);
                System.out.println("Updated Successfully");
            }
            case 3 -> {
                System.out.println("Enter New Hearing Aid Compatibility(true/false):");
                String newHearingAidCompatibility = scanner.nextLine();
                while (!newHearingAidCompatibility.equalsIgnoreCase("true") && !newHearingAidCompatibility.equalsIgnoreCase("false")) {
                    newHearingAidCompatibility = scanner.nextLine();
                }
                Boolean hearingAidCompatibility = Boolean.parseBoolean(newHearingAidCompatibility);
                selectedPhone.setHearingAidCompatibility(hearingAidCompatibility);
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

    public static void update(SeniorFeaturePhone updatedPhone) {
        if (updatedPhone == null) {
            System.out.println("No updates to save.");
            return;
        }
        for (int i = 0; i < seniorFeaturePhoneList.size(); i++) {
            if (seniorFeaturePhoneList.get(i).getId().equals(updatedPhone.getId())) {
                seniorFeaturePhoneList.set(i, updatedPhone);
                System.out.println("Phone updated successfully.");
                return;
            }
        }
        System.out.println("Updated Phone not found in list.");
    }

    public static Integer getPhoneToRemove() {
        if (seniorFeaturePhoneList.isEmpty()) {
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
            seniorFeaturePhoneList.removeIf(phone -> phone.getId().equals(removePhone));
            System.out.println("Phone removed successfully.");
        } else {
            System.out.println("Phone not found.");
        }
    }

    public static void displayAllPhone() {
        if (seniorFeaturePhoneList.isEmpty()) {
            System.out.println("No phones in the list");
        } else {
            System.out.println("Display All SeniorFeaturePhone");
            for (SeniorFeaturePhone displaySeniorFeaturePhone : seniorFeaturePhoneList) {
                System.out.println(displaySeniorFeaturePhone);
            }
        }
    }

    public static boolean checkId(Integer idToCheck) {
        for (SeniorFeaturePhone seniorFeaturePhone : seniorFeaturePhoneList) {
            if (seniorFeaturePhone.getId().equals(idToCheck)) {
                return true;
            }
        }
        return false;
    }
}