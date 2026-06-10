package pl.ldz.concur.coordination;

import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.BlockingQueue;

public class ProducerConsumer {
  private final BlockingQueue<String> queue = new ArrayBlockingQueue<>(10);

  public void produce(String item) throws InterruptedException {
    queue.put(item);
  }

  public String consume() throws InterruptedException {
    return queue.take();
  }

  public void clear() {
    queue.clear();
  }
}
