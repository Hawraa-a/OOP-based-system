import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class SeniorFeaturePhoneService {
    public static Scanner scanner = new Scanner(System.in);
    public static List<SeniorFeaturePhone> seniorFeaturePhoneList = new ArrayList<>();

    public static void addPhone() {
        System.out.println("Adding New ProGamingPhone");
        boolean flag = true;
        while (flag) {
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
        Boolean largeButtonSize = scanner.nextBoolean();
        seniorFeaturePhone.setLargeButtonSize(largeButtonSize);
        System.out.println("Enter SOS Button(true/false):");
        Boolean sosButton = scanner.nextBoolean();
        seniorFeaturePhone.setSosButton(sosButton);
        scanner.nextLine();
        System.out.println("Enter Hearing Aid Compatibility(true/false):");
        Boolean hearingAidCompatibility = scanner.nextBoolean();
        seniorFeaturePhone.setHearingAidCompatibility(hearingAidCompatibility);
        scanner.nextLine();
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
        SeniorFeaturePhone phoneToEdit = null;
        for (SeniorFeaturePhone seniorFeaturePhone : seniorFeaturePhoneList) {
            if (seniorFeaturePhone.getId().equals(idPhone)) {
                phoneToEdit = seniorFeaturePhone;
                boolean editing = true;
                while (editing) {
                    editMenu();
                    System.out.println("Enter Your Choice:");
                    int choice = scanner.nextInt();
                    scanner.nextLine();
                    if (choice == 1) {
                        System.out.println("Enter New Large Button Size(true/false):");
                        Boolean newLargeButtonSize = scanner.nextBoolean();
                        phoneToEdit.setLargeButtonSize(newLargeButtonSize);
                        System.out.println("Large Button Size Updated Successfully");
                    } else if (choice == 2) {
                        System.out.println("Enter New SOS Button(true/false):");
                        Boolean newSosButton = scanner.nextBoolean();
                        phoneToEdit.setSosButton(newSosButton);
                        System.out.println(" SOS Button Updated Successfully");
                    } else if (choice == 3) {
                        System.out.println("Enter New Hearing Aid Compatibility(true/false):");
                        Boolean newHearingAidCompatibility = scanner.nextBoolean();
                        phoneToEdit.setHearingAidCompatibility(newHearingAidCompatibility);
                        System.out.println("Hearing Aid Compatibility Updated Successfully");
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
        boolean removed = seniorFeaturePhoneList.removeIf(seniorFeaturePhone -> seniorFeaturePhone.getId().equals(finalId));

        if (removed) {
            System.out.println("SeniorFeaturePhone Removed");
        } else {
            System.out.println("There is no phone with this ID");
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

    public static void editMenu() {
        System.out.println("""
                1. Large Button Size
                2. SOS Button
                3. Hearing Aid Compatibility
                4. Exit
                """);
    }
}