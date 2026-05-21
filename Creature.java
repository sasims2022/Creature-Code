import java.util.Scanner;
import java.io.*;

public class Creature {
    private String name;
    private String description;
    private int endurance;
    private String filename;
    private String[] phrases;
    private int lastPhraseIndex;

    public Creature() {
        Scanner input = new Scanner(System.in);

        System.out.println("Enter creature name:");
        this.name = input.nextLine();

        System.out.println("Enter creature description:");
        this.description = input.nextLine();

        System.out.println("Enter creature endurance:");
        this.endurance = input.nextInt();
        this.lastPhraseIndex = 0;

        this.filename = "creature_data.txt";

        this.phrases = new String[3];
        for (int i = 0; i < 3; i++) {
            System.out.println("Enter phrase " + (i + 1) + ":");
            this.phrases[i] = scanner.next();
        }
    }

    public Creature(String filename) {
        this.filename = filename;
        loadDataFromFile();
    }

    public void saveCreatureToFile() {
        try (PrintWriter writer = new PrintWriter(new FileWriter(filename))) {
            writer.println(name);
            writer.println(description);
            writer.println(endurance);
            writer.println(lastPhraseIndex);

            for (String phrase : phrases) {
                writer.println(phrase);
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public void saveCreatureToFile(String newFilename) {
        this.filename = newFilename;
        saveCreatureToFile();
    }

    private void loadDataFromFile() {
        try (Scanner fileScanner = new Scanner(new File(filename))) {
            this.name = fileScanner.nextLine();
            this.description = fileScanner.nextLine();
            this.endurance = Integer.parseInt(fileScanner.nextLine());
            this.lastPhraseIndex = Integer.parseInt(fileScanner.nextLine());

            this.phrases = new String[3];
            for (int i = 0; i < 3; i++) {
                this.phrases[i] = fileScanner.nextLine();
            }
        } catch (FileNotFoundException e) {
            e.printStackTrace();
        }
    }

    public String getName() {
        return name;
    }

    public String getDescription() {
        return description;
    }

    public int getEndurance() {
        return endurance;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public void setEndurance(int newEndurance) {
        if (newEndurance < 0) {
            this.endurance = 0;
            if (this.endurance > 0) {
                System.out.println(name + " is tired.");
            }
        } else {
            this.endurance = newEndurance;
        }
    }

    public boolean isTired() {
        return endurance <= 0;
    }

    public String getRandomPhrase() {
        int newIndex;
        do {
            newIndex = (int) (Math.random() * phrases.length);
        } while (newIndex == lastPhraseIndex);

        lastPhraseIndex = newIndex;
        return phrases[newIndex];
    }

    public void updatePhrase(int index, String newPhrase) {
        phrases[index] = newPhrase;
        lastPhraseIndex = index;
    }

    public String reactToBehavior(String behavior) {
        // Add your custom reaction logic here
        return name + " reacts to " + behavior;
    }

    @Override
    public String toString() {
        return "Creature{" +
                "name='" + name + '\'' +
                ", description='" + description + '\'' +
                ", endurance=" + endurance +
                ", filename='" + filename + '\'' +
                ", phrases=" + Arrays.toString(phrases) +
                ", lastPhraseIndex=" + lastPhraseIndex +
                '}';
    }
}

// Client Code
public class CreatureClient {
    public static void main(String[] args) {
        Creature creature1 = new Creature();
        System.out.println("Creature 1:");
        System.out.println("Name: " + creature1.getName());
        System.out.println("Description: " + creature1.getDescription());
        System.out.println("Endurance: " + creature1.getEndurance());

        for (int i = 0; i < 3; i++) {
            System.out.println("Phrase " + (i + 1) + ": " + creature1.getRandomPhrase());
        }

        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter three new phrases for the creature:");
        for (int i = 0; i < 3; i++) {
            System.out.println("Enter new phrase " + (i + 1) + ":");
            String newPhrase = scanner.nextLine();
            creature1.updatePhrase(i, newPhrase);
        }

        for (int i = 0; i < 4; i++) {
            System.out.println("Phrase " + (i + 1) + ": " + creature1.getRandomPhrase());
        }

        while (!creature1.isTired()) {
            creature1.setEndurance(creature1.getEndurance() - 1);
            System.out.println("Endurance: " + creature1.getEndurance());
        }

        creature1.setEndurance(20);

        System.out.println(creature1.reactToBehavior("some behavior"));

        creature1.setName("New Name");
        creature1.saveCreatureToFile("creature.dat");

        Creature creature2 = new Creature("creature.dat");
        System.out.println("Creature 2:");
        System.out.println(creature2.toString());
    }
}

