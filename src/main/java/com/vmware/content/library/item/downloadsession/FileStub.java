package com.vmware.content.library.item.downloadsession;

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

public class FileStub extends Stub implements File {
   public FileStub(ApiProvider apiProvider, TypeConverter typeConverter, StubConfigurationBase config) {
      super(apiProvider, typeConverter, new InterfaceIdentifier("com.vmware.content.library.item.downloadsession.file"), config);
   }

   public FileStub(ApiProvider apiProvider, StubConfigurationBase config) {
      this(apiProvider, (TypeConverter)null, config);
   }

   public List<FileTypes.Info> list(String downloadSessionId) {
      return this.list(downloadSessionId, (InvocationConfig)null);
   }

   public List<FileTypes.Info> list(String downloadSessionId, InvocationConfig invocationConfig) {
      StructValueBuilder strBuilder = new StructValueBuilder(FileDefinitions.__listInput, this.converter);
      strBuilder.addStructField("download_session_id", downloadSessionId);
      List<FileTypes.Info> result = null;
      result = (List)this.invokeMethod(new MethodIdentifier(this.ifaceId, "list"), strBuilder, FileDefinitions.__listInput, FileDefinitions.__listOutput, Arrays.asList(new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.notFound;
         }
      }), invocationConfig);
      return result;
   }

   public void list(String downloadSessionId, AsyncCallback<List<FileTypes.Info>> asyncCallback) {
      this.list(downloadSessionId, asyncCallback, (InvocationConfig)null);
   }

   public void list(String downloadSessionId, AsyncCallback<List<FileTypes.Info>> asyncCallback, InvocationConfig invocationConfig) {
      StructValueBuilder strBuilder = new StructValueBuilder(FileDefinitions.__listInput, this.converter);
      strBuilder.addStructField("download_session_id", downloadSessionId);
      this.invokeMethodAsync(new MethodIdentifier(this.ifaceId, "list"), strBuilder, FileDefinitions.__listInput, FileDefinitions.__listOutput, Arrays.asList(new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.notFound;
         }
      }), invocationConfig, asyncCallback);
   }

   public FileTypes.Info prepare(String downloadSessionId, String fileName, FileTypes.EndpointType endpointType) {
      return this.prepare(downloadSessionId, fileName, endpointType, (InvocationConfig)null);
   }

   public FileTypes.Info prepare(String downloadSessionId, String fileName, FileTypes.EndpointType endpointType, InvocationConfig invocationConfig) {
      StructValueBuilder strBuilder = new StructValueBuilder(FileDefinitions.__prepareInput, this.converter);
      strBuilder.addStructField("download_session_id", downloadSessionId);
      strBuilder.addStructField("file_name", fileName);
      strBuilder.addStructField("endpoint_type", endpointType);
      FileTypes.Info result = null;
      result = (FileTypes.Info)this.invokeMethod(new MethodIdentifier(this.ifaceId, "prepare"), strBuilder, FileDefinitions.__prepareInput, FileDefinitions.__prepareOutput, Arrays.asList(new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.notFound;
         }
      }, new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.invalidArgument;
         }
      }, new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.unauthorized;
         }
      }), invocationConfig);
      return result;
   }

   public void prepare(String downloadSessionId, String fileName, FileTypes.EndpointType endpointType, AsyncCallback<FileTypes.Info> asyncCallback) {
      this.prepare(downloadSessionId, fileName, endpointType, asyncCallback, (InvocationConfig)null);
   }

   public void prepare(String downloadSessionId, String fileName, FileTypes.EndpointType endpointType, AsyncCallback<FileTypes.Info> asyncCallback, InvocationConfig invocationConfig) {
      StructValueBuilder strBuilder = new StructValueBuilder(FileDefinitions.__prepareInput, this.converter);
      strBuilder.addStructField("download_session_id", downloadSessionId);
      strBuilder.addStructField("file_name", fileName);
      strBuilder.addStructField("endpoint_type", endpointType);
      this.invokeMethodAsync(new MethodIdentifier(this.ifaceId, "prepare"), strBuilder, FileDefinitions.__prepareInput, FileDefinitions.__prepareOutput, Arrays.asList(new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.notFound;
         }
      }, new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.invalidArgument;
         }
      }, new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.unauthorized;
         }
      }), invocationConfig, asyncCallback);
   }

   public FileTypes.Info get(String downloadSessionId, String fileName) {
      return this.get(downloadSessionId, fileName, (InvocationConfig)null);
   }

   public FileTypes.Info get(String downloadSessionId, String fileName, InvocationConfig invocationConfig) {
      StructValueBuilder strBuilder = new StructValueBuilder(FileDefinitions.__getInput, this.converter);
      strBuilder.addStructField("download_session_id", downloadSessionId);
      strBuilder.addStructField("file_name", fileName);
      FileTypes.Info result = null;
      result = (FileTypes.Info)this.invokeMethod(new MethodIdentifier(this.ifaceId, "get"), strBuilder, FileDefinitions.__getInput, FileDefinitions.__getOutput, Arrays.asList(new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.notFound;
         }
      }, new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.invalidArgument;
         }
      }), invocationConfig);
      return result;
   }

   public void get(String downloadSessionId, String fileName, AsyncCallback<FileTypes.Info> asyncCallback) {
      this.get(downloadSessionId, fileName, asyncCallback, (InvocationConfig)null);
   }

   public void get(String downloadSessionId, String fileName, AsyncCallback<FileTypes.Info> asyncCallback, InvocationConfig invocationConfig) {
      StructValueBuilder strBuilder = new StructValueBuilder(FileDefinitions.__getInput, this.converter);
      strBuilder.addStructField("download_session_id", downloadSessionId);
      strBuilder.addStructField("file_name", fileName);
      this.invokeMethodAsync(new MethodIdentifier(this.ifaceId, "get"), strBuilder, FileDefinitions.__getInput, FileDefinitions.__getOutput, Arrays.asList(new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.notFound;
         }
      }, new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.invalidArgument;
         }
      }), invocationConfig, asyncCallback);
   }
}
