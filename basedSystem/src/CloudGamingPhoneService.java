import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class CloudGamingPhoneService {
    public static Scanner scanner = new Scanner(System.in);
    public static List<CloudGamingPhone> cloudGamingPhoneList = new ArrayList<>();

    public static void addPhone() {
        System.out.println("Adding New CloudGamingPhone");
        boolean flag = true;
        while (flag) {
            CloudGamingPhone cloudGamingPhone = new CloudGamingPhone();
            System.out.println("Enter the phone id");
            Integer id = scanner.nextInt();
            while (id < 0 || checkId(id)) {
                System.out.println("Input is not accepted, please enter another Id");
                id = scanner.nextInt();
            }
            cloudGamingPhone.setId(id);
            scanner.nextLine();
            System.out.println("Enter Wifi Standard:");
            String wifiStandard = scanner.nextLine();
            cloudGamingPhone.setWifiStandard(wifiStandard);
            System.out.println("Enter 5G BandSupport:");
            String g5BandSupport = scanner.nextLine();
            cloudGamingPhone.setG5BandSupport(g5BandSupport);
            System.out.println("Enter Subscription Bundle:");
            String subscriptionBundle = scanner.nextLine();
            cloudGamingPhone.setSubscriptionBundle(subscriptionBundle);
            cloudGamingPhoneList.add(cloudGamingPhone);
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
        CloudGamingPhone phoneToEdit = null;
        for (CloudGamingPhone cloudGamingPhone : cloudGamingPhoneList) {
            if (cloudGamingPhone.getId().equals(idPhone)) {
                phoneToEdit = cloudGamingPhone;
                boolean editing = true;
                while (editing) {
                    editMenu();
                    System.out.println("Enter Your Choice:");
                    int choice = scanner.nextInt();
                    scanner.nextLine();
                    if (choice == 1) {
                        System.out.println("Enter New Wifi Standard:");
                        String newWifiStandard = scanner.nextLine();
                        phoneToEdit.setWifiStandard(newWifiStandard);
                        System.out.println("Wifi Standard Updated Successfully");
                    } else if (choice == 2) {
                        System.out.println("Enter New 5G Band Support:");
                        String new5GBandSupport = scanner.nextLine();
                        phoneToEdit.setG5BandSupport(new5GBandSupport);
                        System.out.println("5G Band Support Updated Successfully");
                    } else if (choice == 3) {
                        System.out.println("Enter New Subscription Bundle:");
                        String newSubscriptionBundle = scanner.nextLine();
                        phoneToEdit.setSubscriptionBundle(newSubscriptionBundle);
                        System.out.println("Subscription Bundle Updated Successfully");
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
        boolean removed = cloudGamingPhoneList.removeIf(cloudGamingPhone -> cloudGamingPhone.getId().equals(finalId));

        if (removed) {
            System.out.println("CloudGamingPhone Removed");
        } else {
            System.out.println("There is no phone with this ID");
        }
    }

    public static void displayAllPhone() {
        if (cloudGamingPhoneList.isEmpty()) {
            System.out.println("No phones in the list");
        } else {
            System.out.println("Display All CloudGamingPhone");
            for (CloudGamingPhone displayCloudGamingPhone : cloudGamingPhoneList) {
                System.out.println(displayCloudGamingPhone);
            }
        }
    }

    public static boolean checkId(Integer idToCheck) {
        for (CloudGamingPhone cloudGamingPhone : cloudGamingPhoneList) {
            if (cloudGamingPhone.getId().equals(idToCheck)) {
                return true;
            }
        }
        return false;
    }

    public static void editMenu() {
        System.out.println("""
                1. Wifi Standard
                2. 5G BandSupport
                3. Subscription Bundle
                4. Exit
                """);
    }
}
