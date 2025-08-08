package com.vmware.vapi.internal.core.abort;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.apache.commons.lang.Validate;

public class AbortHandleImpl implements AbortHandle {
   private boolean isAborted = false;
   private final List<AbortListener> listeners = new ArrayList();

   public synchronized void addAbortListener(AbortListener listener) {
      Validate.notNull(listener);
      if (!this.isAborted()) {
         this.listeners.add(listener);
      }
   }

   public void abort() {
      synchronized(this) {
         if (this.isAborted) {
            return;
         }

         this.isAborted = true;
      }

      Iterator i$ = this.listeners.iterator();

      while(i$.hasNext()) {
         AbortListener listener = (AbortListener)i$.next();
         listener.onAbort();
      }

   }

   public synchronized boolean isAborted() {
      return this.isAborted;
   }
}
