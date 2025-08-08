package com.vmware.vapi.bindings.client;

import com.vmware.vapi.std.Progress;
import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

public class AsyncCallbackSyncAdapter<T> extends AsyncCallback<T> {
   private final Lock lock = new ReentrantLock();
   private final Condition set;
   private boolean completed;
   private T result;
   private RuntimeException error;

   public AsyncCallbackSyncAdapter() {
      this.set = this.lock.newCondition();
      this.completed = false;
   }

   public T get() throws InterruptedException {
      this.lock.lock();

      T var1;
      try {
         while(!this.completed) {
            this.set.await();
         }

         if (this.error != null) {
            throw this.error;
         }

         var1 = this.result;
      } finally {
         this.lock.unlock();
      }

      return var1;
   }

   public void onProgress(Progress progress) {
   }

   public void onResult(T result) {
      this.lock.lock();

      try {
         this.result = result;
         this.completed = true;
         this.set.signalAll();
      } finally {
         this.lock.unlock();
      }

   }

   public void onError(RuntimeException error) {
      this.lock.lock();

      try {
         this.error = error;
         this.completed = true;
         this.set.signalAll();
      } finally {
         this.lock.unlock();
      }

   }
}
