package EI_Assignment_DesignPatterns.behavioura;

public class LightOffCommand implements Command {
    @Override
    public void execute() {
        System.out.println("The light has been turned OFF.");
    }
}

