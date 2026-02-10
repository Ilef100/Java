public class Animal {
    String family;
    String name;
    int age;
    boolean isMammal;

    public Animal(String family, String name, int age, boolean isMammal) {
        this.family = family;
        this.name = name;
        this.age = age;
        this.isMammal = isMammal;
    }


    public String getName() {
        return name;
    }

    @Override
    public String toString() {
        return "Animal [Famille: " + family + ", Nom: " + name + ", Age: " + age + ", Mammifère: " + isMammal + "]";
    }
}
}

//(Instruction 6) Le code dans le main est beaucoup plus court et lisible. Au lieu d'affecter chaque attribut ligne par ligne (lion.name = "Simba"; etc.), on initialise tout en une seule ligne lors de la création de l'objet.