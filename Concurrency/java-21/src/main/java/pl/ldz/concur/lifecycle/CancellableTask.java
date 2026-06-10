package pl.ldz.concur.lifecycle;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;

public class CancellableTask {
  private final ExecutorService executor = Executors.newSingleThreadExecutor();

  public Future<?> startLongRunningTask() {
    return executor.submit(() -> {

      try {
        while (!Thread.currentThread().isInterrupted()) {
          Thread.sleep(100);
        }
      } catch (InterruptedException e) {
        // Interrupt flag is now FALSE, even though the thread was interrupted
        // Any code above this won't know the thread was interrupted

        Thread.currentThread().interrupt();  // Sets the Interrupt flag back to TRUE
      }
    });
  }

  public void shutdown() {
    executor.shutdownNow();
  }
}
