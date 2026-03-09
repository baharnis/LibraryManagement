import java.io.*;
import java.util.ArrayList;

public class Library {
    private ArrayList<Material> materials;
    private final String FILE_NAME = "library.txt";

    public Library() {
        materials = new ArrayList<>();
        loadMaterials();
    }

    public void addMaterial(Material m) {
        materials.add(m);
        System.out.println(m.getTitle() + " has been added.");
        saveToFile();
    }

    public void listAllMaterials() {
        if (materials.isEmpty()) {
            System.out.println("No materials in the library.");
        } else {
            for (Material m : materials) {
                System.out.println(m);
            }
        }
    }

    public void listByType(Class<?> type) {
        boolean found = false;
        for (Material m : materials) {
            if (type.isInstance(m)) {
                System.out.println(m);
                found = true;
            }
        }
        if (!found) System.out.println("No materials of type " + type.getSimpleName());
    }


    public Material findMaterial(String id) {
        for (Material m : materials) {
            if (m.getId().equals(id)) return m;
        }
        return null;
    }

    public void borrowMaterial(String id) {
        Material m = findMaterial(id);
        if (m == null) {
            System.out.println("Material not found.");
            return;
        }
        if (m instanceof Borrowable b) {
            if (b.isAvailableToBorrow()) b.borrow();
            else System.out.println(m.getTitle() + " is not available to borrow.");
        } else {
            System.out.println(m.getTitle() + " cannot be borrowed.");
        }
        saveToFile();
    }

    public void returnMaterial(String id) {
        Material m = findMaterial(id);
        if (m == null) {
            System.out.println("Material not found.");
            return;
        }
        if (m instanceof Borrowable b) {
            if (!b.isAvailableToBorrow()) b.returnItem();
            else System.out.println(m.getTitle() + " was not borrowed.");
        } else {
            System.out.println(m.getTitle() + " cannot be returned.");
        }
        saveToFile();
    }

    public void reserveMaterial(String id, String user) {
        Material m = findMaterial(id);
        if (m == null) {
            System.out.println("Material not found.");
            return;
        }
        if (m instanceof Reservable r) {
            if (!r.isReserved()) r.reserve(user);
            else System.out.println(m.getTitle() + " is already reserved by " + r.getReservationHolder());
        } else {
            System.out.println(m.getTitle() + " cannot be reserved.");
        }
        saveToFile();
    }

    private void saveToFile() {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(FILE_NAME))) {
            for (Material m : materials) {
                writer.write(m.toFileFormat());
                writer.newLine();
            }
        } catch (IOException e) {
            System.out.println("Error saving file: " + e.getMessage());
        }
    }

    private void loadMaterials() {
        File file = new File(FILE_NAME);
        if (!file.exists()) return;
        try (BufferedReader reader = new BufferedReader(new FileReader(FILE_NAME))) {
            String line;
            while ((line = reader.readLine()) != null) {
                Material m = fromFileFormat(line);
                if (m != null) materials.add(m);
            }
        } catch (IOException e) {
            System.out.println("Error loading file: " + e.getMessage());
        }
    }

    public static Material fromFileFormat(String line) {
        String[] arr = line.split(",");
        String type = arr[0];

        switch (type) {
            case "BOOK" -> {
                Book b = new Book(arr[1], arr[2], arr[3], Integer.parseInt(arr[4]));
                if (arr.length >= 9) {
                    boolean borrowed = Boolean.parseBoolean(arr[5]);
                    boolean reserved = Boolean.parseBoolean(arr[6]);
                    String holder = arr[7].isEmpty() ? null : arr[7];
                    int days = Integer.parseInt(arr[8]);
                    b.loadState(borrowed, reserved, holder, days);
                }
                return b;
            }
            case "MAGAZINE" -> {
                Magazine m = new Magazine(arr[1], arr[2], Integer.parseInt(arr[3]));
                if (arr.length >= 5) {
                    boolean borrowed = Boolean.parseBoolean(arr[4]);
                    if (borrowed) m.borrow();
                }
                return m;
            }
            case "DVD" -> {
                return new DVD(arr[1], arr[2], Integer.parseInt(arr[3]));
            }
            default -> {
                return null;
            }
        }
    }
}