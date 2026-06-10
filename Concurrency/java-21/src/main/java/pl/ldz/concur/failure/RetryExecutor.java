package pl.ldz.concur.failure;

import java.util.concurrent.Callable;
import java.util.concurrent.TimeUnit;

public class RetryExecutor {

  public static <T> T executeWithRetry(Callable<T> task, int maxRetries) throws Exception {
    Exception lastException = null;
    for (int attempt = 0; attempt <= maxRetries; attempt++) {
      try {
        return task.call();
      } catch (Exception e) {
        lastException = e;
        if (attempt < maxRetries) {
          TimeUnit.MILLISECONDS.sleep((long) Math.pow(2, attempt) * 10);
        }
      }
    }
    // TODO: check npe
    throw lastException;
  }
}
