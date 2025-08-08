package com.vmware.appliance.recovery.restore;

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

public class JobStub extends Stub implements Job {
   public JobStub(ApiProvider apiProvider, TypeConverter typeConverter, StubConfigurationBase config) {
      super(apiProvider, typeConverter, new InterfaceIdentifier("com.vmware.appliance.recovery.restore.job"), config);
   }

   public JobStub(ApiProvider apiProvider, StubConfigurationBase config) {
      this(apiProvider, (TypeConverter)null, config);
   }

   public JobTypes.ReturnResult cancel() {
      return this.cancel((InvocationConfig)null);
   }

   public JobTypes.ReturnResult cancel(InvocationConfig invocationConfig) {
      StructValueBuilder strBuilder = new StructValueBuilder(JobDefinitions.__cancelInput, this.converter);
      JobTypes.ReturnResult result = null;
      result = (JobTypes.ReturnResult)this.invokeMethod(new MethodIdentifier(this.ifaceId, "cancel"), strBuilder, JobDefinitions.__cancelInput, JobDefinitions.__cancelOutput, Arrays.asList(new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.error;
         }
      }), invocationConfig);
      return result;
   }

   public void cancel(AsyncCallback<JobTypes.ReturnResult> asyncCallback) {
      this.cancel(asyncCallback, (InvocationConfig)null);
   }

   public void cancel(AsyncCallback<JobTypes.ReturnResult> asyncCallback, InvocationConfig invocationConfig) {
      StructValueBuilder strBuilder = new StructValueBuilder(JobDefinitions.__cancelInput, this.converter);
      this.invokeMethodAsync(new MethodIdentifier(this.ifaceId, "cancel"), strBuilder, JobDefinitions.__cancelInput, JobDefinitions.__cancelOutput, Arrays.asList(new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.error;
         }
      }), invocationConfig, asyncCallback);
   }

   public JobTypes.RestoreJobStatus create(JobTypes.RestoreRequest piece) {
      return this.create(piece, (InvocationConfig)null);
   }

   public JobTypes.RestoreJobStatus create(JobTypes.RestoreRequest piece, InvocationConfig invocationConfig) {
      StructValueBuilder strBuilder = new StructValueBuilder(JobDefinitions.__createInput, this.converter);
      strBuilder.addStructField("piece", piece);
      JobTypes.RestoreJobStatus result = null;
      result = (JobTypes.RestoreJobStatus)this.invokeMethod(new MethodIdentifier(this.ifaceId, "create"), strBuilder, JobDefinitions.__createInput, JobDefinitions.__createOutput, Arrays.asList(new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.featureInUse;
         }
      }, new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.notAllowedInCurrentState;
         }
      }, new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.error;
         }
      }), invocationConfig);
      return result;
   }

   public void create(JobTypes.RestoreRequest piece, AsyncCallback<JobTypes.RestoreJobStatus> asyncCallback) {
      this.create(piece, asyncCallback, (InvocationConfig)null);
   }

   public void create(JobTypes.RestoreRequest piece, AsyncCallback<JobTypes.RestoreJobStatus> asyncCallback, InvocationConfig invocationConfig) {
      StructValueBuilder strBuilder = new StructValueBuilder(JobDefinitions.__createInput, this.converter);
      strBuilder.addStructField("piece", piece);
      this.invokeMethodAsync(new MethodIdentifier(this.ifaceId, "create"), strBuilder, JobDefinitions.__createInput, JobDefinitions.__createOutput, Arrays.asList(new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.featureInUse;
         }
      }, new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.notAllowedInCurrentState;
         }
      }, new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.error;
         }
      }), invocationConfig, asyncCallback);
   }

   public JobTypes.RestoreJobStatus get() {
      return this.get((InvocationConfig)null);
   }

   public JobTypes.RestoreJobStatus get(InvocationConfig invocationConfig) {
      StructValueBuilder strBuilder = new StructValueBuilder(JobDefinitions.__getInput, this.converter);
      JobTypes.RestoreJobStatus result = null;
      result = (JobTypes.RestoreJobStatus)this.invokeMethod(new MethodIdentifier(this.ifaceId, "get"), strBuilder, JobDefinitions.__getInput, JobDefinitions.__getOutput, Arrays.asList(new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.error;
         }
      }), invocationConfig);
      return result;
   }

   public void get(AsyncCallback<JobTypes.RestoreJobStatus> asyncCallback) {
      this.get(asyncCallback, (InvocationConfig)null);
   }

   public void get(AsyncCallback<JobTypes.RestoreJobStatus> asyncCallback, InvocationConfig invocationConfig) {
      StructValueBuilder strBuilder = new StructValueBuilder(JobDefinitions.__getInput, this.converter);
      this.invokeMethodAsync(new MethodIdentifier(this.ifaceId, "get"), strBuilder, JobDefinitions.__getInput, JobDefinitions.__getOutput, Arrays.asList(new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.error;
         }
      }), invocationConfig, asyncCallback);
   }
}
