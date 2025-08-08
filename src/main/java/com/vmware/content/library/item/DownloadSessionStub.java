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

public class DownloadSessionStub extends Stub implements DownloadSession {
   public DownloadSessionStub(ApiProvider apiProvider, TypeConverter typeConverter, StubConfigurationBase config) {
      super(apiProvider, typeConverter, new InterfaceIdentifier("com.vmware.content.library.item.download_session"), config);
   }

   public DownloadSessionStub(ApiProvider apiProvider, StubConfigurationBase config) {
      this(apiProvider, (TypeConverter)null, config);
   }

   public String create(String clientToken, DownloadSessionModel createSpec) {
      return this.create(clientToken, createSpec, (InvocationConfig)null);
   }

   public String create(String clientToken, DownloadSessionModel createSpec, InvocationConfig invocationConfig) {
      StructValueBuilder strBuilder = new StructValueBuilder(DownloadSessionDefinitions.__createInput, this.converter);
      strBuilder.addStructField("client_token", clientToken);
      strBuilder.addStructField("create_spec", createSpec);
      String result = null;
      result = (String)this.invokeMethod(new MethodIdentifier(this.ifaceId, "create"), strBuilder, DownloadSessionDefinitions.__createInput, DownloadSessionDefinitions.__createOutput, Arrays.asList(new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.invalidArgument;
         }
      }, new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.notFound;
         }
      }), invocationConfig);
      return result;
   }

   public void create(String clientToken, DownloadSessionModel createSpec, AsyncCallback<String> asyncCallback) {
      this.create(clientToken, createSpec, asyncCallback, (InvocationConfig)null);
   }

   public void create(String clientToken, DownloadSessionModel createSpec, AsyncCallback<String> asyncCallback, InvocationConfig invocationConfig) {
      StructValueBuilder strBuilder = new StructValueBuilder(DownloadSessionDefinitions.__createInput, this.converter);
      strBuilder.addStructField("client_token", clientToken);
      strBuilder.addStructField("create_spec", createSpec);
      this.invokeMethodAsync(new MethodIdentifier(this.ifaceId, "create"), strBuilder, DownloadSessionDefinitions.__createInput, DownloadSessionDefinitions.__createOutput, Arrays.asList(new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.invalidArgument;
         }
      }, new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.notFound;
         }
      }), invocationConfig, asyncCallback);
   }

   public DownloadSessionModel get(String downloadSessionId) {
      return this.get(downloadSessionId, (InvocationConfig)null);
   }

   public DownloadSessionModel get(String downloadSessionId, InvocationConfig invocationConfig) {
      StructValueBuilder strBuilder = new StructValueBuilder(DownloadSessionDefinitions.__getInput, this.converter);
      strBuilder.addStructField("download_session_id", downloadSessionId);
      DownloadSessionModel result = null;
      result = (DownloadSessionModel)this.invokeMethod(new MethodIdentifier(this.ifaceId, "get"), strBuilder, DownloadSessionDefinitions.__getInput, DownloadSessionDefinitions.__getOutput, Arrays.asList(new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.notFound;
         }
      }), invocationConfig);
      return result;
   }

   public void get(String downloadSessionId, AsyncCallback<DownloadSessionModel> asyncCallback) {
      this.get(downloadSessionId, asyncCallback, (InvocationConfig)null);
   }

   public void get(String downloadSessionId, AsyncCallback<DownloadSessionModel> asyncCallback, InvocationConfig invocationConfig) {
      StructValueBuilder strBuilder = new StructValueBuilder(DownloadSessionDefinitions.__getInput, this.converter);
      strBuilder.addStructField("download_session_id", downloadSessionId);
      this.invokeMethodAsync(new MethodIdentifier(this.ifaceId, "get"), strBuilder, DownloadSessionDefinitions.__getInput, DownloadSessionDefinitions.__getOutput, Arrays.asList(new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.notFound;
         }
      }), invocationConfig, asyncCallback);
   }

   public List<String> list(String libraryItemId) {
      return this.list(libraryItemId, (InvocationConfig)null);
   }

   public List<String> list(String libraryItemId, InvocationConfig invocationConfig) {
      StructValueBuilder strBuilder = new StructValueBuilder(DownloadSessionDefinitions.__listInput, this.converter);
      strBuilder.addStructField("library_item_id", libraryItemId);
      List<String> result = null;
      result = (List)this.invokeMethod(new MethodIdentifier(this.ifaceId, "list"), strBuilder, DownloadSessionDefinitions.__listInput, DownloadSessionDefinitions.__listOutput, Arrays.asList(new TypeReference<StructType>() {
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
      StructValueBuilder strBuilder = new StructValueBuilder(DownloadSessionDefinitions.__listInput, this.converter);
      strBuilder.addStructField("library_item_id", libraryItemId);
      this.invokeMethodAsync(new MethodIdentifier(this.ifaceId, "list"), strBuilder, DownloadSessionDefinitions.__listInput, DownloadSessionDefinitions.__listOutput, Arrays.asList(new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.notFound;
         }
      }), invocationConfig, asyncCallback);
   }

   public void keepAlive(String downloadSessionId, Long progress) {
      this.keepAlive(downloadSessionId, progress, (InvocationConfig)null);
   }

   public void keepAlive(String downloadSessionId, Long progress, InvocationConfig invocationConfig) {
      StructValueBuilder strBuilder = new StructValueBuilder(DownloadSessionDefinitions.__keepAliveInput, this.converter);
      strBuilder.addStructField("download_session_id", downloadSessionId);
      strBuilder.addStructField("progress", progress);
      this.invokeMethod(new MethodIdentifier(this.ifaceId, "keep_alive"), strBuilder, DownloadSessionDefinitions.__keepAliveInput, DownloadSessionDefinitions.__keepAliveOutput, Arrays.asList(new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.notFound;
         }
      }, new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.notAllowedInCurrentState;
         }
      }), invocationConfig);
   }

   public void keepAlive(String downloadSessionId, Long progress, AsyncCallback<Void> asyncCallback) {
      this.keepAlive(downloadSessionId, progress, asyncCallback, (InvocationConfig)null);
   }

   public void keepAlive(String downloadSessionId, Long progress, AsyncCallback<Void> asyncCallback, InvocationConfig invocationConfig) {
      StructValueBuilder strBuilder = new StructValueBuilder(DownloadSessionDefinitions.__keepAliveInput, this.converter);
      strBuilder.addStructField("download_session_id", downloadSessionId);
      strBuilder.addStructField("progress", progress);
      this.invokeMethodAsync(new MethodIdentifier(this.ifaceId, "keep_alive"), strBuilder, DownloadSessionDefinitions.__keepAliveInput, DownloadSessionDefinitions.__keepAliveOutput, Arrays.asList(new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.notFound;
         }
      }, new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.notAllowedInCurrentState;
         }
      }), invocationConfig, asyncCallback);
   }

   public void cancel(String downloadSessionId) {
      this.cancel(downloadSessionId, (InvocationConfig)null);
   }

   public void cancel(String downloadSessionId, InvocationConfig invocationConfig) {
      StructValueBuilder strBuilder = new StructValueBuilder(DownloadSessionDefinitions.__cancelInput, this.converter);
      strBuilder.addStructField("download_session_id", downloadSessionId);
      this.invokeMethod(new MethodIdentifier(this.ifaceId, "cancel"), strBuilder, DownloadSessionDefinitions.__cancelInput, DownloadSessionDefinitions.__cancelOutput, Arrays.asList(new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.notFound;
         }
      }, new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.notAllowedInCurrentState;
         }
      }), invocationConfig);
   }

   public void cancel(String downloadSessionId, AsyncCallback<Void> asyncCallback) {
      this.cancel(downloadSessionId, asyncCallback, (InvocationConfig)null);
   }

   public void cancel(String downloadSessionId, AsyncCallback<Void> asyncCallback, InvocationConfig invocationConfig) {
      StructValueBuilder strBuilder = new StructValueBuilder(DownloadSessionDefinitions.__cancelInput, this.converter);
      strBuilder.addStructField("download_session_id", downloadSessionId);
      this.invokeMethodAsync(new MethodIdentifier(this.ifaceId, "cancel"), strBuilder, DownloadSessionDefinitions.__cancelInput, DownloadSessionDefinitions.__cancelOutput, Arrays.asList(new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.notFound;
         }
      }, new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.notAllowedInCurrentState;
         }
      }), invocationConfig, asyncCallback);
   }

   public void delete(String downloadSessionId) {
      this.delete(downloadSessionId, (InvocationConfig)null);
   }

   public void delete(String downloadSessionId, InvocationConfig invocationConfig) {
      StructValueBuilder strBuilder = new StructValueBuilder(DownloadSessionDefinitions.__deleteInput, this.converter);
      strBuilder.addStructField("download_session_id", downloadSessionId);
      this.invokeMethod(new MethodIdentifier(this.ifaceId, "delete"), strBuilder, DownloadSessionDefinitions.__deleteInput, DownloadSessionDefinitions.__deleteOutput, Arrays.asList(new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.notFound;
         }
      }), invocationConfig);
   }

   public void delete(String downloadSessionId, AsyncCallback<Void> asyncCallback) {
      this.delete(downloadSessionId, asyncCallback, (InvocationConfig)null);
   }

   public void delete(String downloadSessionId, AsyncCallback<Void> asyncCallback, InvocationConfig invocationConfig) {
      StructValueBuilder strBuilder = new StructValueBuilder(DownloadSessionDefinitions.__deleteInput, this.converter);
      strBuilder.addStructField("download_session_id", downloadSessionId);
      this.invokeMethodAsync(new MethodIdentifier(this.ifaceId, "delete"), strBuilder, DownloadSessionDefinitions.__deleteInput, DownloadSessionDefinitions.__deleteOutput, Arrays.asList(new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.notFound;
         }
      }), invocationConfig, asyncCallback);
   }

   public void fail(String downloadSessionId, String clientErrorMessage) {
      this.fail(downloadSessionId, clientErrorMessage, (InvocationConfig)null);
   }

   public void fail(String downloadSessionId, String clientErrorMessage, InvocationConfig invocationConfig) {
      StructValueBuilder strBuilder = new StructValueBuilder(DownloadSessionDefinitions.__failInput, this.converter);
      strBuilder.addStructField("download_session_id", downloadSessionId);
      strBuilder.addStructField("client_error_message", clientErrorMessage);
      this.invokeMethod(new MethodIdentifier(this.ifaceId, "fail"), strBuilder, DownloadSessionDefinitions.__failInput, DownloadSessionDefinitions.__failOutput, Arrays.asList(new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.notFound;
         }
      }, new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.notAllowedInCurrentState;
         }
      }), invocationConfig);
   }

   public void fail(String downloadSessionId, String clientErrorMessage, AsyncCallback<Void> asyncCallback) {
      this.fail(downloadSessionId, clientErrorMessage, asyncCallback, (InvocationConfig)null);
   }

   public void fail(String downloadSessionId, String clientErrorMessage, AsyncCallback<Void> asyncCallback, InvocationConfig invocationConfig) {
      StructValueBuilder strBuilder = new StructValueBuilder(DownloadSessionDefinitions.__failInput, this.converter);
      strBuilder.addStructField("download_session_id", downloadSessionId);
      strBuilder.addStructField("client_error_message", clientErrorMessage);
      this.invokeMethodAsync(new MethodIdentifier(this.ifaceId, "fail"), strBuilder, DownloadSessionDefinitions.__failInput, DownloadSessionDefinitions.__failOutput, Arrays.asList(new TypeReference<StructType>() {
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
