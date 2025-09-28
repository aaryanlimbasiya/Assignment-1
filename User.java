package EI_Assignment_DesignPatterns.behavioura;

import java.util.logging.Logger;

public class User implements Subscriber {
    private static final Logger LOGGER = Logger.getLogger(User.class.getName());
    private final String userName;

    public User(String name) {
        this.userName = name;
    }

    @Override
    public void update(String news) {
        LOGGER.info(userName + " received an update.");
        System.out.println(userName + ": " + news);
    }
}

