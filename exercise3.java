class ActionRobot {
    public void executer() {
        System.out.println("Action générique");
    }
}

class Avancer extends ActionRobot {
    @Override
    public void ________() {
        System.out.println("Le robot avance !");
    }
}

class Tourner extends ActionRobot {
    @Override
    public void ________() {
        System.out.println("Le robot tourne !");
    }
}

public class exercise3 {
    public static void main(String[] args) {
        ActionRobot[] actions = new ActionRobot[2];
        actions[0] = new ________();
        actions[1] = new ________();

        for (int i = 0; i < actions.length; i++) {
            actions[i].________();
        }
    }
}
