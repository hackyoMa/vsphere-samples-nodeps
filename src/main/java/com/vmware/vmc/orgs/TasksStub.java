package com.vmware.vmc.orgs;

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
import com.vmware.vmc.model.Task;
import java.util.Arrays;
import java.util.List;

public class TasksStub extends Stub implements Tasks {
   public TasksStub(ApiProvider apiProvider, TypeConverter typeConverter, StubConfigurationBase config) {
      super(apiProvider, typeConverter, new InterfaceIdentifier("com.vmware.vmc.orgs.tasks"), config);
   }

   public TasksStub(ApiProvider apiProvider, StubConfigurationBase config) {
      this(apiProvider, (TypeConverter)null, config);
   }

   public Task get(String org, String taskId) {
      return this.get(org, taskId, (InvocationConfig)null);
   }

   public Task get(String org, String taskId, InvocationConfig invocationConfig) {
      StructValueBuilder strBuilder = new StructValueBuilder(TasksDefinitions.__getInput, this.converter);
      strBuilder.addStructField("org", org);
      strBuilder.addStructField("task_id", taskId);
      Task result = null;
      result = (Task)this.invokeMethod(new MethodIdentifier(this.ifaceId, "get"), strBuilder, TasksDefinitions.__getInput, TasksDefinitions.__getOutput, Arrays.asList(new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.unauthorized;
         }
      }, new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.notFound;
         }
      }, new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.unauthenticated;
         }
      }), invocationConfig);
      return result;
   }

   public void get(String org, String taskId, AsyncCallback<Task> asyncCallback) {
      this.get(org, taskId, asyncCallback, (InvocationConfig)null);
   }

   public void get(String org, String taskId, AsyncCallback<Task> asyncCallback, InvocationConfig invocationConfig) {
      StructValueBuilder strBuilder = new StructValueBuilder(TasksDefinitions.__getInput, this.converter);
      strBuilder.addStructField("org", org);
      strBuilder.addStructField("task_id", taskId);
      this.invokeMethodAsync(new MethodIdentifier(this.ifaceId, "get"), strBuilder, TasksDefinitions.__getInput, TasksDefinitions.__getOutput, Arrays.asList(new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.unauthorized;
         }
      }, new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.notFound;
         }
      }, new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.unauthenticated;
         }
      }), invocationConfig, asyncCallback);
   }

   public List<Task> list(String org, String filter) {
      return this.list(org, filter, (InvocationConfig)null);
   }

   public List<Task> list(String org, String filter, InvocationConfig invocationConfig) {
      StructValueBuilder strBuilder = new StructValueBuilder(TasksDefinitions.__listInput, this.converter);
      strBuilder.addStructField("org", org);
      strBuilder.addStructField("filter", filter);
      List<Task> result = null;
      result = (List)this.invokeMethod(new MethodIdentifier(this.ifaceId, "list"), strBuilder, TasksDefinitions.__listInput, TasksDefinitions.__listOutput, Arrays.asList(new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.unauthorized;
         }
      }, new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.unauthenticated;
         }
      }), invocationConfig);
      return result;
   }

   public void list(String org, String filter, AsyncCallback<List<Task>> asyncCallback) {
      this.list(org, filter, asyncCallback, (InvocationConfig)null);
   }

   public void list(String org, String filter, AsyncCallback<List<Task>> asyncCallback, InvocationConfig invocationConfig) {
      StructValueBuilder strBuilder = new StructValueBuilder(TasksDefinitions.__listInput, this.converter);
      strBuilder.addStructField("org", org);
      strBuilder.addStructField("filter", filter);
      this.invokeMethodAsync(new MethodIdentifier(this.ifaceId, "list"), strBuilder, TasksDefinitions.__listInput, TasksDefinitions.__listOutput, Arrays.asList(new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.unauthorized;
         }
      }, new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.unauthenticated;
         }
      }), invocationConfig, asyncCallback);
   }

   public Task update(String org, String taskId, String action) {
      return this.update(org, taskId, action, (InvocationConfig)null);
   }

   public Task update(String org, String taskId, String action, InvocationConfig invocationConfig) {
      StructValueBuilder strBuilder = new StructValueBuilder(TasksDefinitions.__updateInput, this.converter);
      strBuilder.addStructField("org", org);
      strBuilder.addStructField("task_id", taskId);
      strBuilder.addStructField("action", action);
      Task result = null;
      result = (Task)this.invokeMethod(new MethodIdentifier(this.ifaceId, "update"), strBuilder, TasksDefinitions.__updateInput, TasksDefinitions.__updateOutput, Arrays.asList(new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.invalidRequest;
         }
      }, new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.unauthorized;
         }
      }, new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.notFound;
         }
      }, new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.unauthenticated;
         }
      }), invocationConfig);
      return result;
   }

   public void update(String org, String taskId, String action, AsyncCallback<Task> asyncCallback) {
      this.update(org, taskId, action, asyncCallback, (InvocationConfig)null);
   }

   public void update(String org, String taskId, String action, AsyncCallback<Task> asyncCallback, InvocationConfig invocationConfig) {
      StructValueBuilder strBuilder = new StructValueBuilder(TasksDefinitions.__updateInput, this.converter);
      strBuilder.addStructField("org", org);
      strBuilder.addStructField("task_id", taskId);
      strBuilder.addStructField("action", action);
      this.invokeMethodAsync(new MethodIdentifier(this.ifaceId, "update"), strBuilder, TasksDefinitions.__updateInput, TasksDefinitions.__updateOutput, Arrays.asList(new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.invalidRequest;
         }
      }, new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.unauthorized;
         }
      }, new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.notFound;
         }
      }, new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.unauthenticated;
         }
      }), invocationConfig, asyncCallback);
   }
}
