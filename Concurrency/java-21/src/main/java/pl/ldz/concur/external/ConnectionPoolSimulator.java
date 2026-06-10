package pl.ldz.concur.external;

import java.util.concurrent.Semaphore;
import java.util.concurrent.TimeUnit;

public class ConnectionPoolSimulator {
  private final Semaphore semaphore;
  private final int maxSize;

  public ConnectionPoolSimulator(int maxSize) {
    this.maxSize = maxSize;
    this.semaphore = new Semaphore(maxSize);
  }

  public boolean acquireConnection() throws InterruptedException {
    return semaphore.tryAcquire(2, TimeUnit.SECONDS);
  }

  public void releaseConnection() {
    semaphore.release();
  }

  public int getMaxSize() {
    return maxSize;
  }
}
