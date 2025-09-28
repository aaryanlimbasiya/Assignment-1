package EI_Assignment_DesignPatterns.behavioura;

import java.util.logging.Logger;

public class RemoteControl {
    private static final Logger LOGGER = Logger.getLogger(RemoteControl.class.getName());
    private Command command;

    public void setCommand(Command command) {
        LOGGER.info("Command set.");
        this.command = command;
    }

    public void pressButton() {
        if (command != null) {
            LOGGER.info("Executing command.");
            command.execute();
        } else {
            System.out.println("No command set.");
        }
    }
}

