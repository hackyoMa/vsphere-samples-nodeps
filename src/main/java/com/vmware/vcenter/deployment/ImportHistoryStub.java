package com.vmware.vcenter.deployment;

import com.vmware.vapi.bindings.StubConfigurationBase;
import com.vmware.vapi.bindings.client.AsyncCallback;
import com.vmware.vapi.bindings.client.InvocationConfig;
import com.vmware.vapi.bindings.type.StructType;
import com.vmware.vapi.bindings.type.TypeReference;
import com.vmware.vapi.core.ApiProvider;
import com.vmware.vapi.core.InterfaceIdentifier;
import com.vmware.vapi.core.MethodIdentifier;
import com.vmware.vapi.internal.bindings.StructValueBuilder;
import com.vmware.vapi.internal.bindings.Stub;
import com.vmware.vapi.internal.bindings.TypeConverter;
import java.util.Arrays;

public class ImportHistoryStub extends Stub implements ImportHistory {
   public ImportHistoryStub(ApiProvider apiProvider, TypeConverter typeConverter, StubConfigurationBase config) {
      super(apiProvider, typeConverter, new InterfaceIdentifier("com.vmware.vcenter.deployment.import_history"), config);
   }

   public ImportHistoryStub(ApiProvider apiProvider, StubConfigurationBase config) {
      this(apiProvider, (TypeConverter)null, config);
   }

   public ImportHistoryTypes.Info get() {
      return this.get((InvocationConfig)null);
   }

