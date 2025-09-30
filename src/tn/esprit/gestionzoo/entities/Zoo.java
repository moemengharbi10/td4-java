package entities;

public class Zoo {
    public static final int NBR_CAGES = 25;
    private Animal[] animals;
    private String name;
    private String city;
    private int animalCount;

    public Zoo(String name, String city) {
        animals = new Animal[NBR_CAGES];
        setName(name);
        this.city = city;
        this.animalCount = 0;
    }

    public void displayZoo() {
        System.out.println("entities.Zoo name: " + name);
        System.out.println("entities.Zoo city: " + city);
        System.out.println("Maximum cages: " + NBR_CAGES);
    }

    @Override
    public String toString() {
        return name + " " + city + " (max " + NBR_CAGES + " animaux)";
    }

    public boolean addAnimal(Animal animal) {
        if (isZooFull()) {
            System.out.println("Impossible d'ajouter : zoo plein");
            return false;
        }
        for (int i = 0; i < animalCount; i++) {
            if (animals[i].equals(animal)) {
                System.out.println("Impossible d'ajouter : animal existe déjà");
                return false;
            }
        }
        animals[animalCount] = animal;
        animalCount++;
        System.out.println("entities.Animal ajouté avec succès");
        return true;
    }

    public int getAnimalCount() {
        return animalCount;
    }

    public void displayAnimals() {
        System.out.println("\nAnimaux dans le zoo " + name + ":");
        if (animalCount == 0) {
            System.out.println("Aucun animal");
            return;
        }
        for (int i = 0; i < animalCount; i++) {
            System.out.println(animals[i]);
        }
    }

    public int searchAnimal(Animal animal) {
        for (int i = 0; i < animalCount; i++) {
            if (animals[i].equals(animal)) {
                return i;
            }
        }
        return -1;
    }

    public boolean removeAnimal(Animal animal) {
        int index = searchAnimal(animal);
        if (index == -1) {
            System.out.println("entities.Animal introuvable");
            return false;
        }
        for (int i = index; i < animalCount - 1; i++) {
            animals[i] = animals[i + 1];
        }
        animals[animalCount - 1] = null;
        animalCount--;
        System.out.println("entities.Animal supprimé");
        return true;
    }

    public boolean isZooFull() {
        return animalCount >= NBR_CAGES;
    }

    public static Zoo comparerZoo(Zoo z1, Zoo z2) {
        if (z1.animalCount > z2.animalCount) {
            return z1;
        } else if (z2.animalCount > z1.animalCount) {
            return z2;
        } else {
            System.out.println("Les deux zoos ont le même nombre d'animaux");
            return null;
        }
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        if (name == null || name.trim().isEmpty()) {
            System.out.println("Nom invalide, défini à 'Inconnu'");
            this.name = "Inconnu";
        } else {
            this.name = name;
        }
    }

    public String getCity() {
        return city;
    }

    public void setCity(String city) {
        this.city = city;
    }
}
