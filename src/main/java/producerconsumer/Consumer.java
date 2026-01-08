package producerconsumer;

public class Consumer{

    private final int numberOfSentences;
    private final String nounQueue;
    private final String verbQueue;

    public Consumer(int numberOfSentences, String nounQueue, String verbQueue) {
        this.numberOfSentences = numberOfSentences;
        this.nounQueue = nounQueue;
        this.verbQueue = verbQueue;
    }

    public void outputSentences() {
    }
}
