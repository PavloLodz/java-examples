package pl.ldz.concur.state;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import java.util.concurrent.*;

class SharedCounterTest {
  @Test
  void testConcurrentIncrements() throws InterruptedException {
    SharedCounter counter = new SharedCounter();
    int threads = 100;
    int increments = 1000;
    try (ExecutorService pool = Executors.newFixedThreadPool(10)) {
      for (int i = 0; i < threads; i++) {
        pool.submit(() -> {
          for (int j = 0; j < increments; j++) {
            counter.increment();
          }
        });
      }
      pool.shutdown();
      pool.awaitTermination(5, TimeUnit.SECONDS);
    }
    assertEquals(threads * increments, counter.get());
  }
}
