import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class RuggedFeaturePhoneService {
    public static Scanner scanner = new Scanner(System.in);
    public static List<RuggedFeaturePhone> ruggedFeaturePhoneList = new ArrayList<>();

    public static void addPhone() {
        System.out.println("Adding New ProGamingPhone");
        boolean flag = true;
        while (flag) {
            RuggedFeaturePhone ruggedFeaturePhone = new RuggedFeaturePhone();
            System.out.println("Enter the phone id");
            int id = scanner.nextInt();
            while (id < 0 || checkId(id)) {
                System.out.println("Input is not accepted, please enter another Id");
                id = scanner.nextInt();
            }
            ruggedFeaturePhone.setId(id);
            scanner.nextLine();
            System.out.println("Enter IP Rating:");
            String ipRating = scanner.nextLine();
            ruggedFeaturePhone.setIpRating(ipRating);
            System.out.println("Enter Drop Test Height:");
            Double dropTestHeight = scanner.nextDouble();
            ruggedFeaturePhone.setDropTestHeight(dropTestHeight);
            scanner.nextLine();
            System.out.println("Enter Battery Standby Days:");
            Integer batteryStandbyDays = scanner.nextInt();
            ruggedFeaturePhone.setBatteryStandbyDays(batteryStandbyDays);
            scanner.nextLine();
            ruggedFeaturePhoneList.add(ruggedFeaturePhone);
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
        RuggedFeaturePhone phoneToEdit = null;
        for (RuggedFeaturePhone ruggedFeaturePhone : ruggedFeaturePhoneList) {
            if (ruggedFeaturePhone.getId().equals(idPhone)) {
                phoneToEdit = ruggedFeaturePhone;
                boolean editing = true;
                while (editing) {
                    editMenu();
                    System.out.println("Enter Your Choice:");
                    int choice = scanner.nextInt();
                    scanner.nextLine();
                    if (choice == 1) {
                        System.out.println("Enter New IP Rating:");
                        String newIpRating = scanner.nextLine();
                        phoneToEdit.setIpRating(newIpRating);
                        System.out.println("IP Rating Updated Successfully");
                    } else if (choice == 2) {
                        System.out.println("Enter New Drop Test Height:");
                        Double newDropTestHeight = scanner.nextDouble();
                        phoneToEdit.setDropTestHeight(newDropTestHeight);
                        System.out.println("Drop Test Height Updated Successfully");
                    } else if (choice == 3) {
                        System.out.println("Enter New Battery Standby Days:");
                        Integer newBatteryStandbyDays = scanner.nextInt();
                        phoneToEdit.setBatteryStandbyDays(newBatteryStandbyDays);
                        System.out.println("Battery Standby Days Updated Successfully");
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
        boolean removed = ruggedFeaturePhoneList.removeIf(ruggedFeaturePhone -> ruggedFeaturePhone.getId().equals(finalId));

        if (removed) {
            System.out.println("RuggedFeaturePhone Removed");
        } else {
            System.out.println("There is no phone with this ID");
        }
    }

    public static void displayAllPhone() {
        if (ruggedFeaturePhoneList.isEmpty()) {
            System.out.println("No phones in the list");
        } else {
            System.out.println("Display All RuggedFeaturePhone");
            for (RuggedFeaturePhone displayRuggedFeaturePhone : ruggedFeaturePhoneList) {
                System.out.println(displayRuggedFeaturePhone);
            }
        }
    }

    public static boolean checkId(Integer idToCheck) {
        for (RuggedFeaturePhone ruggedFeaturePhone : ruggedFeaturePhoneList) {
            if (ruggedFeaturePhone.getId().equals(idToCheck)) {
                return true;
            }
        }
        return false;
    }

    public static void editMenu() {
        System.out.println("""
                1. IP Rating
                2. Drop Test Height
                3. Battery Standby Days
                4. Exit
                """);
    }
}