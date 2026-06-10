package pl.ldz.concur.workload;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class IoBoundServiceTest {
  @Test
  void testSubmitAndShutdown() throws InterruptedException {
    IoBoundService service = new IoBoundService();
    service.submitTasks(5, () -> {
      try { Thread.sleep(10); }
      catch (InterruptedException ignored) {
        // Interrupt flag is now FALSE, even though the thread was interrupted
        // Any code above this won't know the thread was interrupted

        Thread.currentThread().interrupt();  // Sets the Interrupt flag back to TRUE
        throw new RuntimeException("Thread was interrupted");
      }
    });
    service.shutdown();
    assertTrue(true, "Shutdown completed without deadlock");
  }
}
