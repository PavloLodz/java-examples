package pl.ldz.concur.runtime;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class VirtualThreadDemoTest {
  @Test
  void testParallelTasksSum() {
    int result = VirtualThreadDemo.runParallelTasks(10);
    assertEquals(45, result); // 0+1+...+9
  }
}
