import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class BudgetGamingPhoneService {
    public static Scanner scanner = new Scanner(System.in);
    public static List<BudgetGamingPhone> budgetGamingPhoneList = new ArrayList<>();

    public static BudgetGamingPhone addPhoneInput() {
        System.out.println("Adding New BudgetGamingPhone");
        BudgetGamingPhone budgetGamingPhone = new BudgetGamingPhone();
        System.out.println("Enter the phone id");
        Integer id = scanner.nextInt();
        while (id < 0 || checkId(id)) {
            System.out.println("Input is not accepted, please enter another Id");
            id = scanner.nextInt();
        }
        budgetGamingPhone.setId(id);
        scanner.nextLine();
        System.out.println("Enter Processor Clock Speed:");
        Double processorClockSpeed = scanner.nextDouble();
        budgetGamingPhone.setProcessorClockSpeed(processorClockSpeed);
        scanner.nextLine();
        System.out.println("Enter Game Booster Software(true/false):");
        String gameBoosterSoftware = scanner.nextLine();
        while (!gameBoosterSoftware.equalsIgnoreCase("true") && !gameBoosterSoftware.equalsIgnoreCase("false")) {
            gameBoosterSoftware = scanner.nextLine();
        }
        Boolean hasGameBoosterSoftware = Boolean.parseBoolean(gameBoosterSoftware);
        budgetGamingPhone.setGameBoosterSoftware(hasGameBoosterSoftware);
        System.out.println("Enter Ram Size:");
        Integer ramSize = scanner.nextInt();
        budgetGamingPhone.setRamSize(ramSize);

        return budgetGamingPhone;
    }

    public static void save(BudgetGamingPhone budgetGamingPhone) {
        budgetGamingPhoneList.add(budgetGamingPhone);
        System.out.println("The phone successfully added");
    }

    public static BudgetGamingPhone editPhoneInput() {

        if (budgetGamingPhoneList.isEmpty()) {
            System.out.println("No phones to edit");
            return null;
        }
        System.out.println("Enter ID of Phone to edit: ");
        Integer idPhone = scanner.nextInt();
        while (!checkId(idPhone)) {
            System.out.println("Please Enter Valid id");
            idPhone = scanner.nextInt();
        }
        BudgetGamingPhone selectedPhone = null;
        for (BudgetGamingPhone phone : budgetGamingPhoneList) {
            if (phone.getId().equals(idPhone)) {
                selectedPhone = phone;
                break;
            }
        }
        if (selectedPhone == null) {
            System.out.println("Phone not found.");
            return null;
        }
        System.out.println("Which attribute you want to edit: ");
        System.out.println("""
                1. Processor Clock Speed
                2. Ram Size
                3. Game Booster Software
                4. Exit
                """);
        System.out.println("Enter Your Choice:");
        int choice = scanner.nextInt();
        scanner.nextLine();
        switch (choice) {
            case 1 -> {
                System.out.println("Edit Processor Clock Speed:");
                Double newProcessorClockSpeed = scanner.nextDouble();
                selectedPhone.setProcessorClockSpeed(newProcessorClockSpeed);
                System.out.println("Updated Successfully");
            }
            case 2 -> {
                System.out.println("Edit Ram Size:");
                Integer newRamSize = scanner.nextInt();
                selectedPhone.setRamSize(newRamSize);
                System.out.println("Updated Successfully");
            }
            case 3 -> {
                System.out.println("Edit Game Booster Software(true/false):");
                String newGameBoosterSoftware = scanner.nextLine();
                while (!newGameBoosterSoftware.equalsIgnoreCase("true") && !newGameBoosterSoftware.equalsIgnoreCase("false")) {
                    newGameBoosterSoftware = scanner.nextLine();
                }
                Boolean gameBoosterSoftware = Boolean.parseBoolean(newGameBoosterSoftware);
                selectedPhone.setGameBoosterSoftware(gameBoosterSoftware);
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

    public static void update(BudgetGamingPhone updatedPhone) {
        if (updatedPhone == null) {
            System.out.println("No updates to save.");
            return;
        }
        for (int i = 0; i < budgetGamingPhoneList.size(); i++) {
            if (budgetGamingPhoneList.get(i).getId().equals(updatedPhone.getId())) {
                budgetGamingPhoneList.set(i, updatedPhone);
                System.out.println("Phone updated successfully.");
                return;
            }
        }
        System.out.println("Updated Phone not found in list.");
    }

    public static Integer getPhoneToRemove() {
        if (budgetGamingPhoneList.isEmpty()) {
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
            budgetGamingPhoneList.removeIf(phone -> phone.getId().equals(removePhone));
            System.out.println("Phone removed successfully.");
        } else {
            System.out.println("Phone not found.");
        }
    }

    public static void displayAllPhone() {
        if (budgetGamingPhoneList.isEmpty()) {
            System.out.println("No phones in the list");
        } else {
            System.out.println("Display All budgetGaming");
            for (BudgetGamingPhone displayBudgetGamingPhone : budgetGamingPhoneList) {
                System.out.println(displayBudgetGamingPhone);
            }
        }
    }

    public static boolean checkId(Integer idToCheck) {
        for (BudgetGamingPhone budgetGamingPhone : budgetGamingPhoneList) {
            if (budgetGamingPhone.getId().equals(idToCheck)) {
                return true;
            }
        }
        return false;
    }
}