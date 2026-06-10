package pl.ldz.concur.only.tests.stru.concur.jav25;

import java.text.MessageFormat;
import java.time.Duration;
import java.time.Instant;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.StructuredTaskScope;
import java.util.concurrent.TimeoutException;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class StructurConcurVirtThreadsJav25 {

  /**
   * Returns the first successful result within timeout using virtual threads.
   */
  public String fetchFirstSuccessfulWithTimeout(Duration timeout) throws Exception {
    try (var scope = new StructuredTaskScope.ShutdownOnSuccess<String>()) {

      scope.fork(virtualThreadTask("Fast", 200));
      scope.fork(virtualThreadTask("Slow", 2000));
      scope.fork(virtualThreadFailingTask());

      try {
        scope.joinUntil(Instant.now().plus(timeout));
      } catch (TimeoutException e) {
        scope.shutdown(); // cancel remaining tasks
        throw e;
      }

      // Safe: ShutdownOnSuccess guarantees at least one successful task
      return scope.result();
    }
  }

  /**
   * Waits for all tasks to complete within timeout using virtual threads.
   * Fails fast if any task fails.
   */
  public String fetchAllOrThrowWithTimeout(Duration timeout) throws Exception {
    try (var scope = new StructuredTaskScope.ShutdownOnFailure()) {

      var task1 = scope.fork(virtualThreadTask("Task1", 500));
      var task2 = scope.fork(virtualThreadTask("Task2", 1500));

      try {
        scope.joinUntil(Instant.now().plus(timeout));
      } catch (TimeoutException e) {
        scope.shutdown(); // cancel remaining tasks
        throw e;
      }

      scope.throwIfFailed(); // throws if any task failed
      return MessageFormat.format("{0}-{1}", task1.get(), task2.get());
    }
  }

  /**
   * Demonstrates failure propagation using virtual threads.
   */
  public void fetchWithFailure() throws Exception {
    try (var scope = new StructuredTaskScope.ShutdownOnFailure()) {

      scope.fork(virtualThreadTask("OK", 200));
      scope.fork(virtualThreadFailingTask());

      scope.join();
      scope.throwIfFailed(); // throws ExecutionException
    }
  }

  /* ========== TASKS ========= */

  private Callable<String> virtualThreadTask(String name, long delayMillis) {
    // Use virtual thread by creating a new ThreadPerTask factory implicitly
    return () -> {
      Thread.sleep(delayMillis);
      return name;
    };
  }

  private Callable<String> virtualThreadFailingTask() {
    return () -> {
      Thread.sleep(300);
      throw new RuntimeException("Task failed");
    };
  }

  /* ========== TESTS ========= */
  
  @Test
  void testFetchFirstSuccessfulWithTimeout_success() throws Exception {
    String result = fetchFirstSuccessfulWithTimeout(Duration.ofSeconds(1));
    assertEquals("Fast", result);
  }

  @Test
  void testFetchFirstSuccessfulWithTimeout_timeout() {
    assertThrows(
        TimeoutException.class,
        () -> fetchFirstSuccessfulWithTimeout(Duration.ofMillis(100))
    );
  }

  @Test
  void testFetchAllOrThrowWithTimeout_success() throws Exception {
    String result = fetchAllOrThrowWithTimeout(Duration.ofSeconds(3));
    assertEquals("Task1-Task2", result);
  }

  @Test
  void testFetchAllOrThrowWithTimeout_timeout() {
    assertThrows(
        TimeoutException.class,
        () -> fetchAllOrThrowWithTimeout(Duration.ofSeconds(1))
    );
  }

  @Test
  void testFetchWithFailure() {
    assertThrows(ExecutionException.class, () -> fetchWithFailure());
  }
}