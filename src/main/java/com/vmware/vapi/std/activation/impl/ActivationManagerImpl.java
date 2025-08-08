package com.vmware.vapi.std.activation.impl;

import com.vmware.vapi.Message;
import com.vmware.vapi.MessageFactory;
import com.vmware.vapi.activation.ActivationMonitor;
import com.vmware.vapi.bindings.Structure;
import com.vmware.vapi.bindings.server.AsyncContext;
import com.vmware.vapi.core.MethodIdentifier;
import com.vmware.vapi.internal.std.activation.impl.ActivationRegistry;
import com.vmware.vapi.std.LocalizableMessage;
import com.vmware.vapi.std.activation.ActivationManagerProvider;
import com.vmware.vapi.std.errors.NotFound;
import java.util.Arrays;
import java.util.Collections;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import org.apache.commons.lang.Validate;

public class ActivationManagerImpl extends ActivationMonitor implements ActivationManagerProvider, ActivationRegistry {
   private final ConcurrentMap<String, ActivationManagerImpl.ActivationEntry> activations = new ConcurrentHashMap();

   public void register(String activationId, MethodIdentifier methodId) throws IllegalArgumentException, IllegalStateException {
      Validate.notNull(activationId);
      Validate.notNull(methodId);
      ActivationManagerImpl.ActivationEntry entry = new ActivationManagerImpl.ActivationEntry();
      ActivationManagerImpl.ActivationEntry old = (ActivationManagerImpl.ActivationEntry)this.activations.putIfAbsent(activationId, entry);
      if (old != null) {
         throw new IllegalStateException();
      }
   }

   public void unregister(String activationId) throws IllegalArgumentException {
      Validate.notNull(activationId);
      this.activations.remove(activationId);
   }

   public boolean isCancelRequested(String activationId) {
      if (activationId == null) {
         return false;
      } else {
         ActivationManagerImpl.ActivationEntry entry = (ActivationManagerImpl.ActivationEntry)this.activations.get(activationId);
         return entry == null ? false : entry.isCanceled();
      }
   }

   public void cancel(String activationId, AsyncContext<Void> asyncContext) {
      ActivationManagerImpl.ActivationEntry entry = this.getEntry(activationId);
      entry.cancel();
      asyncContext.setResult(null);
   }

   private ActivationManagerImpl.ActivationEntry getEntry(String activationId) throws NotFound {
      Validate.notNull(activationId);
      ActivationManagerImpl.ActivationEntry entry = (ActivationManagerImpl.ActivationEntry)this.activations.get(activationId);
      Message msg = MessageFactory.getMessage("vapi.activation.id.not.found", activationId);
      LocalizableMessage locMsg = new LocalizableMessage(msg.getId(), msg.getDefaultMessage(), Arrays.asList(msg.getArgs()));
      if (entry == null) {
         throw new NotFound(Collections.singletonList(locMsg), (Structure)null);
      } else {
         return entry;
      }
   }

   private static final class ActivationEntry {
      private volatile boolean canceled;

      private ActivationEntry() {
         this.canceled = false;
      }

      public boolean isCanceled() {
         return this.canceled;
      }

      public void cancel() {
         this.canceled = true;
      }

      // $FF: synthetic method
      ActivationEntry(Object x0) {
         this();
      }
   }
}
