package EI_Assignment_DesignPatterns.behavioura;

public class CommandDemo {
    public static void main(String[] args) {
        RemoteControl remote = new RemoteControl();

        Command switchOn = new LightOnCommand();
        Command switchOff = new LightOffCommand();

        remote.setCommand(switchOn);
        remote.pressButton();

        remote.setCommand(switchOff);
        remote.pressButton();
    }
}

