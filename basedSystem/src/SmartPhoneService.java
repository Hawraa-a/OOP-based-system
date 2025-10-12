import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class SmartPhoneService {
    public static Scanner scanner = new Scanner(System.in);
    public static List<SmartPhone> smartPhoneList = new ArrayList<>();

    public static void addPhone() {
        System.out.println("Adding New SmartPhone");
        boolean flag = true;
        while (flag) {
            SmartPhone smartPhone = new SmartPhone();
            boolean isUnique = true;
            if (isUnique) {
                System.out.println("Enter The Phone Id");
                Integer id = scanner.nextInt();
                while (id == null || id < 0 || checkId(id)) {
                    System.out.println("Input is not accepted, please enter another Id");
                    id = scanner.nextInt();
                }
                smartPhone.setId(id);
            }
            scanner.nextLine();
            System.out.println("Enter The Operating System:");
            String operatingSystem = scanner.nextLine();
            smartPhone.setOperatingSystem(operatingSystem);
            System.out.println("Enter Camera Mp:");
            Integer cameraMp = scanner.nextInt();
            smartPhone.setCameraMp(cameraMp);
            System.out.println("Enter Battery Capacity:");
            Integer batteryCapacity = scanner.nextInt();
            smartPhone.setBatteryCapacity(batteryCapacity);
            scanner.nextLine();
            smartPhoneList.add(smartPhone);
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
        for (SmartPhone smartPhone : smartPhoneList) {
            if (smartPhone.getId().equals(idPhone)) {
                System.out.println(smartPhone);
                scanner.nextLine();
                System.out.println("Edit Operating System:");
                String newOperatingSystem = scanner.nextLine();
                smartPhone.setOperatingSystem(newOperatingSystem);
                System.out.println("Edit Camera Mp:");
                Integer newCameraMp = scanner.nextInt();
                smartPhone.setCameraMp(newCameraMp);
                System.out.println("Edit Battery Capacity:");
                Integer newBatteryCapacity = scanner.nextInt();
                smartPhone.setBatteryCapacity(newBatteryCapacity);
                scanner.nextLine();
                System.out.println("SmartPhone Updated");
            }
        }
    }

    public static void removePhone() {
        System.out.println("Choose an ID of a Phone to Remove: ");
        Integer id = scanner.nextInt();
        while (id < 0) {
            System.out.println("Invalid ID, Please Enter Another ID");

            id = scanner.nextInt();
        }
        final Integer finalId = id;
        boolean removed = smartPhoneList.removeIf(smartPhone -> smartPhone.getId().equals(finalId));
        if (removed) {
            System.out.println("SmartPhone Removed");
        } else {
            System.out.println("There is no phone with this ID");
        }
    }

    public static void displayAllPhone() {
        if (smartPhoneList.isEmpty()) {
            System.out.println("No phones in the list");
        } else {
            System.out.println("Display All SmartPhone");
            for (SmartPhone displaySmartPhone : smartPhoneList) {
                System.out.println(displaySmartPhone);
            }
        }
    }

    public static boolean checkId(Integer idToCheck) {
        for (SmartPhone smartPhone : smartPhoneList) {
            if (smartPhone.getId().equals(idToCheck)) {
                return true;
            }
        }
        return false;
    }
}