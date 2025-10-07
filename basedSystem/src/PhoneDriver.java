import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class PhoneDriver {
    public static List<Phone> phoneList = new ArrayList<>();
    public static Scanner scanner = new Scanner(System.in);
    public static Integer mainMenuOption = 0;
    public static Integer phoneOption = 0;


    public static void main(String[] args) {
        while (mainMenuOption != 2) {
            showMainMenu();
            mainMenuOption = scanner.nextInt();
            if (mainMenuOption == 1) {
                phoneOption = 0;
                while (phoneOption != 5) {
                    showPhoneMenu();
                    phoneOption = scanner.nextInt();
                    if (phoneOption == 1) {
                        addPhone();
                    } else if (phoneOption == 2) {
                        editExistingPhone();
                    } else if (phoneOption == 3) {
                        removePhone();
                    } else if (phoneOption == 4) {
                        displayAllPhone();
                    } else {
                        System.out.println("Please enter a number from the menu");
                    }
                }
            }
        }
    }

    public static void showMainMenu() {
        System.out.println("Main Menu");
        System.out.println("""
                1- Phone Menu
                2- Exit
                """);
    }

    public static void showPhoneMenu() {
        System.out.println("Phone Management Menu");
        System.out.println("""
                1- Add a New Phone
                2- Edit an Existing Phone
                3- Remove an Phone
                4- Display All Phone
                5- Exit
                """);
    }

    public static void addPhone() {
        System.out.println("Adding New Phone");
        boolean flag = true;
        while (flag) {
            Phone phone = new Phone();
            boolean isUnique = true;
            if (isUnique) {
                System.out.println("Enter the phone id");
                Integer id = scanner.nextInt();
                while (id == null || id < 0 || checkId(id)) {
                    System.out.println("Input is not accepted, please enter another Name");
                    id = scanner.nextInt();
                }
                phone.setId(id);
            }
            scanner.nextLine();
            System.out.println("Enter the phone brand");
            String brand = scanner.nextLine();
            phone.setBrand(brand);
            System.out.println("Enter the phone model");
            String model = scanner.nextLine();
            phone.setModel(model);
            System.out.println("Enter the phone storage");
            Integer storage = scanner.nextInt();
            phone.setStorage(storage);
            scanner.nextLine();
            System.out.println("Enter the phone color");
            String color = scanner.nextLine();
            phone.setColor(color);
            System.out.println("Enter the price price");
            Double price = scanner.nextDouble();
            phone.setPrice(price);
            scanner.nextLine();
            phoneList.add(phone);
            System.out.println("The phone successfully added");
            System.out.println("Do you want to continue press (c) or press anything else to exit!");
            String userInput = scanner.nextLine();
            if (!userInput.equalsIgnoreCase("c")) {
                flag = false;
            }
        }
    }

    public static void editExistingPhone() {
        System.out.println("Enter ID of Phone to edit: ");
        Integer idPhone = scanner.nextInt();
        while (idPhone == null || !checkId(idPhone)) {
            System.out.println("Please Enter Valid id");
            idPhone = scanner.nextInt();
        }
        for (Phone phone : phoneList) {
            if (phone.getId().equals(idPhone)) {
                System.out.println(phone);
                scanner.nextLine();
                System.out.println("Edit the phone model");
                String newModel = scanner.nextLine();
                phone.setModel(newModel);
                System.out.println("Edit the phone color");
                String newColor = scanner.nextLine();
                phone.setColor(newColor);
                System.out.println("Edit the phone price");
                Double newPrice = scanner.nextDouble();
                phone.setPrice(newPrice);
            }
        }
    }

    public static void removePhone() {
        System.out.println("Choose an ID of a Phone to Remove: ");
        Integer id = scanner.nextInt();
        for (Phone remove : phoneList) {
            if (remove.getId().equals(id)) {
                phoneList.remove(remove);
                System.out.println("Success");
                break;
            }
            System.out.println("There is no phone with this ID");
        }
    }

    public static void displayAllPhone() {
        if (phoneList.isEmpty()) {
            System.out.println("No phones in the list");
        } else {
            System.out.println("Display All Phons");
            for (Phone displayPhone : phoneList) {
                System.out.println(displayPhone);
            }
        }
    }

    public static boolean checkId(int idToCheck) {
        for (Phone phone : phoneList) {
            if (phone.getId() == idToCheck) {
                return true;
            }
        }
        return false;
    }
}