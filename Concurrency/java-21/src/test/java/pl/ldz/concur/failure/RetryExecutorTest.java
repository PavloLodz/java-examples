package pl.ldz.concur.failure;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

import java.util.concurrent.Callable;
import java.util.concurrent.atomic.AtomicInteger;

class RetryExecutorTest {
  @Test
  void testRetryOnFailure() throws Exception {
    AtomicInteger attempts = new AtomicInteger(0);
    Callable<String> flakyTask = () -> {
      if (attempts.incrementAndGet() < 3) throw new RuntimeException("fail");
      return "success";
    };
    String result = RetryExecutor.executeWithRetry(flakyTask, 3);
    assertEquals("success", result);
    assertEquals(3, attempts.get());
  }
}
