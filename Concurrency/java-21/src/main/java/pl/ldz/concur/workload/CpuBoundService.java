package pl.ldz.concur.workload;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;

public class CpuBoundService {
  private final ExecutorService executor;

  public CpuBoundService() {
    this.executor = Executors.newWorkStealingPool();
  }

  public void submitTasks(int count, Runnable task) {
    for (int i = 0; i < count; i++) {
      executor.submit(task);
    }
  }

  public void shutdown() throws InterruptedException {
    executor.shutdown();
    executor.awaitTermination(10, TimeUnit.SECONDS);
  }
}
