import java.io.*;

public class PetManager {
    private Pet[] pets;
    private int count;

    public PetManager(int size) {
        pets = new Pet[size];
        count = 0;
        loadFromFile(); // Load pets when program starts
    }

    public boolean addPet(Pet pet) {
        if (count < pets.length) {
            pets[count] = pet;
            count++;
            saveToFile(); // Save after adding
            return true;
        }
        return false;
    }

    public boolean deletePet(String name) {
        for (int i = 0; i < count; i++) {
            if (pets[i] != null && pets[i].getName().equalsIgnoreCase(name)) {
                for (int j = i; j < count - 1; j++) {
                    pets[j] = pets[j + 1];
                }
                pets[count - 1] = null;
                count--;
                saveToFile(); // Save after deletion
                return true;
            }
        }
        return false;
    }

    public Pet[] getPets() {
        return pets;
    }

    private void saveToFile() {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter("pets.txt"))) {
            for (int i = 0; i < count; i++) {
                if (pets[i] != null) {
                    writer.write(pets[i].getType() + "," + pets[i].getName() + "," + pets[i].getAge() + "," + pets[i].getExtraInfo());
                    writer.newLine();
                }
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    private void loadFromFile() {
        try (BufferedReader reader = new BufferedReader(new FileReader("pets.txt"))) {
            String line;
            while ((line = reader.readLine()) != null && count < pets.length) {
                String[] parts = line.split(",");
                if (parts.length == 4) {
                    String type = parts[0];
                    String name = parts[1];
                    int age = Integer.parseInt(parts[2]);
                    String extra = parts[3];
                    if ("Dog".equals(type)) {
                        pets[count++] = new Dog(name, age, extra);
                    } else if ("Cat".equals(type)) {
                        pets[count++] = new Cat(name, age, extra);
                    }
                }
            }
        } catch (IOException e) {
            // Ignore if file not found
        }
    }
}
