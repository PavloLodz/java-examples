package pl.ldz.concur.lifecycle;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import java.util.concurrent.*;

class CancellableTaskTest {
  @Test
  void testCancellation() throws InterruptedException, ExecutionException {
    CancellableTask task = new CancellableTask();
    Future<?> future = task.startLongRunningTask();
    Thread.sleep(100);
    future.cancel(true);
    assertTrue(future.isCancelled());
    task.shutdown();
  }
}
