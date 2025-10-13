import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class FlagshipPhoneService {
    public static Scanner scanner = new Scanner(System.in);
    public static List<FlagshipPhone> flagshipPhoneList = new ArrayList<>();

    public static void addPhone() {
        System.out.println("Adding New FlagshipPhone");
        boolean flag = true;
        while (flag) {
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
            flagshipPhone.setWirelessChargingSpeed(wirelessChargingSpeed);
            flagshipPhoneList.add(flagshipPhone);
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
        while (!checkId(idPhone)) {
            System.out.println("Please Enter Valid Id");
            idPhone = scanner.nextInt();
        }
        FlagshipPhone phoneToEdit = null;
        for (FlagshipPhone flagshipPhone : flagshipPhoneList) {
            if (flagshipPhone.getId().equals(idPhone)) {
                phoneToEdit = flagshipPhone;
                boolean editing = true;
                while (editing) {
                    editMenu();
                    System.out.println("Enter Your Choice:");
                    int choice = scanner.nextInt();
                    scanner.nextLine();
                    if (choice == 1) {
                        System.out.println("Enter New Processor Model:");
                        String newProcessorModel = scanner.nextLine();
                        phoneToEdit.setProcessorModel(newProcessorModel);
                        System.out.println("Processor Model Updated Successfully");
                    } else if (choice == 2) {
                        System.out.println("Enter New Biometric Security:");
                        String newBiometricSecurity = scanner.nextLine();
                        phoneToEdit.setBiometricSecurity(newBiometricSecurity);
                        System.out.println("Biometric Security Updated Successfully");
                    } else if (choice == 3) {
                        System.out.println("Enter New Wireless Charging Speed:");
                        Double newWirelessChargingSpeed = scanner.nextDouble();
                        phoneToEdit.setWirelessChargingSpeed(newWirelessChargingSpeed);
                        System.out.println("Wireless Charging Speed Updated Successfully");
                    } else if (choice == 4) {
                        editing = false;
                        System.out.println("Exiting Edit Menu");
                    } else {
                        System.out.println("Please Enter A Number From The Menu");
                    }
                }
            }
        }
    }

    public static void removePhone() {
        System.out.println("Choose an ID of a Phone to Remove: ");
        int id = scanner.nextInt();
        while (id < 0 || !checkId(id)) {
            System.out.println("Invalid ID, Please Enter Another ID");
            id = scanner.nextInt();
        }
        int finalId = id;
        boolean removed = flagshipPhoneList.removeIf(flagshipPhone -> flagshipPhone.getId().equals(finalId));

        if (removed) {
            System.out.println("FlagshipPhone Removed");
        } else {
            System.out.println("There is no phone with this ID");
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

    public static void editMenu() {
        System.out.println("""
                1. Processor Model
                2. Biometric Security
                3. Wireless Charging Speed
                4. Exit
                """);
    }
}