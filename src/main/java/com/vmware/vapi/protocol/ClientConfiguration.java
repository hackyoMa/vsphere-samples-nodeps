package com.vmware.vapi.protocol;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.Executor;

public final class ClientConfiguration {
   private final List<RequestProcessor> proc;
   private final Executor executor;
   private final boolean hasUserDefinedProc;

   private ClientConfiguration(List<RequestProcessor> requestProcessors, Executor executor) {
      this.hasUserDefinedProc = requestProcessors != null;
      this.proc = Collections.unmodifiableList(this.createRequestProcessorsList(requestProcessors));
      this.executor = executor;
   }

   public List<RequestProcessor> getRequestProcessors() {
      return this.proc;
   }

   public Executor getExecutor() {
      return this.executor;
   }

   private ArrayList<RequestProcessor> createRequestProcessorsList(List<RequestProcessor> additionalProcessors) {
      ArrayList<RequestProcessor> proc = new ArrayList();
      if (additionalProcessors != null) {
         proc.addAll(additionalProcessors);
      }

      return proc;
   }

   private boolean hasUserDefinedProc() {
      return this.hasUserDefinedProc;
   }

   // $FF: synthetic method
   ClientConfiguration(List x0, Executor x1, Object x2) {
      this(x0, x1);
   }

   public static final class Builder {
      private List<RequestProcessor> requestProcessors;
      private Executor executor;

      public Builder() {
      }

      public Builder(ClientConfiguration config) {
         if (config != null) {
            this.executor = config.getExecutor();
            if (config.hasUserDefinedProc()) {
               this.requestProcessors = new ArrayList(config.getRequestProcessors());
            }
         }

      }

      public ClientConfiguration.Builder setRequestProcessors(List<RequestProcessor> processors) {
         this.requestProcessors = processors;
         return this;
      }

      public List<RequestProcessor> getRequestProcessors() {
         return this.requestProcessors;
      }

      public ClientConfiguration.Builder setExecutor(Executor executor) {
         this.executor = executor;
         return this;
      }

      public ClientConfiguration getConfig() {
         return new ClientConfiguration(this.requestProcessors, this.executor);
      }
   }
}
