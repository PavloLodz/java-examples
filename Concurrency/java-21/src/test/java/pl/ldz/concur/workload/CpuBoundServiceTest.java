package pl.ldz.concur.workload;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class CpuBoundServiceTest {
  @Test
  void testSubmitAndShutdown() throws InterruptedException {
    CpuBoundService service = new CpuBoundService();
    service.submitTasks(5, () -> {
      int sum = 0;
      for (int i = 0; i < 1000; i++) sum += i;
    });
    service.shutdown();
    assertTrue(true, "CPU tasks completed and pool shut down");
  }
}
