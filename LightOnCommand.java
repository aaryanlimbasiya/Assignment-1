package EI_Assignment_DesignPatterns.behavioura;

public class LightOnCommand implements Command {
    @Override
    public void execute() {
        System.out.println("The light has been turned ON.");
    }
}

