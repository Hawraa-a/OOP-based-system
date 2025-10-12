import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Scanner;

public class BaseEntityService {
    public static Scanner scanner = new Scanner(System.in);
    public static List<BaseEntity> baseEntityList = new ArrayList<>();

    public static void addPhone() {
        System.out.println("Adding New Phone");
        BaseEntity baseEntity = new BaseEntity();

        System.out.println("Enter the phone id");
        Integer id = scanner.nextInt();
        while (id < 0 || checkId(id)) {
            System.out.println("ID id already exists, please enter another ID");
            id = scanner.nextInt();
        }
        baseEntity.setId(id);
        scanner.nextLine();
        baseEntity.setCreatedDate(new Date().toString());
        baseEntityList.add(baseEntity);
        System.out.println("Entity added successfully");
    }

    public static void editExistingPhone() {
        System.out.println("Enter ID of Phone to edit: ");
        BaseEntity base = null;
        Integer idPhone = scanner.nextInt();
        while (!checkId(idPhone)) {
            System.out.println("Please Enter Valid id");
            idPhone = scanner.nextInt();
        }
        String updated = String.valueOf(LocalDate.now());
        base.setUpdatedDate(updated);
    }

    public static void removePhone() {
        System.out.println("Choose an ID of to Remove: ");
        Integer id = scanner.nextInt();
        for (BaseEntity remove : baseEntityList) {
            if (remove.getId().equals(id)) {
                baseEntityList.remove(remove);
                System.out.println("Success");
                break;
            }
        }
        System.out.println("There is no ID");
    }

    public static void displayAllPhone() {
        if (baseEntityList.isEmpty()) {
            System.out.println("No phones in the list");
        } else {
            System.out.println("Display All Phons");
            for (BaseEntity displayBaseEntity : baseEntityList) {
                System.out.println(displayBaseEntity);
            }
        }
    }

    public static boolean checkId(Integer idToCheck) {
        for (BaseEntity baseEntity : baseEntityList) {
            if (baseEntity.getId().equals(idToCheck)) {
                return true;
            }
        }
        return false;
    }
}