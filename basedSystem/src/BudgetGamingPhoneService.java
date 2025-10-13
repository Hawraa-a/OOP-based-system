import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class BudgetGamingPhoneService {
    public static Scanner scanner = new Scanner(System.in);
    public static List<BudgetGamingPhone> budgetGamingPhoneList = new ArrayList<>();

    public static void addPhone() {
        System.out.println("Adding New BudgetGamingPhone");
        boolean flag = true;
        while (flag) {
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
            System.out.println("Enter Game Booster Software(true/false):");
            Boolean gameBoosterSoftware = scanner.nextBoolean();
            budgetGamingPhone.setGameBoosterSoftware(gameBoosterSoftware);
            System.out.println("Enter Ram Size:");
            Integer ramSize = scanner.nextInt();
            budgetGamingPhone.setRamSize(ramSize);
            budgetGamingPhoneList.add(budgetGamingPhone);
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
        BudgetGamingPhone phoneToEdit = null;
        for (BudgetGamingPhone budgetGamingPhone : budgetGamingPhoneList) {
            if (budgetGamingPhone.getId().equals(idPhone)) {
                phoneToEdit = budgetGamingPhone;
                boolean editing = true;
                while (editing) {
                    editMenu();
                    System.out.println("Enter Your Choice:");
                    Integer choice = scanner.nextInt();
                    scanner.nextLine();
                    if (choice == 1) {
                        System.out.println("Enter New Processor Clock Speed:");
                        Double newProcessorClockSpeed = scanner.nextDouble();
                        phoneToEdit.setProcessorClockSpeed(newProcessorClockSpeed);
                        System.out.println("Processor Clock Speed Updated Successfully");
                    } else if (choice == 2) {
                        System.out.println("Enter New Ram Size:");
                        Integer newRamSize = scanner.nextInt();
                        phoneToEdit.setRamSize(newRamSize);
                        System.out.println("Ram Size Updated Successfully");
                    } else if (choice == 3) {
                        System.out.println("Enter New Game Booster Software(true/false):");
                        Boolean newGameBoosterSoftware = scanner.nextBoolean();
                        phoneToEdit.setGameBoosterSoftware(newGameBoosterSoftware);
                        System.out.println("Game Booster Software Updated Successfully");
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
        Integer id = scanner.nextInt();
        while (id < 0 || !checkId(id)) {
            System.out.println("Invalid ID, Please Enter Another ID");
            id = scanner.nextInt();
        }
        int finalId = id;
        boolean removed = budgetGamingPhoneList.removeIf(budgetGamingPhone -> budgetGamingPhone.getId().equals(finalId));

        if (removed) {
            System.out.println("BudgetGamingPhone Removed");
        } else {
            System.out.println("There is no phone with this ID");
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

    public static void editMenu() {
        System.out.println("""
                1. Processor Clock Speed
                2. Ram Size
                3. Game Booster Software
                4. Exit
                """);
    }
}
