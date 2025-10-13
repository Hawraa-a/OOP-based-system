import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class BasicFeaturePhoneService {
    public static Scanner scanner = new Scanner(System.in);
    public static List<BasicFeaturePhone> basicFeaturePhoneList = new ArrayList<>();

    public static void addPhone() {
        System.out.println("Adding New BasicFeaturePhone");
        boolean flag = true;
        while (flag) {
            BasicFeaturePhone basicFeaturePhone = new BasicFeaturePhone();
            System.out.println("Enter the phone id");
            Integer id = scanner.nextInt();
            while (id < 0 || checkId(id)) {
                System.out.println("Input is not accepted, please enter another Id");
                id = scanner.nextInt();
            }
            basicFeaturePhone.setId(id);
            scanner.nextLine();
            System.out.println("Enter Primary Function:");
            String primaryFunction = scanner.nextLine();
            basicFeaturePhone.setPrimaryFunction(primaryFunction);
            System.out.println("Enter color Screen(true/false):");
            Boolean colorScreen = scanner.nextBoolean();
            basicFeaturePhone.setColorScreen(colorScreen);
            System.out.println("Has FM Radio (true/false):");
            Boolean fmRadio = scanner.nextBoolean();
            basicFeaturePhone.setFmRadio(fmRadio);
            basicFeaturePhoneList.add(basicFeaturePhone);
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
        BasicFeaturePhone phoneToEdit = null;
        for (BasicFeaturePhone basicFeaturePhone : basicFeaturePhoneList) {
            if (basicFeaturePhone.getId().equals(idPhone)) {
                phoneToEdit = basicFeaturePhone;
                boolean editing = true;
                while (editing) {
                    editMenu();
                    System.out.println("Enter Your Choice:");
                    int choice = scanner.nextInt();
                    scanner.nextLine();
                    if (choice == 1) {
                        System.out.println("Enter New Primary Function:");
                        String newPrimaryFunction = scanner.nextLine();
                        phoneToEdit.setPrimaryFunction(newPrimaryFunction);
                        System.out.println("Primary Function Updated Successfully");
                    } else if (choice == 2) {
                        System.out.println("Enter New Color Screen(true/false):");
                        Boolean newColorScreen = scanner.nextBoolean();
                        phoneToEdit.setColorScreen(newColorScreen);
                        System.out.println("Color Screen Updated Successfully");
                    } else if (choice == 3) {
                        System.out.println("Enter New FM Radio(true/false):");
                        Boolean newFmRadio = scanner.nextBoolean();
                        phoneToEdit.setFmRadio(newFmRadio);
                        System.out.println("FM Radio Updated Successfully");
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
        boolean removed = basicFeaturePhoneList.removeIf(basicFeaturePhone -> basicFeaturePhone.getId().equals(finalId));

        if (removed) {
            System.out.println("BasicFeaturePhone Removed");
        } else {
            System.out.println("There is no phone with this ID");
        }
    }

    public static void displayAllPhone() {
        if (basicFeaturePhoneList.isEmpty()) {
            System.out.println("No phones in the list");
        } else {
            System.out.println("Display All FeaturePhone");
            for (BasicFeaturePhone displayBasicFeaturePhone : basicFeaturePhoneList) {
                System.out.println(displayBasicFeaturePhone);
            }
        }
    }

    public static boolean checkId(Integer idToCheck) {
        for (BasicFeaturePhone basicFeaturePhone : basicFeaturePhoneList) {
            if (basicFeaturePhone.getId().equals(idToCheck)) {
                return true;
            }
        }
        return false;
    }

    public static void editMenu() {
        System.out.println("""
                1. Primary Function
                2. Color Screen
                3. FM Radio
                4. Exit
                """);
    }
}