package com.vmware.content.library.item.updatesession;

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
      super(apiProvider, typeConverter, new InterfaceIdentifier("com.vmware.content.library.item.updatesession.file"), config);
   }

   public FileStub(ApiProvider apiProvider, StubConfigurationBase config) {
      this(apiProvider, (TypeConverter)null, config);
   }

   public FileTypes.ValidationResult validate(String updateSessionId) {
      return this.validate(updateSessionId, (InvocationConfig)null);
   }

   public FileTypes.ValidationResult validate(String updateSessionId, InvocationConfig invocationConfig) {
      StructValueBuilder strBuilder = new StructValueBuilder(FileDefinitions.__validateInput, this.converter);
      strBuilder.addStructField("update_session_id", updateSessionId);
      FileTypes.ValidationResult result = null;
      result = (FileTypes.ValidationResult)this.invokeMethod(new MethodIdentifier(this.ifaceId, "validate"), strBuilder, FileDefinitions.__validateInput, FileDefinitions.__validateOutput, Arrays.asList(new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.notFound;
         }
      }, new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.notAllowedInCurrentState;
         }
      }), invocationConfig);
      return result;
   }

   public void validate(String updateSessionId, AsyncCallback<FileTypes.ValidationResult> asyncCallback) {
      this.validate(updateSessionId, asyncCallback, (InvocationConfig)null);
   }

   public void validate(String updateSessionId, AsyncCallback<FileTypes.ValidationResult> asyncCallback, InvocationConfig invocationConfig) {
      StructValueBuilder strBuilder = new StructValueBuilder(FileDefinitions.__validateInput, this.converter);
      strBuilder.addStructField("update_session_id", updateSessionId);
      this.invokeMethodAsync(new MethodIdentifier(this.ifaceId, "validate"), strBuilder, FileDefinitions.__validateInput, FileDefinitions.__validateOutput, Arrays.asList(new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.notFound;
         }
      }, new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.notAllowedInCurrentState;
         }
      }), invocationConfig, asyncCallback);
   }

   public FileTypes.Info add(String updateSessionId, FileTypes.AddSpec fileSpec) {
      return this.add(updateSessionId, fileSpec, (InvocationConfig)null);
   }

   public FileTypes.Info add(String updateSessionId, FileTypes.AddSpec fileSpec, InvocationConfig invocationConfig) {
      StructValueBuilder strBuilder = new StructValueBuilder(FileDefinitions.__addInput, this.converter);
      strBuilder.addStructField("update_session_id", updateSessionId);
      strBuilder.addStructField("file_spec", fileSpec);
      FileTypes.Info result = null;
      result = (FileTypes.Info)this.invokeMethod(new MethodIdentifier(this.ifaceId, "add"), strBuilder, FileDefinitions.__addInput, FileDefinitions.__addOutput, Arrays.asList(new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.invalidArgument;
         }
      }, new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.notFound;
         }
      }, new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.unauthorized;
         }
      }, new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.notAllowedInCurrentState;
         }
      }), invocationConfig);
      return result;
   }

   public void add(String updateSessionId, FileTypes.AddSpec fileSpec, AsyncCallback<FileTypes.Info> asyncCallback) {
      this.add(updateSessionId, fileSpec, asyncCallback, (InvocationConfig)null);
   }

   public void add(String updateSessionId, FileTypes.AddSpec fileSpec, AsyncCallback<FileTypes.Info> asyncCallback, InvocationConfig invocationConfig) {
      StructValueBuilder strBuilder = new StructValueBuilder(FileDefinitions.__addInput, this.converter);
      strBuilder.addStructField("update_session_id", updateSessionId);
      strBuilder.addStructField("file_spec", fileSpec);
      this.invokeMethodAsync(new MethodIdentifier(this.ifaceId, "add"), strBuilder, FileDefinitions.__addInput, FileDefinitions.__addOutput, Arrays.asList(new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.invalidArgument;
         }
      }, new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.notFound;
         }
      }, new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.unauthorized;
         }
      }, new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.notAllowedInCurrentState;
         }
      }), invocationConfig, asyncCallback);
   }

   public void remove(String updateSessionId, String fileName) {
      this.remove(updateSessionId, fileName, (InvocationConfig)null);
   }

   public void remove(String updateSessionId, String fileName, InvocationConfig invocationConfig) {
      StructValueBuilder strBuilder = new StructValueBuilder(FileDefinitions.__removeInput, this.converter);
      strBuilder.addStructField("update_session_id", updateSessionId);
      strBuilder.addStructField("file_name", fileName);
      this.invokeMethod(new MethodIdentifier(this.ifaceId, "remove"), strBuilder, FileDefinitions.__removeInput, FileDefinitions.__removeOutput, Arrays.asList(new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.notFound;
         }
      }, new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.invalidArgument;
         }
      }), invocationConfig);
   }

   public void remove(String updateSessionId, String fileName, AsyncCallback<Void> asyncCallback) {
      this.remove(updateSessionId, fileName, asyncCallback, (InvocationConfig)null);
   }

   public void remove(String updateSessionId, String fileName, AsyncCallback<Void> asyncCallback, InvocationConfig invocationConfig) {
      StructValueBuilder strBuilder = new StructValueBuilder(FileDefinitions.__removeInput, this.converter);
      strBuilder.addStructField("update_session_id", updateSessionId);
      strBuilder.addStructField("file_name", fileName);
      this.invokeMethodAsync(new MethodIdentifier(this.ifaceId, "remove"), strBuilder, FileDefinitions.__removeInput, FileDefinitions.__removeOutput, Arrays.asList(new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.notFound;
         }
      }, new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.invalidArgument;
         }
      }), invocationConfig, asyncCallback);
   }

   public List<FileTypes.Info> list(String updateSessionId) {
      return this.list(updateSessionId, (InvocationConfig)null);
   }

   public List<FileTypes.Info> list(String updateSessionId, InvocationConfig invocationConfig) {
      StructValueBuilder strBuilder = new StructValueBuilder(FileDefinitions.__listInput, this.converter);
      strBuilder.addStructField("update_session_id", updateSessionId);
      List<FileTypes.Info> result = null;
      result = (List)this.invokeMethod(new MethodIdentifier(this.ifaceId, "list"), strBuilder, FileDefinitions.__listInput, FileDefinitions.__listOutput, Arrays.asList(new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.notFound;
         }
      }), invocationConfig);
      return result;
   }

   public void list(String updateSessionId, AsyncCallback<List<FileTypes.Info>> asyncCallback) {
      this.list(updateSessionId, asyncCallback, (InvocationConfig)null);
   }

   public void list(String updateSessionId, AsyncCallback<List<FileTypes.Info>> asyncCallback, InvocationConfig invocationConfig) {
      StructValueBuilder strBuilder = new StructValueBuilder(FileDefinitions.__listInput, this.converter);
      strBuilder.addStructField("update_session_id", updateSessionId);
      this.invokeMethodAsync(new MethodIdentifier(this.ifaceId, "list"), strBuilder, FileDefinitions.__listInput, FileDefinitions.__listOutput, Arrays.asList(new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.notFound;
         }
      }), invocationConfig, asyncCallback);
   }

   public FileTypes.Info get(String updateSessionId, String fileName) {
      return this.get(updateSessionId, fileName, (InvocationConfig)null);
   }

   public FileTypes.Info get(String updateSessionId, String fileName, InvocationConfig invocationConfig) {
      StructValueBuilder strBuilder = new StructValueBuilder(FileDefinitions.__getInput, this.converter);
      strBuilder.addStructField("update_session_id", updateSessionId);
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

   public void get(String updateSessionId, String fileName, AsyncCallback<FileTypes.Info> asyncCallback) {
      this.get(updateSessionId, fileName, asyncCallback, (InvocationConfig)null);
   }

   public void get(String updateSessionId, String fileName, AsyncCallback<FileTypes.Info> asyncCallback, InvocationConfig invocationConfig) {
      StructValueBuilder strBuilder = new StructValueBuilder(FileDefinitions.__getInput, this.converter);
      strBuilder.addStructField("update_session_id", updateSessionId);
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
