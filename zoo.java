public class Zoo {
    Animal[] animals; // Tableau d'animaux [cite: 18]
    String name;
    String city;
    int nbrCages;

    // Constructeur paramétré
    public Zoo(String name, String city, int nbrCages) {
        this.animals = new Animal[25]; // Maximum 25 animaux [cite: 18]
        this.name = name;
        this.city = city;
        this.nbrCages = nbrCages;
    }

    // (Instruction 8)
    public void displayZoo() {
        System.out.println("Zoo: " + name + ", Ville: " + city + ", Cages: " + nbrCages);
    }

    // (Instruction 9)
    @Override
    public String toString() {
        return "Zoo [Nom: " + name + ", Ville: " + city + ", Cages: " + nbrCages + "]";
    }
}



//(Instruction 8) Avant de redéfinir toString(), Java affiche l'adresse mémoire de l'objet (ex: Zoo@15db9742). Après avoir redéfini toString(), il affiche les informations textuelles que nous avons choisies.
