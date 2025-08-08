package com.vmware.vapi.bindings.client;

import com.vmware.vapi.std.Progress;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

public class AsyncCallbackFuture<T> extends AsyncCallback<T> implements Future<T> {
   private final Lock lock = new ReentrantLock();
   private final Condition set;
   private boolean completed;
   private T result;
   private RuntimeException error;

   public AsyncCallbackFuture() {
      this.set = this.lock.newCondition();
      this.completed = false;
   }

   public boolean cancel(boolean mayInterruptIfRunning) {
      return false;
   }

   public boolean isCancelled() {
      return false;
   }

   public boolean isDone() {
      this.lock.lock();

      boolean var1;
      try {
         var1 = this.completed;
      } finally {
         this.lock.unlock();
      }

      return var1;
   }

   public T get() throws InterruptedException, ExecutionException {
      this.lock.lock();

      T var1;
      try {
         while(!this.completed) {
            this.set.await();
         }

         if (this.error != null) {
            throw new ExecutionException(this.error);
         }

         var1 = this.result;
      } finally {
         this.lock.unlock();
      }

      return var1;
   }

   public T get(long timeout, TimeUnit unit) throws InterruptedException, ExecutionException, TimeoutException {
      this.lock.lock();

      T var8;
      try {
         while(!this.completed) {
            boolean signalled = this.set.await(timeout, unit);
            if (!signalled) {
               throw new TimeoutException();
            }
         }

         if (this.error != null) {
            throw new ExecutionException(this.error);
         }

         var8 = this.result;
      } finally {
         this.lock.unlock();
      }

      return var8;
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
