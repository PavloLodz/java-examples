package pl.ldz.concur.coordination;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import java.util.concurrent.*;

class ProducerConsumerTest {
  @Test
  void testProduceAndConsume() throws InterruptedException, ExecutionException {
    ProducerConsumer pc = new ProducerConsumer();
    ExecutorService pool = Executors.newCachedThreadPool();
    pool.submit(() -> {
      try { pc.produce("item1"); pc.produce("item2"); }
      catch (InterruptedException ignored) {
        // Interrupt flag is now FALSE, even though the thread was interrupted
        // Any code above this won't know the thread was interrupted

        Thread.currentThread().interrupt();  // Sets the Interrupt flag back to TRUE

        throw new RuntimeException("Thread was interrupted");
      }
    });
    String item1 = pc.consume();
    String item2 = pc.consume();
    assertEquals("item1", item1);
    assertEquals("item2", item2);
    pc.clear();
    pool.shutdown();
  }
}
