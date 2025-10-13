import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class ProGamingPhoneService {
    public static Scanner scanner = new Scanner(System.in);
    public static List<ProGamingPhone> proGamingPhoneList = new ArrayList<>();

    public static void addPhone() {
        System.out.println("Adding New ProGamingPhone");
        boolean flag = true;
        while (flag) {
            ProGamingPhone proGamingPhone = new ProGamingPhone();
            System.out.println("Enter the phone id");
            int id = scanner.nextInt();
            while (id < 0 || checkId(id)) {
                System.out.println("Input is not accepted, please enter another Id");
                id = scanner.nextInt();
            }
            proGamingPhone.setId(id);
            scanner.nextLine();
            System.out.println("Enter Shoulder Triggers(Physical/touch-sensitive):");
            String shoulderTriggers = scanner.nextLine();
            proGamingPhone.setShoulderTriggers(shoulderTriggers);
            System.out.println("Enter Cooling System Type:");
            String CoolingSystemType = scanner.nextLine();
            proGamingPhone.setCoolingSystemType(CoolingSystemType);
            System.out.println("Enter Refresh Rate:");
            Integer DisplayRefreshRate = scanner.nextInt();
            scanner.nextLine();
            proGamingPhone.setDisplayRefreshRate(DisplayRefreshRate);
            proGamingPhoneList.add(proGamingPhone);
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
        ProGamingPhone phoneToEdit = null;
        for (ProGamingPhone proGamingPhone : proGamingPhoneList) {
            if (proGamingPhone.getId().equals(idPhone)) {
                phoneToEdit = proGamingPhone;
                boolean editing = true;
                while (editing) {
                    editMenu();
                    System.out.println("Enter Your Choice:");
                    int choice = scanner.nextInt();
                    scanner.nextLine();
                    if (choice == 1) {
                        System.out.println("Enter New Shoulder Triggers(Physical/touch-sensitive):");
                        String newShoulderTriggers = scanner.nextLine();
                        phoneToEdit.setShoulderTriggers(newShoulderTriggers);
                        System.out.println("Shoulder Triggers Updated Successfully");
                    } else if (choice == 2) {
                        System.out.println("Enter New Cooling System Type:");
                        String newCoolingSystemType = scanner.nextLine();
                        phoneToEdit.setCoolingSystemType(newCoolingSystemType);
                        System.out.println("Cooling System Type Updated Successfully");
                    } else if (choice == 3) {
                        System.out.println("Enter New Display Refresh Rate:");
                        Integer newDisplayRefreshRate = scanner.nextInt();
                        scanner.nextLine();
                        phoneToEdit.setDisplayRefreshRate(newDisplayRefreshRate);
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
        boolean removed = proGamingPhoneList.removeIf(proGamingPhone -> proGamingPhone.getId().equals(finalId));

        if (removed) {
            System.out.println("ProGamingPhone Removed");
        } else {
            System.out.println("There is no phone with this ID");
        }
    }

    public static void displayAllPhone() {
        if (proGamingPhoneList.isEmpty()) {
            System.out.println("No phones in the list");
        } else {
            System.out.println("Display All ProGamingPhone");
            for (ProGamingPhone displayProGamingPhone : proGamingPhoneList) {
                System.out.println(displayProGamingPhone);
            }
        }
    }

    public static boolean checkId(Integer idToCheck) {
        for (ProGamingPhone proGamingPhone : proGamingPhoneList) {
            if (proGamingPhone.getId().equals(idToCheck)) {
                return true;
            }
        }
        return false;
    }

    public static void editMenu() {
        System.out.println("""
                1. Shoulder Triggers
                2. Cooling System Type
                3. Display Refresh Rate
                4. Exit
                """);
    }
}