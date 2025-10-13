import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class CameraPhoneService {
    public static Scanner scanner = new Scanner(System.in);
    public static List<CameraPhone> cameraPhoneList = new ArrayList<>();

    public static void addPhone() {
        System.out.println("Adding New CameraPhone");
        boolean flag = true;
        while (flag) {
            CameraPhone cameraPhone = new CameraPhone();
            System.out.println("Enter the phone id");
            Integer id = scanner.nextInt();
            while (id < 0 || checkId(id)) {
                System.out.println("Input is not accepted, please enter another Id");
                id = scanner.nextInt();
            }
            cameraPhone.setId(id);
            scanner.nextLine();
            System.out.println("Enter Main Sensor Megapixels:");
            Integer mainSensorMegapixels = scanner.nextInt();
            cameraPhone.setMainSensorMegapixels(mainSensorMegapixels);
            System.out.println("Enter Optical Zoom Level:");
            Integer opticalZoomLevel = scanner.nextInt();
            cameraPhone.setOpticalZoomLevel(opticalZoomLevel);
            System.out.println("Enter Pro Mode Features(true/false):");
            Boolean proModeFeatures = scanner.nextBoolean();
            cameraPhone.setProModeFeatures(proModeFeatures);
            cameraPhoneList.add(cameraPhone);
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
        CameraPhone phoneToEdit = null;
        for (CameraPhone cameraPhone : cameraPhoneList) {
            if (cameraPhone.getId().equals(idPhone)) {
                phoneToEdit = cameraPhone;
                boolean editing = true;
                while (editing) {
                    editMenu();
                    System.out.println("Enter Your Choice:");
                    Integer choice = scanner.nextInt();
                    scanner.nextLine();
                    if (choice == 1) {
                        System.out.println("Enter New Main Sensor Megapixels:");
                        Integer newMainSensorMegapixels = scanner.nextInt();
                        phoneToEdit.setMainSensorMegapixels(newMainSensorMegapixels);
                        System.out.println("Main Sensor Megapixels Updated Successfully");
                    } else if (choice == 2) {
                        System.out.println("Enter New Optical Zoom Level:");
                        Integer newOpticalZoomLevel = scanner.nextInt();
                        phoneToEdit.setOpticalZoomLevel(newOpticalZoomLevel);
                        System.out.println("Optical Zoom Level Updated Successfully");
                    } else if (choice == 3) {
                        System.out.println("Enter New Pro Mode Features(true/false):");
                        Boolean newProModeFeatures = scanner.nextBoolean();
                        phoneToEdit.setProModeFeatures(newProModeFeatures);
                        System.out.println("Pro Mode Features Updated Successfully");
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
        boolean removed = cameraPhoneList.removeIf(cameraPhone -> cameraPhone.getId().equals(finalId));

        if (removed) {
            System.out.println("CameraPhone Removed");
        } else {
            System.out.println("There is no phone with this ID");
        }
    }

    public static void displayAllPhone() {
        if (cameraPhoneList.isEmpty()) {
            System.out.println("No phones in the list");
        } else {
            System.out.println("Display All CameraPhone");
            for (CameraPhone displayCameraPhone : cameraPhoneList) {
                System.out.println(displayCameraPhone);
            }
        }
    }

    public static boolean checkId(Integer idToCheck) {
        for (CameraPhone cameraPhone : cameraPhoneList) {
            if (cameraPhone.getId().equals(idToCheck)) {
                return true;
            }
        }
        return false;
    }

    public static void editMenu() {
        System.out.println("""
                1. Main Sensor Megapixels
                2. Optical Zoom Level
                3. Pro Mode Features
                4. Exit
                """);
    }
}