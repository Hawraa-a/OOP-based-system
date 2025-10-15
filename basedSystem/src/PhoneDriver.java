import java.util.Scanner;

public class PhoneDriver {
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
                        PhoneService.save(PhoneService.addPhoneInput());
                    } else if (phoneOption == 2) {
                        PhoneService.editPhoneInput();
                    } else if (phoneOption == 3) {
                        PhoneService.remove(PhoneService.getPhoneToRemove());
                    } else if (phoneOption == 4) {
                        PhoneService.displayAllPhone();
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
}