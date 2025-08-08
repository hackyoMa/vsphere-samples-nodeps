package com.vmware.content.library.item;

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

public class UpdateSessionStub extends Stub implements UpdateSession {
   public UpdateSessionStub(ApiProvider apiProvider, TypeConverter typeConverter, StubConfigurationBase config) {
      super(apiProvider, typeConverter, new InterfaceIdentifier("com.vmware.content.library.item.update_session"), config);
   }

   public UpdateSessionStub(ApiProvider apiProvider, StubConfigurationBase config) {
      this(apiProvider, (TypeConverter)null, config);
   }

   public String create(String clientToken, UpdateSessionModel createSpec) {
      return this.create(clientToken, createSpec, (InvocationConfig)null);
   }

   public String create(String clientToken, UpdateSessionModel createSpec, InvocationConfig invocationConfig) {
      StructValueBuilder strBuilder = new StructValueBuilder(UpdateSessionDefinitions.__createInput, this.converter);
      strBuilder.addStructField("client_token", clientToken);
      strBuilder.addStructField("create_spec", createSpec);
      String result = null;
      result = (String)this.invokeMethod(new MethodIdentifier(this.ifaceId, "create"), strBuilder, UpdateSessionDefinitions.__createInput, UpdateSessionDefinitions.__createOutput, Arrays.asList(new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.invalidArgument;
         }
      }, new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.invalidElementType;
         }
      }, new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.notFound;
         }
      }, new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.resourceBusy;
         }
      }), invocationConfig);
      return result;
   }

   public void create(String clientToken, UpdateSessionModel createSpec, AsyncCallback<String> asyncCallback) {
      this.create(clientToken, createSpec, asyncCallback, (InvocationConfig)null);
   }

   public void create(String clientToken, UpdateSessionModel createSpec, AsyncCallback<String> asyncCallback, InvocationConfig invocationConfig) {
      StructValueBuilder strBuilder = new StructValueBuilder(UpdateSessionDefinitions.__createInput, this.converter);
      strBuilder.addStructField("client_token", clientToken);
      strBuilder.addStructField("create_spec", createSpec);
      this.invokeMethodAsync(new MethodIdentifier(this.ifaceId, "create"), strBuilder, UpdateSessionDefinitions.__createInput, UpdateSessionDefinitions.__createOutput, Arrays.asList(new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.invalidArgument;
         }
      }, new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.invalidElementType;
         }
      }, new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.notFound;
         }
      }, new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.resourceBusy;
         }
      }), invocationConfig, asyncCallback);
   }

   public UpdateSessionModel get(String updateSessionId) {
      return this.get(updateSessionId, (InvocationConfig)null);
   }

   public UpdateSessionModel get(String updateSessionId, InvocationConfig invocationConfig) {
      StructValueBuilder strBuilder = new StructValueBuilder(UpdateSessionDefinitions.__getInput, this.converter);
      strBuilder.addStructField("update_session_id", updateSessionId);
      UpdateSessionModel result = null;
      result = (UpdateSessionModel)this.invokeMethod(new MethodIdentifier(this.ifaceId, "get"), strBuilder, UpdateSessionDefinitions.__getInput, UpdateSessionDefinitions.__getOutput, Arrays.asList(new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.notFound;
         }
      }), invocationConfig);
      return result;
   }

   public void get(String updateSessionId, AsyncCallback<UpdateSessionModel> asyncCallback) {
      this.get(updateSessionId, asyncCallback, (InvocationConfig)null);
   }

   public void get(String updateSessionId, AsyncCallback<UpdateSessionModel> asyncCallback, InvocationConfig invocationConfig) {
      StructValueBuilder strBuilder = new StructValueBuilder(UpdateSessionDefinitions.__getInput, this.converter);
      strBuilder.addStructField("update_session_id", updateSessionId);
      this.invokeMethodAsync(new MethodIdentifier(this.ifaceId, "get"), strBuilder, UpdateSessionDefinitions.__getInput, UpdateSessionDefinitions.__getOutput, Arrays.asList(new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.notFound;
         }
      }), invocationConfig, asyncCallback);
   }

   public List<String> list(String libraryItemId) {
      return this.list(libraryItemId, (InvocationConfig)null);
   }

   public List<String> list(String libraryItemId, InvocationConfig invocationConfig) {
      StructValueBuilder strBuilder = new StructValueBuilder(UpdateSessionDefinitions.__listInput, this.converter);
      strBuilder.addStructField("library_item_id", libraryItemId);
      List<String> result = null;
      result = (List)this.invokeMethod(new MethodIdentifier(this.ifaceId, "list"), strBuilder, UpdateSessionDefinitions.__listInput, UpdateSessionDefinitions.__listOutput, Arrays.asList(new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.notFound;
         }
      }), invocationConfig);
      return result;
   }

   public void list(String libraryItemId, AsyncCallback<List<String>> asyncCallback) {
      this.list(libraryItemId, asyncCallback, (InvocationConfig)null);
   }

   public void list(String libraryItemId, AsyncCallback<List<String>> asyncCallback, InvocationConfig invocationConfig) {
      StructValueBuilder strBuilder = new StructValueBuilder(UpdateSessionDefinitions.__listInput, this.converter);
      strBuilder.addStructField("library_item_id", libraryItemId);
      this.invokeMethodAsync(new MethodIdentifier(this.ifaceId, "list"), strBuilder, UpdateSessionDefinitions.__listInput, UpdateSessionDefinitions.__listOutput, Arrays.asList(new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.notFound;
         }
      }), invocationConfig, asyncCallback);
   }

   public void complete(String updateSessionId) {
      this.complete(updateSessionId, (InvocationConfig)null);
   }

   public void complete(String updateSessionId, InvocationConfig invocationConfig) {
      StructValueBuilder strBuilder = new StructValueBuilder(UpdateSessionDefinitions.__completeInput, this.converter);
      strBuilder.addStructField("update_session_id", updateSessionId);
      this.invokeMethod(new MethodIdentifier(this.ifaceId, "complete"), strBuilder, UpdateSessionDefinitions.__completeInput, UpdateSessionDefinitions.__completeOutput, Arrays.asList(new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.notFound;
         }
      }, new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.notAllowedInCurrentState;
         }
      }), invocationConfig);
   }

   public void complete(String updateSessionId, AsyncCallback<Void> asyncCallback) {
      this.complete(updateSessionId, asyncCallback, (InvocationConfig)null);
   }

   public void complete(String updateSessionId, AsyncCallback<Void> asyncCallback, InvocationConfig invocationConfig) {
      StructValueBuilder strBuilder = new StructValueBuilder(UpdateSessionDefinitions.__completeInput, this.converter);
      strBuilder.addStructField("update_session_id", updateSessionId);
      this.invokeMethodAsync(new MethodIdentifier(this.ifaceId, "complete"), strBuilder, UpdateSessionDefinitions.__completeInput, UpdateSessionDefinitions.__completeOutput, Arrays.asList(new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.notFound;
         }
      }, new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.notAllowedInCurrentState;
         }
      }), invocationConfig, asyncCallback);
   }

   public void keepAlive(String updateSessionId, Long clientProgress) {
      this.keepAlive(updateSessionId, clientProgress, (InvocationConfig)null);
   }

   public void keepAlive(String updateSessionId, Long clientProgress, InvocationConfig invocationConfig) {
      StructValueBuilder strBuilder = new StructValueBuilder(UpdateSessionDefinitions.__keepAliveInput, this.converter);
      strBuilder.addStructField("update_session_id", updateSessionId);
      strBuilder.addStructField("client_progress", clientProgress);
      this.invokeMethod(new MethodIdentifier(this.ifaceId, "keep_alive"), strBuilder, UpdateSessionDefinitions.__keepAliveInput, UpdateSessionDefinitions.__keepAliveOutput, Arrays.asList(new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.notFound;
         }
      }, new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.notAllowedInCurrentState;
         }
      }), invocationConfig);
   }

   public void keepAlive(String updateSessionId, Long clientProgress, AsyncCallback<Void> asyncCallback) {
      this.keepAlive(updateSessionId, clientProgress, asyncCallback, (InvocationConfig)null);
   }

   public void keepAlive(String updateSessionId, Long clientProgress, AsyncCallback<Void> asyncCallback, InvocationConfig invocationConfig) {
      StructValueBuilder strBuilder = new StructValueBuilder(UpdateSessionDefinitions.__keepAliveInput, this.converter);
      strBuilder.addStructField("update_session_id", updateSessionId);
      strBuilder.addStructField("client_progress", clientProgress);
      this.invokeMethodAsync(new MethodIdentifier(this.ifaceId, "keep_alive"), strBuilder, UpdateSessionDefinitions.__keepAliveInput, UpdateSessionDefinitions.__keepAliveOutput, Arrays.asList(new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.notFound;
         }
      }, new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.notAllowedInCurrentState;
         }
      }), invocationConfig, asyncCallback);
   }

   public void cancel(String updateSessionId) {
      this.cancel(updateSessionId, (InvocationConfig)null);
   }

   public void cancel(String updateSessionId, InvocationConfig invocationConfig) {
      StructValueBuilder strBuilder = new StructValueBuilder(UpdateSessionDefinitions.__cancelInput, this.converter);
      strBuilder.addStructField("update_session_id", updateSessionId);
      this.invokeMethod(new MethodIdentifier(this.ifaceId, "cancel"), strBuilder, UpdateSessionDefinitions.__cancelInput, UpdateSessionDefinitions.__cancelOutput, Arrays.asList(new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.notFound;
         }
      }, new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.notAllowedInCurrentState;
         }
      }), invocationConfig);
   }

   public void cancel(String updateSessionId, AsyncCallback<Void> asyncCallback) {
      this.cancel(updateSessionId, asyncCallback, (InvocationConfig)null);
   }

   public void cancel(String updateSessionId, AsyncCallback<Void> asyncCallback, InvocationConfig invocationConfig) {
      StructValueBuilder strBuilder = new StructValueBuilder(UpdateSessionDefinitions.__cancelInput, this.converter);
      strBuilder.addStructField("update_session_id", updateSessionId);
      this.invokeMethodAsync(new MethodIdentifier(this.ifaceId, "cancel"), strBuilder, UpdateSessionDefinitions.__cancelInput, UpdateSessionDefinitions.__cancelOutput, Arrays.asList(new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.notFound;
         }
      }, new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.notAllowedInCurrentState;
         }
      }), invocationConfig, asyncCallback);
   }

   public void fail(String updateSessionId, String clientErrorMessage) {
      this.fail(updateSessionId, clientErrorMessage, (InvocationConfig)null);
   }

   public void fail(String updateSessionId, String clientErrorMessage, InvocationConfig invocationConfig) {
      StructValueBuilder strBuilder = new StructValueBuilder(UpdateSessionDefinitions.__failInput, this.converter);
      strBuilder.addStructField("update_session_id", updateSessionId);
      strBuilder.addStructField("client_error_message", clientErrorMessage);
      this.invokeMethod(new MethodIdentifier(this.ifaceId, "fail"), strBuilder, UpdateSessionDefinitions.__failInput, UpdateSessionDefinitions.__failOutput, Arrays.asList(new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.notFound;
         }
      }, new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.notAllowedInCurrentState;
         }
      }), invocationConfig);
   }

   public void fail(String updateSessionId, String clientErrorMessage, AsyncCallback<Void> asyncCallback) {
      this.fail(updateSessionId, clientErrorMessage, asyncCallback, (InvocationConfig)null);
   }

   public void fail(String updateSessionId, String clientErrorMessage, AsyncCallback<Void> asyncCallback, InvocationConfig invocationConfig) {
      StructValueBuilder strBuilder = new StructValueBuilder(UpdateSessionDefinitions.__failInput, this.converter);
      strBuilder.addStructField("update_session_id", updateSessionId);
      strBuilder.addStructField("client_error_message", clientErrorMessage);
      this.invokeMethodAsync(new MethodIdentifier(this.ifaceId, "fail"), strBuilder, UpdateSessionDefinitions.__failInput, UpdateSessionDefinitions.__failOutput, Arrays.asList(new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.notFound;
         }
      }, new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.notAllowedInCurrentState;
         }
      }), invocationConfig, asyncCallback);
   }

   public void delete(String updateSessionId) {
      this.delete(updateSessionId, (InvocationConfig)null);
   }

   public void delete(String updateSessionId, InvocationConfig invocationConfig) {
      StructValueBuilder strBuilder = new StructValueBuilder(UpdateSessionDefinitions.__deleteInput, this.converter);
      strBuilder.addStructField("update_session_id", updateSessionId);
      this.invokeMethod(new MethodIdentifier(this.ifaceId, "delete"), strBuilder, UpdateSessionDefinitions.__deleteInput, UpdateSessionDefinitions.__deleteOutput, Arrays.asList(new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.notFound;
         }
      }, new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.notAllowedInCurrentState;
         }
      }), invocationConfig);
   }

   public void delete(String updateSessionId, AsyncCallback<Void> asyncCallback) {
      this.delete(updateSessionId, asyncCallback, (InvocationConfig)null);
   }

   public void delete(String updateSessionId, AsyncCallback<Void> asyncCallback, InvocationConfig invocationConfig) {
      StructValueBuilder strBuilder = new StructValueBuilder(UpdateSessionDefinitions.__deleteInput, this.converter);
      strBuilder.addStructField("update_session_id", updateSessionId);
      this.invokeMethodAsync(new MethodIdentifier(this.ifaceId, "delete"), strBuilder, UpdateSessionDefinitions.__deleteInput, UpdateSessionDefinitions.__deleteOutput, Arrays.asList(new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.notFound;
         }
      }, new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.notAllowedInCurrentState;
         }
      }), invocationConfig, asyncCallback);
   }
}
