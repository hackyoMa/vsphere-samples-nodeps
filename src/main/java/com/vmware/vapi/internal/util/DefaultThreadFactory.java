package com.vmware.vapi.internal.util;

import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicInteger;

public class DefaultThreadFactory implements ThreadFactory {
   private final String prefix;
   private final AtomicInteger threadCount;

   public DefaultThreadFactory(String prefix) {
      this.prefix = prefix;
      this.threadCount = new AtomicInteger();
   }

   public Thread newThread(Runnable r) {
      return new Thread(r, this.prefix + this.threadCount.getAndIncrement());
   }
}
