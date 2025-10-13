import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class FoldablePhoneService {
    public static Scanner scanner = new Scanner(System.in);
    public static List<FoldablePhone> foldablePhoneList = new ArrayList<>();

    public static void addPhone() {
        System.out.println("Adding New FoldablePhone");
        boolean flag = true;
        while (flag) {
            FoldablePhone foldablePhone = new FoldablePhone();
            System.out.println("Enter the phone id");
            Integer id = scanner.nextInt();
            while (id < 0 || checkId(id)) {
                System.out.println("Input is not accepted, please enter another Id");
                id = scanner.nextInt();
            }
            foldablePhone.setId(id);
            scanner.nextLine();
            System.out.println("Enter Folding Mechanism:");
            String foldingMechanism = scanner.nextLine();
            foldablePhone.setFoldingMechanism(foldingMechanism);
            System.out.println("Enter Screen Durability Folds:");
            Integer screenDurabilityFolds = scanner.nextInt();
            scanner.nextLine();
            foldablePhone.setScreenDurabilityFolds(screenDurabilityFolds);
            System.out.println("Enter Outer Display Size:");
            Double outerDisplaySize = scanner.nextDouble();
            scanner.nextLine();
            foldablePhone.setOuterDisplaySize(outerDisplaySize);
            foldablePhoneList.add(foldablePhone);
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
        FoldablePhone phoneToEdit = null;
        for (FoldablePhone foldablePhone : foldablePhoneList) {
            if (foldablePhone.getId().equals(idPhone)) {
                phoneToEdit = foldablePhone;
                boolean editing = true;
                while (editing) {
                    editMenu();
                    System.out.println("Enter Your Choice:");
                    int choice = scanner.nextInt();
                    scanner.nextLine();
                    if (choice == 1) {
                        System.out.println("Enter New Folding Mechanism:");
                        String newFoldingMechanism = scanner.nextLine();
                        phoneToEdit.setFoldingMechanism(newFoldingMechanism);
                        System.out.println("Folding Mechanism Updated Successfully");
                    } else if (choice == 2) {
                        System.out.println("Enter New Screen Durability Folds:");
                        Integer newScreenDurabilityFolds = scanner.nextInt();
                        phoneToEdit.setScreenDurabilityFolds(newScreenDurabilityFolds);
                        System.out.println("Screen Durability Folds Updated Successfully");
                    } else if (choice == 3) {
                        System.out.println("Enter New Outer Display Size:");
                        Double newOuterDisplaySize = scanner.nextDouble();
                        phoneToEdit.setOuterDisplaySize(newOuterDisplaySize);
                        System.out.println("Outer Display Size Updated Successfully");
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
        boolean removed = foldablePhoneList.removeIf(foldablePhone -> foldablePhone.getId().equals(finalId));

        if (removed) {
            System.out.println("FoldablePhone Removed");
        } else {
            System.out.println("There is no phone with this ID");
        }
    }

    public static void displayAllPhone() {
        if (foldablePhoneList.isEmpty()) {
            System.out.println("No phones in the list");
        } else {
            System.out.println("Display All FlagshipPhone");
            for (FoldablePhone displayFoldablePhone : foldablePhoneList) {
                System.out.println(displayFoldablePhone);
            }
        }
    }

    public static boolean checkId(Integer idToCheck) {
        for (FoldablePhone foldablePhone : foldablePhoneList) {
            if (foldablePhone.getId().equals(idToCheck)) {
                return true;
            }
        }
        return false;
    }

    public static void editMenu() {
        System.out.println("""
                1. Folding Mechanism
                2. Screen Durability Folds
                3. Outer Display Size
                4. Exit
                """);
    }
}