public class Zoo {
    Animal[] animals;
    String name;
    String city;

    final int nbrCages = 25;
    int nbrAnimaux = 0;

    public Zoo(String name, String city) {
        this.animals = new Animal[nbrCages];
        this.name = name;
        this.city = city;
    }


    public boolean addAnimal(Animal animal) {
        if (isZooFull()) return false; // [cite: 28]
        if (searchAnimal(animal) != -1) return false; //

        animals[nbrAnimaux] = animal; // [cite: 6]
        nbrAnimaux++; // [cite: 8]
        return true; // [cite: 7]
    }


    public int searchAnimal(Animal animal) {
        for (int i = 0; i < nbrAnimaux; i++) {
            if (animals[i].name.equals(animal.name)) {
                return i; // [cite: 21]
            }
        }
        return -1; // [cite: 21]
    }


    public void displayAnimals() {
        System.out.println("Animaux dans le zoo " + name + " :");
        for (int i = 0; i < nbrAnimaux; i++) {
            System.out.println(animals[i]);
        }
    }


    public boolean removeAnimal(Animal animal) {
        int index = searchAnimal(animal);
        if (index == -1) return false; // [cite: 34]

        for (int i = index; i < nbrAnimaux - 1; i++) {
            animals[i] = animals[i + 1]; //
        }
        animals[nbrAnimaux - 1] = null;
        nbrAnimaux--;
        return true; // [cite: 34]
    }


    public boolean isZooFull() {
        return nbrAnimaux >= nbrCages;
    }


    public static Zoo comparerZoo(Zoo z1, Zoo z2) {
        if (z1.nbrAnimaux >= z2.nbrAnimaux) {
            return z1;
        }
        return z2;
    }

    public void displayZoo() {
        System.out.println("Zoo: " + name + ", Ville: " + city + ", Cages: " + nbrCages);
    }

    @Override
    public String toString() {
        return "Zoo [Nom: " + name + ", Ville: " + city + ", Cages: " + nbrCages + ", Nb Animaux: " + nbrAnimaux + "]";
    }
}