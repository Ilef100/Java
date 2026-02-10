import java.util.Scanner;

public class ZooManagement {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Veuillez saisir le nom du zoo :");
        String zooName = sc.nextLine();


        Zoo myZoo = new Zoo(zooName, "Tunis");

        Animal lion = new Animal("Felidae", "Simba", 5, true);
        Animal dog = new Animal("Canidés", "Rex", 3, true);


        myZoo.addAnimal(lion);
        myZoo.addAnimal(dog);


        System.out.println("Indice de Simba : " + myZoo.searchAnimal(lion));
        myZoo.displayAnimals();


        myZoo.removeAnimal(dog);
        System.out.println("Après suppression de Rex :");
        myZoo.displayAnimals();


        Zoo secondZoo = new Zoo("Safari Park", "Hammamet");
        secondZoo.addAnimal(new Animal("Oiseaux", "Zazu", 2, false));

        Zoo plusGrand = Zoo.comparerZoo(myZoo, secondZoo);
        System.out.println("Le zoo le plus peuplé est : " + plusGrand.name);
    }
}