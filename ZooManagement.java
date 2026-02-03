import java.util.Scanner;

public class ZooManagement {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String zooName = "";
        while (zooName.isEmpty()) {
            System.out.println("Veuillez saisir le nom du zoo :");
            zooName = sc.nextLine();
        }

        int nbrCages = -1;
        while (nbrCages <= 0) {
            System.out.println("Veuillez saisir le nombre de cages :");
            if (sc.hasNextInt()) {
                nbrCages = sc.nextInt();
                if (nbrCages <= 0) {
                    System.out.println("Veuillez entrer un nombre positif.");
                }
            } else {
                System.out.println("Erreur : Veuillez entrer un nombre entier.");
                sc.next();
            }
        }

        System.out.println(zooName + " comporte " + nbrCages + " cages");



        // Création d'un animal [cite: 23, 33]
        Animal lion = new Animal("Felidae", "Simba", 5, true);

        // Création du zoo [cite: 24]
        Zoo myZoo = new Zoo("Belvédère", "Tunis", 30);

        // Affichage via la méthode personnalisée [cite: 39]
        myZoo.displayZoo();

        // Affichage via toString() (Instruction 9) [cite: 40, 44]
        System.out.println(myZoo);
        System.out.println(lion);
    }
}
