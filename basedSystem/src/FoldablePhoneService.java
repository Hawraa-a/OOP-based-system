import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class FoldablePhoneService {
    public static Scanner scanner = new Scanner(System.in);
    public static List<FoldablePhone> foldablePhoneList = new ArrayList<>();

    public static FoldablePhone addPhoneInput() {
        System.out.println("Adding New FoldablePhone");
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

        return foldablePhone;
    }

    public static void save(FoldablePhone foldablePhone) {
        foldablePhoneList.add(foldablePhone);
        System.out.println("The phone successfully added");
    }

    public static FoldablePhone editPhoneInput() {
        if (foldablePhoneList.isEmpty()) {
            System.out.println("No phones to edit");
            return null;
        }
        System.out.println("Enter ID of Phone to edit: ");
        Integer idPhone = scanner.nextInt();
        while (!checkId(idPhone)) {
            System.out.println("Please Enter Valid id");
            idPhone = scanner.nextInt();
        }
        FoldablePhone selectedPhone = null;
        for (FoldablePhone foldablePhone : foldablePhoneList) {
            if (foldablePhone.getId().equals(idPhone)) {
                selectedPhone = foldablePhone;
                break;
            }
        }
        if (selectedPhone == null) {
            System.out.println("Phone not found.");
            return null;
        }
        System.out.println("Which attribute you want to edit: ");
        System.out.println("""
                1. Folding Mechanism
                2. Screen Durability Folds
                3. Outer Display Size
                4. Exit
                """);
        System.out.println("Enter Your Choice:");
        int choice = scanner.nextInt();
        scanner.nextLine();
        switch (choice) {
            case 1 -> {
                System.out.println("Edit Folding Mechanism:");
                String newFoldingMechanism = scanner.nextLine();
                selectedPhone.setFoldingMechanism(newFoldingMechanism);
                System.out.println("Updated Successfully");
            }
            case 2 -> {
                System.out.println("Edit Screen Durability Folds:");
                Integer newScreenDurabilityFolds = scanner.nextInt();
                scanner.nextLine();
                selectedPhone.setScreenDurabilityFolds(newScreenDurabilityFolds);
                System.out.println("Updated Successfully");
            }
            case 3 -> {
                System.out.println("Edit Outer Display Size:");
                Double newOuterDisplaySize = scanner.nextDouble();
                scanner.nextLine();
                selectedPhone.setOuterDisplaySize(newOuterDisplaySize);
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

    public static void update(FoldablePhone updatedPhone) {
        if (updatedPhone == null) {
            System.out.println("No updates to save.");
            return;
        }
        for (int i = 0; i < foldablePhoneList.size(); i++) {
            if (foldablePhoneList.get(i).getId().equals(updatedPhone.getId())) {
                foldablePhoneList.set(i, updatedPhone);
                System.out.println("Phone updated successfully.");
                return;
            }
        }
        System.out.println("Updated Phone not found in list.");
    }

    public static Integer getPhoneToRemove() {
        if (foldablePhoneList.isEmpty()) {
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
            foldablePhoneList.removeIf(phone -> phone.getId().equals(removePhone));
            System.out.println("Phone removed successfully.");
        } else {
            System.out.println("Phone not found.");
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
}