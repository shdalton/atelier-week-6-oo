class ComposantRobot {
    String ________;

    public ComposantRobot(String n) {
        ________ = n;
    }
}

class Capteur extends ________ {
    double valeur;

    public Capteur(String n, double v) {
        super(________);
        valeur = v;
    }
}

public class exercise2 {
    public static void main(String[] args) {
        Capteur c = new Capteur("Gyro", 3.14);
        System.out.println("Nom : " + c.nom);
        System.out.println("Valeur : " + c.________);
    }
}
