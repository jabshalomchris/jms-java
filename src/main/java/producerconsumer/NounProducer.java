package producerconsumer;

import java.util.Random;

public class NounProducer{

    private final String[] nouns = {"dog", "cat", "mouse", "elephant", "tiger"};
    private final int numberOfElements;
    private final String queueName;

    public NounProducer(int numberOfElements, String queueName) {
        this.numberOfElements = numberOfElements;
        this.queueName = queueName;
    }

    public void send() {
        Random random = new Random();
    }
}
