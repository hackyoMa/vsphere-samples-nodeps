package com.vmware.appliance.recovery.backup;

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
import java.util.Map;

public class SchedulesStub extends Stub implements Schedules {
   public SchedulesStub(ApiProvider apiProvider, TypeConverter typeConverter, StubConfigurationBase config) {
      super(apiProvider, typeConverter, new InterfaceIdentifier("com.vmware.appliance.recovery.backup.schedules"), config);
   }

   public SchedulesStub(ApiProvider apiProvider, StubConfigurationBase config) {
      this(apiProvider, (TypeConverter)null, config);
   }

   public Map<String, SchedulesTypes.Info> list() {
      return this.list((InvocationConfig)null);
   }

   public Map<String, SchedulesTypes.Info> list(InvocationConfig invocationConfig) {
      StructValueBuilder strBuilder = new StructValueBuilder(SchedulesDefinitions.__listInput, this.converter);
      Map<String, SchedulesTypes.Info> result = null;
      result = (Map)this.invokeMethod(new MethodIdentifier(this.ifaceId, "list"), strBuilder, SchedulesDefinitions.__listInput, SchedulesDefinitions.__listOutput, Arrays.asList(new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.error;
         }
      }), invocationConfig);
      return result;
   }

   public void list(AsyncCallback<Map<String, SchedulesTypes.Info>> asyncCallback) {
      this.list(asyncCallback, (InvocationConfig)null);
   }

   public void list(AsyncCallback<Map<String, SchedulesTypes.Info>> asyncCallback, InvocationConfig invocationConfig) {
      StructValueBuilder strBuilder = new StructValueBuilder(SchedulesDefinitions.__listInput, this.converter);
      this.invokeMethodAsync(new MethodIdentifier(this.ifaceId, "list"), strBuilder, SchedulesDefinitions.__listInput, SchedulesDefinitions.__listOutput, Arrays.asList(new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.error;
         }
      }), invocationConfig, asyncCallback);
   }

   public JobTypes.BackupJobStatus run(String schedule, String comment) {
      return this.run(schedule, comment, (InvocationConfig)null);
   }

   public JobTypes.BackupJobStatus run(String schedule, String comment, InvocationConfig invocationConfig) {
      StructValueBuilder strBuilder = new StructValueBuilder(SchedulesDefinitions.__runInput, this.converter);
      strBuilder.addStructField("schedule", schedule);
      strBuilder.addStructField("comment", comment);
      JobTypes.BackupJobStatus result = null;
      result = (JobTypes.BackupJobStatus)this.invokeMethod(new MethodIdentifier(this.ifaceId, "run"), strBuilder, SchedulesDefinitions.__runInput, SchedulesDefinitions.__runOutput, Arrays.asList(new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.featureInUse;
         }
      }, new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.notFound;
         }
      }, new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.error;
         }
      }), invocationConfig);
      return result;
   }

   public void run(String schedule, String comment, AsyncCallback<JobTypes.BackupJobStatus> asyncCallback) {
      this.run(schedule, comment, asyncCallback, (InvocationConfig)null);
   }

   public void run(String schedule, String comment, AsyncCallback<JobTypes.BackupJobStatus> asyncCallback, InvocationConfig invocationConfig) {
      StructValueBuilder strBuilder = new StructValueBuilder(SchedulesDefinitions.__runInput, this.converter);
      strBuilder.addStructField("schedule", schedule);
      strBuilder.addStructField("comment", comment);
      this.invokeMethodAsync(new MethodIdentifier(this.ifaceId, "run"), strBuilder, SchedulesDefinitions.__runInput, SchedulesDefinitions.__runOutput, Arrays.asList(new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.featureInUse;
         }
      }, new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.notFound;
         }
      }, new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.error;
         }
      }), invocationConfig, asyncCallback);
   }

   public SchedulesTypes.Info get(String schedule) {
      return this.get(schedule, (InvocationConfig)null);
   }

   public SchedulesTypes.Info get(String schedule, InvocationConfig invocationConfig) {
      StructValueBuilder strBuilder = new StructValueBuilder(SchedulesDefinitions.__getInput, this.converter);
      strBuilder.addStructField("schedule", schedule);
      SchedulesTypes.Info result = null;
      result = (SchedulesTypes.Info)this.invokeMethod(new MethodIdentifier(this.ifaceId, "get"), strBuilder, SchedulesDefinitions.__getInput, SchedulesDefinitions.__getOutput, Arrays.asList(new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.notFound;
         }
      }, new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.error;
         }
      }), invocationConfig);
      return result;
   }

   public void get(String schedule, AsyncCallback<SchedulesTypes.Info> asyncCallback) {
      this.get(schedule, asyncCallback, (InvocationConfig)null);
   }

   public void get(String schedule, AsyncCallback<SchedulesTypes.Info> asyncCallback, InvocationConfig invocationConfig) {
      StructValueBuilder strBuilder = new StructValueBuilder(SchedulesDefinitions.__getInput, this.converter);
      strBuilder.addStructField("schedule", schedule);
      this.invokeMethodAsync(new MethodIdentifier(this.ifaceId, "get"), strBuilder, SchedulesDefinitions.__getInput, SchedulesDefinitions.__getOutput, Arrays.asList(new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.notFound;
         }
      }, new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.error;
         }
      }), invocationConfig, asyncCallback);
   }

   public void create(String schedule, SchedulesTypes.CreateSpec spec) {
      this.create(schedule, spec, (InvocationConfig)null);
   }

   public void create(String schedule, SchedulesTypes.CreateSpec spec, InvocationConfig invocationConfig) {
      StructValueBuilder strBuilder = new StructValueBuilder(SchedulesDefinitions.__createInput, this.converter);
      strBuilder.addStructField("schedule", schedule);
      strBuilder.addStructField("spec", spec);
      this.invokeMethod(new MethodIdentifier(this.ifaceId, "create"), strBuilder, SchedulesDefinitions.__createInput, SchedulesDefinitions.__createOutput, Arrays.asList(new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.invalidArgument;
         }
      }, new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.alreadyExists;
         }
      }, new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.error;
         }
      }), invocationConfig);
   }

   public void create(String schedule, SchedulesTypes.CreateSpec spec, AsyncCallback<Void> asyncCallback) {
      this.create(schedule, spec, asyncCallback, (InvocationConfig)null);
   }

   public void create(String schedule, SchedulesTypes.CreateSpec spec, AsyncCallback<Void> asyncCallback, InvocationConfig invocationConfig) {
      StructValueBuilder strBuilder = new StructValueBuilder(SchedulesDefinitions.__createInput, this.converter);
      strBuilder.addStructField("schedule", schedule);
      strBuilder.addStructField("spec", spec);
      this.invokeMethodAsync(new MethodIdentifier(this.ifaceId, "create"), strBuilder, SchedulesDefinitions.__createInput, SchedulesDefinitions.__createOutput, Arrays.asList(new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.invalidArgument;
         }
      }, new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.alreadyExists;
         }
      }, new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.error;
         }
      }), invocationConfig, asyncCallback);
   }

   public void update(String schedule, SchedulesTypes.UpdateSpec spec) {
      this.update(schedule, spec, (InvocationConfig)null);
   }

   public void update(String schedule, SchedulesTypes.UpdateSpec spec, InvocationConfig invocationConfig) {
      StructValueBuilder strBuilder = new StructValueBuilder(SchedulesDefinitions.__updateInput, this.converter);
      strBuilder.addStructField("schedule", schedule);
      strBuilder.addStructField("spec", spec);
      this.invokeMethod(new MethodIdentifier(this.ifaceId, "update"), strBuilder, SchedulesDefinitions.__updateInput, SchedulesDefinitions.__updateOutput, Arrays.asList(new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.invalidArgument;
         }
      }, new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.notFound;
         }
      }, new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.error;
         }
      }), invocationConfig);
   }

   public void update(String schedule, SchedulesTypes.UpdateSpec spec, AsyncCallback<Void> asyncCallback) {
      this.update(schedule, spec, asyncCallback, (InvocationConfig)null);
   }

   public void update(String schedule, SchedulesTypes.UpdateSpec spec, AsyncCallback<Void> asyncCallback, InvocationConfig invocationConfig) {
      StructValueBuilder strBuilder = new StructValueBuilder(SchedulesDefinitions.__updateInput, this.converter);
      strBuilder.addStructField("schedule", schedule);
      strBuilder.addStructField("spec", spec);
      this.invokeMethodAsync(new MethodIdentifier(this.ifaceId, "update"), strBuilder, SchedulesDefinitions.__updateInput, SchedulesDefinitions.__updateOutput, Arrays.asList(new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.invalidArgument;
         }
      }, new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.notFound;
         }
      }, new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.error;
         }
      }), invocationConfig, asyncCallback);
   }

   public void delete(String schedule) {
      this.delete(schedule, (InvocationConfig)null);
   }

   public void delete(String schedule, InvocationConfig invocationConfig) {
      StructValueBuilder strBuilder = new StructValueBuilder(SchedulesDefinitions.__deleteInput, this.converter);
      strBuilder.addStructField("schedule", schedule);
      this.invokeMethod(new MethodIdentifier(this.ifaceId, "delete"), strBuilder, SchedulesDefinitions.__deleteInput, SchedulesDefinitions.__deleteOutput, Arrays.asList(new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.notFound;
         }
      }, new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.error;
         }
      }), invocationConfig);
   }

   public void delete(String schedule, AsyncCallback<Void> asyncCallback) {
      this.delete(schedule, asyncCallback, (InvocationConfig)null);
   }

   public void delete(String schedule, AsyncCallback<Void> asyncCallback, InvocationConfig invocationConfig) {
      StructValueBuilder strBuilder = new StructValueBuilder(SchedulesDefinitions.__deleteInput, this.converter);
      strBuilder.addStructField("schedule", schedule);
      this.invokeMethodAsync(new MethodIdentifier(this.ifaceId, "delete"), strBuilder, SchedulesDefinitions.__deleteInput, SchedulesDefinitions.__deleteOutput, Arrays.asList(new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.notFound;
         }
      }, new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.error;
         }
      }), invocationConfig, asyncCallback);
   }
}
