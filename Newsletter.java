package EI_Assignment_DesignPatterns.behavioura;

import java.util.ArrayList;
import java.util.List;
import java.util.logging.Logger;

public class Newsletter {
    private static final Logger LOGGER = Logger.getLogger(Newsletter.class.getName());
    private final List<Subscriber> subscribers = new ArrayList<>();

    public void subscribe(Subscriber subscriber) {
        LOGGER.info("New subscriber added.");
        subscribers.add(subscriber);
    }

    public void publish(String news) {
        LOGGER.info("Publishing news to all subscribers.");
        for (Subscriber sub : subscribers) {
            sub.update(news);
        }
    }
}

