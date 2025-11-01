class RobotFRC {
    String nom;

    public RobotFRC(String n) {
        nom = n;
    }

    public void demarrer() {
        System.out.println(nom + " démarre en mode générique.");
    }
}

class RobotAutonome extends RobotFRC {
    public RobotAutonome(String n) {
        super(n);
    }

    @Override
    public void ________() {
        System.out.println(nom + " démarre en mode autonome.");
    }
}

class RobotTeleop extends RobotFRC {
    public RobotTeleop(String n) {
        super(n);
    }

    @Override
    public void ________() {
        System.out.println(nom + " démarre en mode téléopéré.");
    }
}

public class exercise4 {
    public static void main(String[] args) {
        RobotFRC[] robots = {
            new RobotAutonome("Alpha"),
            new RobotTeleop("Bravo")
        };

        for (RobotFRC r : robots) {
            r.________();
        }
    }
}
