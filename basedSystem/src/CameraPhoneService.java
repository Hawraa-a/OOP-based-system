import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class CameraPhoneService {
    public static Scanner scanner = new Scanner(System.in);
    public static List<CameraPhone> cameraPhoneList = new ArrayList<>();

    public static CameraPhone addPhoneInput() {
        System.out.println("Adding New CameraPhone");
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
        scanner.nextLine();
        cameraPhone.setMainSensorMegapixels(mainSensorMegapixels);
        System.out.println("Enter Optical Zoom Level:");
        Integer opticalZoomLevel = scanner.nextInt();
        scanner.nextLine();
        cameraPhone.setOpticalZoomLevel(opticalZoomLevel);
        System.out.println("Enter Pro Mode Features(true/false):");
        String proModeFeatures = scanner.nextLine();
        while (!proModeFeatures.equalsIgnoreCase("true") && !proModeFeatures.equalsIgnoreCase("false")) {
            proModeFeatures = scanner.nextLine();
        }
        Boolean hasProModeFeatures = Boolean.parseBoolean(proModeFeatures);
        cameraPhone.setProModeFeatures(hasProModeFeatures);

        return cameraPhone;
    }

    public static void save(CameraPhone cameraPhone) {
        cameraPhoneList.add(cameraPhone);
        System.out.println("The phone successfully added");
    }

    public static CameraPhone editPhoneInput() {
        if (cameraPhoneList.isEmpty()) {
            System.out.println("No phones to edit");
            return null;
        }
        System.out.println("Enter ID of Phone to edit: ");
        Integer idPhone = scanner.nextInt();
        while (!checkId(idPhone)) {
            System.out.println("Please Enter Valid id");
            idPhone = scanner.nextInt();
        }
        CameraPhone selectedPhone = null;
        for (CameraPhone phone : cameraPhoneList) {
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
                1. Main Sensor Megapixels
                2. Optical Zoom Level
                3. Pro Mode Features
                4. Exit
                """);
        System.out.println("Enter Your Choice:");
        int choice = scanner.nextInt();
        scanner.nextLine();
        switch (choice) {
            case 1 -> {
                System.out.println("Edit Main Sensor Megapixels:");
                Integer newMainSensorMegapixels = scanner.nextInt();
                selectedPhone.setMainSensorMegapixels(newMainSensorMegapixels);
                System.out.println("Updated Successfully");
            }
            case 2 -> {
                System.out.println("Edit Optical Zoom Level:");
                Integer newOpticalZoomLevel = scanner.nextInt();
                selectedPhone.setOpticalZoomLevel(newOpticalZoomLevel);
                System.out.println("Updated Successfully");
            }
            case 3 -> {
                System.out.println("Edit Pro Mode Features(true/false):");
                String newProModeFeatures = scanner.nextLine();
                while (!newProModeFeatures.equalsIgnoreCase("true") && !newProModeFeatures.equalsIgnoreCase("false")) {
                    newProModeFeatures = scanner.nextLine();
                }
                Boolean proModeFeatures = Boolean.parseBoolean(newProModeFeatures);
                selectedPhone.setProModeFeatures(proModeFeatures);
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

    public static void update(CameraPhone updatedPhone) {
        if (updatedPhone == null) {
            System.out.println("No updates to save.");
            return;
        }
        for (int i = 0; i < cameraPhoneList.size(); i++) {
            if (cameraPhoneList.get(i).getId().equals(updatedPhone.getId())) {
                cameraPhoneList.set(i, updatedPhone);
                System.out.println("Phone updated successfully.");
                return;
            }
        }
        System.out.println("Updated Phone not found in list.");
    }

    public static Integer getPhoneToRemove() {
        if (cameraPhoneList.isEmpty()) {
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
            cameraPhoneList.removeIf(phone -> phone.getId().equals(removePhone));
            System.out.println("Phone removed successfully.");
        } else {
            System.out.println("Phone not found.");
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
}