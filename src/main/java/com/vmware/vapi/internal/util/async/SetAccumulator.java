package com.vmware.vapi.internal.util.async;

import com.vmware.vapi.core.AsyncHandle;
import com.vmware.vapi.data.DataValue;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

public class SetAccumulator<T> {
   private final AsyncHandle<Set<T>> asyncHandle;
   private final int total;
   private int received;
   private final Set<T> accumulator;

   public SetAccumulator(AsyncHandle<Set<T>> asyncHandle, int total) {
      this.asyncHandle = asyncHandle;
      this.total = total;
      this.received = 0;
      this.accumulator = new HashSet();
      if (total == 0) {
         asyncHandle.setResult(this.accumulator);
      }

   }

   public AsyncHandle<Set<T>> createSlave() {
      return new AsyncHandle<Set<T>>() {
         public void updateProgress(DataValue progress) {
         }

         public void setResult(Set<T> result) {
            SetAccumulator.this.onResult(result);
         }

         public void setError(RuntimeException error) {
            SetAccumulator.this.onError(error);
         }
      };
   }

   public AsyncHandle<T> createSlaveForOneElement() {
      return new AsyncHandle<T>() {
         public void updateProgress(DataValue progress) {
         }

         public void setResult(T result) {
            Set s;
            if (result != null) {
               s = Collections.singleton(result);
            } else {
               s = Collections.emptySet();
            }

            SetAccumulator.this.onResult(s);
         }

         public void setError(RuntimeException error) {
            SetAccumulator.this.onError(error);
         }
      };
   }

   private void onResult(Set<T> value) {
      synchronized(this.accumulator) {
         if (this.received < this.total) {
            this.accumulator.addAll(value);
            this.subsidiaryOperationCompleted();
         }
      }
   }

   private void onError(RuntimeException error) {
      this.subsidiaryOperationCompleted();
   }

   private void subsidiaryOperationCompleted() {
      synchronized(this.accumulator) {
         ++this.received;
         if (this.received >= this.total) {
            this.asyncHandle.setResult(this.accumulator);
         }

      }
   }
}
