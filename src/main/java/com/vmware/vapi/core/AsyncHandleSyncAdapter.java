package com.vmware.vapi.core;

import com.vmware.vapi.data.DataValue;
import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

public class AsyncHandleSyncAdapter<T> extends AsyncHandle<T> {
   private final Lock lock = new ReentrantLock();
   private final Condition set;
   private boolean completed;
   private T result;
   private RuntimeException error;

   public AsyncHandleSyncAdapter() {
      this.set = this.lock.newCondition();
      this.completed = false;
   }

   private void await() {
      this.lock.lock();

      try {
         while(!this.completed) {
            this.set.await();
         }
      } catch (InterruptedException var5) {
         Thread.currentThread().interrupt();
      } finally {
         this.lock.unlock();
      }

   }

   public T get() {
      this.await();
      if (this.error != null) {
         throw this.error;
      } else {
         return this.result;
      }
   }

   public void setResult(T result) {
      this.lock.lock();

      try {
         this.assertNotCompleted();
         this.result = result;
         this.completed = true;
         this.set.signalAll();
      } finally {
         this.lock.unlock();
      }

   }

   public void setError(RuntimeException value) {
      this.lock.lock();

      try {
         this.assertNotCompleted();
         this.error = value;
         this.completed = true;
         this.set.signalAll();
      } finally {
         this.lock.unlock();
      }

   }

   public void updateProgress(DataValue progress) {
      this.lock.lock();

      try {
         this.assertNotCompleted();
      } finally {
         this.lock.unlock();
      }

   }

   private void assertNotCompleted() {
      if (this.completed) {
         throw new IllegalStateException("Operation is already completed");
      }
   }
}
