import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class FlagshipPhoneService {
    public static Scanner scanner = new Scanner(System.in);
    public static List<FlagshipPhone> flagshipPhoneList = new ArrayList<>();

    public static FlagshipPhone addPhoneInput() {
        System.out.println("Adding New FlagshipPhone");
        FlagshipPhone flagshipPhone = new FlagshipPhone();
        System.out.println("Enter the phone id");
        Integer id = scanner.nextInt();
        while (id < 0 || checkId(id)) {
            System.out.println("Input is not accepted, please enter another Id");
            id = scanner.nextInt();
        }
        flagshipPhone.setId(id);
        scanner.nextLine();
        System.out.println("Enter Processor Model:");
        String processorModel = scanner.nextLine();
        flagshipPhone.setProcessorModel(processorModel);
        System.out.println("Enter Biometric Security:");
        String biometricSecurity = scanner.nextLine();
        flagshipPhone.setBiometricSecurity(biometricSecurity);
        System.out.println("Enter Wireless Charging Speed:");
        Double wirelessChargingSpeed = scanner.nextDouble();
        scanner.nextLine();
        flagshipPhone.setWirelessChargingSpeed(wirelessChargingSpeed);

        return flagshipPhone;
    }

    public static void save(FlagshipPhone flagshipPhone) {
        flagshipPhoneList.add(flagshipPhone);
        System.out.println("The phone successfully added");
    }

    public static FlagshipPhone editPhoneInput() {
        if (flagshipPhoneList.isEmpty()) {
            System.out.println("No phones to edit");
            return null;
        }
        System.out.println("Enter ID of Phone to edit: ");
        Integer idPhone = scanner.nextInt();
        while (!checkId(idPhone)) {
            System.out.println("Please Enter Valid id");
            idPhone = scanner.nextInt();
        }
        FlagshipPhone selectedPhone = null;
        for (FlagshipPhone flagshipPhone : flagshipPhoneList) {
            if (flagshipPhone.getId().equals(idPhone)) {
                selectedPhone = flagshipPhone;
                break;
            }
        }
        if (selectedPhone == null) {
            System.out.println("Phone not found.");
            return null;
        }
        System.out.println("Which attribute you want to edit: ");
        System.out.println("""
                1. Processor Model
                2. Biometric Security
                3. Wireless Charging Speed
                4. Exit
                """);
        System.out.println("Enter Your Choice:");
        int choice = scanner.nextInt();
        scanner.nextLine();
        switch (choice) {
            case 1 -> {
                System.out.println("Edit Processor Model:");
                String newProcessorModel = scanner.nextLine();
                selectedPhone.setProcessorModel(newProcessorModel);
                System.out.println("Updated Successfully");
            }
            case 2 -> {
                System.out.println("Edit Biometric Security:");
                String newBiometricSecurity = scanner.nextLine();
                selectedPhone.setBiometricSecurity(newBiometricSecurity);
                System.out.println("Updated Successfully");
            }
            case 3 -> {
                System.out.println("Edit Wireless Charging Speed:");
                Double newWirelessChargingSpeed = scanner.nextDouble();
                scanner.nextLine();
                selectedPhone.setWirelessChargingSpeed(newWirelessChargingSpeed);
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

    public static void update(FlagshipPhone updatedPhone) {
        if (updatedPhone == null) {
            System.out.println("No updates to save.");
            return;
        }
        for (int i = 0; i < flagshipPhoneList.size(); i++) {
            if (flagshipPhoneList.get(i).getId().equals(updatedPhone.getId())) {
                flagshipPhoneList.set(i, updatedPhone);
                System.out.println("Phone updated successfully.");
                return;
            }
        }
        System.out.println("Updated Phone not found in list.");
    }

    public static Integer getPhoneToRemove() {
        if (flagshipPhoneList.isEmpty()) {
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
            flagshipPhoneList.removeIf(phone -> phone.getId().equals(removePhone));
            System.out.println("Phone removed successfully.");
        } else {
            System.out.println("Phone not found.");
        }
    }

    public static void displayAllPhone() {
        if (flagshipPhoneList.isEmpty()) {
            System.out.println("No phones in the list");
        } else {
            System.out.println("Display All FlagshipPhone");
            for (FlagshipPhone displayFlagshipPhone : flagshipPhoneList) {
                System.out.println(displayFlagshipPhone);
            }
        }
    }

    public static boolean checkId(Integer idToCheck) {
        for (FlagshipPhone flagshipPhone : flagshipPhoneList) {
            if (flagshipPhone.getId().equals(idToCheck)) {
                return true;
            }
        }
        return false;
    }
}