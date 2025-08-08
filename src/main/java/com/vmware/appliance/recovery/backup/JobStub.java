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
import java.util.List;

public class JobStub extends Stub implements Job {
   public JobStub(ApiProvider apiProvider, TypeConverter typeConverter, StubConfigurationBase config) {
      super(apiProvider, typeConverter, new InterfaceIdentifier("com.vmware.appliance.recovery.backup.job"), config);
   }

   public JobStub(ApiProvider apiProvider, StubConfigurationBase config) {
      this(apiProvider, (TypeConverter)null, config);
   }

   public JobTypes.ReturnResult cancel(String id) {
      return this.cancel(id, (InvocationConfig)null);
   }

   public JobTypes.ReturnResult cancel(String id, InvocationConfig invocationConfig) {
      StructValueBuilder strBuilder = new StructValueBuilder(JobDefinitions.__cancelInput, this.converter);
      strBuilder.addStructField("id", id);
      JobTypes.ReturnResult result = null;
      result = (JobTypes.ReturnResult)this.invokeMethod(new MethodIdentifier(this.ifaceId, "cancel"), strBuilder, JobDefinitions.__cancelInput, JobDefinitions.__cancelOutput, Arrays.asList(new TypeReference<StructType>() {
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

   public void cancel(String id, AsyncCallback<JobTypes.ReturnResult> asyncCallback) {
      this.cancel(id, asyncCallback, (InvocationConfig)null);
   }

   public void cancel(String id, AsyncCallback<JobTypes.ReturnResult> asyncCallback, InvocationConfig invocationConfig) {
      StructValueBuilder strBuilder = new StructValueBuilder(JobDefinitions.__cancelInput, this.converter);
      strBuilder.addStructField("id", id);
      this.invokeMethodAsync(new MethodIdentifier(this.ifaceId, "cancel"), strBuilder, JobDefinitions.__cancelInput, JobDefinitions.__cancelOutput, Arrays.asList(new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.notFound;
         }
      }, new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.error;
         }
      }), invocationConfig, asyncCallback);
   }

   public JobTypes.BackupJobStatus create(JobTypes.BackupRequest piece) {
      return this.create(piece, (InvocationConfig)null);
   }

   public JobTypes.BackupJobStatus create(JobTypes.BackupRequest piece, InvocationConfig invocationConfig) {
      StructValueBuilder strBuilder = new StructValueBuilder(JobDefinitions.__createInput, this.converter);
      strBuilder.addStructField("piece", piece);
      JobTypes.BackupJobStatus result = null;
      result = (JobTypes.BackupJobStatus)this.invokeMethod(new MethodIdentifier(this.ifaceId, "create"), strBuilder, JobDefinitions.__createInput, JobDefinitions.__createOutput, Arrays.asList(new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.featureInUse;
         }
      }, new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.error;
         }
      }), invocationConfig);
      return result;
   }

   public void create(JobTypes.BackupRequest piece, AsyncCallback<JobTypes.BackupJobStatus> asyncCallback) {
      this.create(piece, asyncCallback, (InvocationConfig)null);
   }

   public void create(JobTypes.BackupRequest piece, AsyncCallback<JobTypes.BackupJobStatus> asyncCallback, InvocationConfig invocationConfig) {
      StructValueBuilder strBuilder = new StructValueBuilder(JobDefinitions.__createInput, this.converter);
      strBuilder.addStructField("piece", piece);
      this.invokeMethodAsync(new MethodIdentifier(this.ifaceId, "create"), strBuilder, JobDefinitions.__createInput, JobDefinitions.__createOutput, Arrays.asList(new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.featureInUse;
         }
      }, new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.error;
         }
      }), invocationConfig, asyncCallback);
   }

   public List<String> list() {
      return this.list((InvocationConfig)null);
   }

   public List<String> list(InvocationConfig invocationConfig) {
      StructValueBuilder strBuilder = new StructValueBuilder(JobDefinitions.__listInput, this.converter);
      List<String> result = null;
      result = (List)this.invokeMethod(new MethodIdentifier(this.ifaceId, "list"), strBuilder, JobDefinitions.__listInput, JobDefinitions.__listOutput, Arrays.asList(new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.error;
         }
      }), invocationConfig);
      return result;
   }

   public void list(AsyncCallback<List<String>> asyncCallback) {
      this.list(asyncCallback, (InvocationConfig)null);
   }

   public void list(AsyncCallback<List<String>> asyncCallback, InvocationConfig invocationConfig) {
      StructValueBuilder strBuilder = new StructValueBuilder(JobDefinitions.__listInput, this.converter);
      this.invokeMethodAsync(new MethodIdentifier(this.ifaceId, "list"), strBuilder, JobDefinitions.__listInput, JobDefinitions.__listOutput, Arrays.asList(new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.error;
         }
      }), invocationConfig, asyncCallback);
   }

   public JobTypes.BackupJobStatus get(String id) {
      return this.get(id, (InvocationConfig)null);
   }

   public JobTypes.BackupJobStatus get(String id, InvocationConfig invocationConfig) {
      StructValueBuilder strBuilder = new StructValueBuilder(JobDefinitions.__getInput, this.converter);
      strBuilder.addStructField("id", id);
      JobTypes.BackupJobStatus result = null;
      result = (JobTypes.BackupJobStatus)this.invokeMethod(new MethodIdentifier(this.ifaceId, "get"), strBuilder, JobDefinitions.__getInput, JobDefinitions.__getOutput, Arrays.asList(new TypeReference<StructType>() {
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

   public void get(String id, AsyncCallback<JobTypes.BackupJobStatus> asyncCallback) {
      this.get(id, asyncCallback, (InvocationConfig)null);
   }

   public void get(String id, AsyncCallback<JobTypes.BackupJobStatus> asyncCallback, InvocationConfig invocationConfig) {
      StructValueBuilder strBuilder = new StructValueBuilder(JobDefinitions.__getInput, this.converter);
      strBuilder.addStructField("id", id);
      this.invokeMethodAsync(new MethodIdentifier(this.ifaceId, "get"), strBuilder, JobDefinitions.__getInput, JobDefinitions.__getOutput, Arrays.asList(new TypeReference<StructType>() {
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
