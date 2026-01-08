package producerconsumer;

import java.util.Random;

public class VerbProducer {

    private final String[] verbs = {"sees", "follows", "likes", "ignores"};
    private final int numberOfElements;
    private final String queueName;

    public VerbProducer(int numberOfElements, String queueName) {
        this.numberOfElements = numberOfElements;
        this.queueName = queueName;
    }

    public void send() {
        Random random = new Random();
    }
}
