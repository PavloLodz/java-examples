package pl.ldz.concur.runtime;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;

public class VirtualThreadDemo {
  public static int runParallelTasks(int taskCount) {
    try (ExecutorService executor = Executors.newVirtualThreadPerTaskExecutor()) {
      List<Callable<Integer>> tasks = new ArrayList<>();
      for (int i = 0; i < taskCount; i++) {
        final int idx = i;
        tasks.add(() -> idx);
      }
      try {
        List<Future<Integer>> futures = executor.invokeAll(tasks);
        return futures.stream().mapToInt(f -> {
          try {
            return f.get();
          } catch (Exception e) {
            return 0;
          }
        }).sum();
      } catch (InterruptedException e) {
        // Interrupt flag is now FALSE, even though the thread was interrupted
        // Any code above this won't know the thread was interrupted

        Thread.currentThread().interrupt();  // Sets the Interrupt flag back to TRUE

        return 0;
      } finally {
        executor.shutdown();
      }
    }
  }
}