   public ImportHistoryTypes.Info get(InvocationConfig invocationConfig) {
      StructValueBuilder strBuilder = new StructValueBuilder(ImportHistoryDefinitions.__getInput, this.converter);
      ImportHistoryTypes.Info result = null;
      result = (ImportHistoryTypes.Info)this.invokeMethod(new MethodIdentifier(this.ifaceId, "get"), strBuilder, ImportHistoryDefinitions.__getInput, ImportHistoryDefinitions.__getOutput, Arrays.asList(new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.unauthenticated;
         }
      }, new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.unauthorized;
         }
      }, new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.error;
         }
      }), invocationConfig);
      return result;
   }

   public void get(AsyncCallback<ImportHistoryTypes.Info> asyncCallback) {
      this.get(asyncCallback, (InvocationConfig)null);
   }

   public void get(AsyncCallback<ImportHistoryTypes.Info> asyncCallback, InvocationConfig invocationConfig) {
      StructValueBuilder strBuilder = new StructValueBuilder(ImportHistoryDefinitions.__getInput, this.converter);
      this.invokeMethodAsync(new MethodIdentifier(this.ifaceId, "get"), strBuilder, ImportHistoryDefinitions.__getInput, ImportHistoryDefinitions.__getOutput, Arrays.asList(new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.unauthenticated;
         }
      }, new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.unauthorized;
         }
      }, new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.error;
         }
      }), invocationConfig, asyncCallback);
   }

   public void start(ImportHistoryTypes.CreateSpec spec) {
      this.start(spec, (InvocationConfig)null);
   }

   public void start(ImportHistoryTypes.CreateSpec spec, InvocationConfig invocationConfig) {
      StructValueBuilder strBuilder = new StructValueBuilder(ImportHistoryDefinitions.__startInput, this.converter);
      strBuilder.addStructField("spec", spec);
      this.invokeMethod(new MethodIdentifier(this.ifaceId, "start"), strBuilder, ImportHistoryDefinitions.__startInput, ImportHistoryDefinitions.__startOutput, Arrays.asList(new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.unauthenticated;
         }
      }, new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.unauthorized;
         }
      }, new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.notAllowedInCurrentState;
         }
      }, new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.alreadyInDesiredState;
         }
      }, new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.error;
         }
      }), invocationConfig);
   }

   public void start(ImportHistoryTypes.CreateSpec spec, AsyncCallback<Void> asyncCallback) {
      this.start(spec, asyncCallback, (InvocationConfig)null);
   }

   public void start(ImportHistoryTypes.CreateSpec spec, AsyncCallback<Void> asyncCallback, InvocationConfig invocationConfig) {
      StructValueBuilder strBuilder = new StructValueBuilder(ImportHistoryDefinitions.__startInput, this.converter);
      strBuilder.addStructField("spec", spec);
      this.invokeMethodAsync(new MethodIdentifier(this.ifaceId, "start"), strBuilder, ImportHistoryDefinitions.__startInput, ImportHistoryDefinitions.__startOutput, Arrays.asList(new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.unauthenticated;
         }
      }, new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.unauthorized;
         }
      }, new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.notAllowedInCurrentState;
         }
      }, new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.alreadyInDesiredState;
         }
      }, new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.error;
         }
      }), invocationConfig, asyncCallback);
   }

   public void pause() {
      this.pause((InvocationConfig)null);
   }

   public void pause(InvocationConfig invocationConfig) {
      StructValueBuilder strBuilder = new StructValueBuilder(ImportHistoryDefinitions.__pauseInput, this.converter);
      this.invokeMethod(new MethodIdentifier(this.ifaceId, "pause"), strBuilder, ImportHistoryDefinitions.__pauseInput, ImportHistoryDefinitions.__pauseOutput, Arrays.asList(new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.unauthenticated;
         }
      }, new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.unauthorized;
         }
      }, new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.notAllowedInCurrentState;
         }
      }, new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.alreadyInDesiredState;
         }
      }, new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.error;
         }
      }), invocationConfig);
   }

   public void pause(AsyncCallback<Void> asyncCallback) {
      this.pause(asyncCallback, (InvocationConfig)null);
   }

   public void pause(AsyncCallback<Void> asyncCallback, InvocationConfig invocationConfig) {
      StructValueBuilder strBuilder = new StructValueBuilder(ImportHistoryDefinitions.__pauseInput, this.converter);
      this.invokeMethodAsync(new MethodIdentifier(this.ifaceId, "pause"), strBuilder, ImportHistoryDefinitions.__pauseInput, ImportHistoryDefinitions.__pauseOutput, Arrays.asList(new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.unauthenticated;
         }
      }, new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.unauthorized;
         }
      }, new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.notAllowedInCurrentState;
         }
      }, new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.alreadyInDesiredState;
         }
      }, new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.error;
         }
      }), invocationConfig, asyncCallback);
   }

   public void resume() {
      this.resume((InvocationConfig)null);
   }

   public void resume(InvocationConfig invocationConfig) {
      StructValueBuilder strBuilder = new StructValueBuilder(ImportHistoryDefinitions.__resumeInput, this.converter);
      this.invokeMethod(new MethodIdentifier(this.ifaceId, "resume"), strBuilder, ImportHistoryDefinitions.__resumeInput, ImportHistoryDefinitions.__resumeOutput, Arrays.asList(new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.unauthenticated;
         }
      }, new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.unauthorized;
         }
      }, new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.notAllowedInCurrentState;
         }
      }, new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.alreadyInDesiredState;
         }
      }, new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.error;
         }
      }), invocationConfig);
   }

   public void resume(AsyncCallback<Void> asyncCallback) {
      this.resume(asyncCallback, (InvocationConfig)null);
   }

   public void resume(AsyncCallback<Void> asyncCallback, InvocationConfig invocationConfig) {
      StructValueBuilder strBuilder = new StructValueBuilder(ImportHistoryDefinitions.__resumeInput, this.converter);
      this.invokeMethodAsync(new MethodIdentifier(this.ifaceId, "resume"), strBuilder, ImportHistoryDefinitions.__resumeInput, ImportHistoryDefinitions.__resumeOutput, Arrays.asList(new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.unauthenticated;
         }
      }, new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.unauthorized;
         }
      }, new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.notAllowedInCurrentState;
         }
      }, new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.alreadyInDesiredState;
         }
      }, new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.error;
         }
      }), invocationConfig, asyncCallback);
   }

   public void cancel() {
      this.cancel((InvocationConfig)null);
   }

   public void cancel(InvocationConfig invocationConfig) {
      StructValueBuilder strBuilder = new StructValueBuilder(ImportHistoryDefinitions.__cancelInput, this.converter);
      this.invokeMethod(new MethodIdentifier(this.ifaceId, "cancel"), strBuilder, ImportHistoryDefinitions.__cancelInput, ImportHistoryDefinitions.__cancelOutput, Arrays.asList(new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.unauthenticated;
         }
      }, new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.unauthorized;
         }
      }, new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.notAllowedInCurrentState;
         }
      }, new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.alreadyInDesiredState;
         }
      }, new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.error;
         }
      }), invocationConfig);
   }

   public void cancel(AsyncCallback<Void> asyncCallback) {
      this.cancel(asyncCallback, (InvocationConfig)null);
   }

   public void cancel(AsyncCallback<Void> asyncCallback, InvocationConfig invocationConfig) {
      StructValueBuilder strBuilder = new StructValueBuilder(ImportHistoryDefinitions.__cancelInput, this.converter);
      this.invokeMethodAsync(new MethodIdentifier(this.ifaceId, "cancel"), strBuilder, ImportHistoryDefinitions.__cancelInput, ImportHistoryDefinitions.__cancelOutput, Arrays.asList(new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.unauthenticated;
         }
      }, new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.unauthorized;
         }
      }, new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.notAllowedInCurrentState;
         }
      }, new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.alreadyInDesiredState;
         }
      }, new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.error;
         }
      }), invocationConfig, asyncCallback);
   }
}
