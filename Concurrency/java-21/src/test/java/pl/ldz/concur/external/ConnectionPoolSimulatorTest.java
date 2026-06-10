package pl.ldz.concur.external;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class ConnectionPoolSimulatorTest {
  @Test
  void testAcquireAndRelease() throws InterruptedException {
    ConnectionPoolSimulator pool = new ConnectionPoolSimulator(2);
    assertTrue(pool.acquireConnection());
    assertTrue(pool.acquireConnection());
    pool.releaseConnection();
    assertTrue(pool.acquireConnection());
  }
}
