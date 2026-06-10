package pl.ldz.concur.state;

import java.util.concurrent.atomic.LongAdder;

public class SharedCounter {
  private final LongAdder counter = new LongAdder();

  public void increment() {
    counter.increment();
  }

  public long get() {
    return counter.sum();
  }
}
