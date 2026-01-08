package producerconsumer;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import queue.Consumer;
import queue.Producer;

public class ProducerConsumerTest {
    
    public ProducerConsumerTest() {
    }
    
    @BeforeAll
    public static void setUpClass() {
    }
    
    @AfterAll
    public static void tearDownClass() {
    }
    
    @BeforeEach
    public void setUp() {
    }
    
    @AfterEach
    public void tearDown() {
    }

    @Test
    public void testProducerConsumer(){
        String queueName = "TestQueue";
        String message = "testMessage";
        Producer.sendMessage(queueName, message);
        assertEquals(message, Consumer.receiveMessage(queueName));
    }

        @Test
    public void testProducerConsumer2(){
        String queueName = "TestQueue2";
        String message1 = "testMessage1";
        String message2 = "testMessage2";
        Producer.sendMessage(queueName, message1);
        Producer.sendMessage(queueName, message2);
        assertEquals(message1, Consumer.receiveMessage(queueName));
        assertEquals(message2, Consumer.receiveMessage(queueName));
    }

}
