package com.vmware.appliance.update;

import com.vmware.appliance.Notifications;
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
import java.util.Map;

public class PendingStub extends Stub implements Pending {
   public PendingStub(ApiProvider apiProvider, TypeConverter typeConverter, StubConfigurationBase config) {
      super(apiProvider, typeConverter, new InterfaceIdentifier("com.vmware.appliance.update.pending"), config);
   }

   public PendingStub(ApiProvider apiProvider, StubConfigurationBase config) {
      this(apiProvider, (TypeConverter)null, config);
   }

   public List<Summary> list(PendingTypes.SourceType sourceType, String url) {
      return this.list(sourceType, url, (InvocationConfig)null);
   }

   public List<Summary> list(PendingTypes.SourceType sourceType, String url, InvocationConfig invocationConfig) {
      StructValueBuilder strBuilder = new StructValueBuilder(PendingDefinitions.__listInput, this.converter);
      strBuilder.addStructField("source_type", sourceType);
      strBuilder.addStructField("url", url);
      List<Summary> result = null;
      result = (List)this.invokeMethod(new MethodIdentifier(this.ifaceId, "list"), strBuilder, PendingDefinitions.__listInput, PendingDefinitions.__listOutput, Arrays.asList(new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.error;
         }
      }, new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.notFound;
         }
      }, new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.unauthenticated;
         }
      }, new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.unauthorized;
         }
      }), invocationConfig);
      return result;
   }

   public void list(PendingTypes.SourceType sourceType, String url, AsyncCallback<List<Summary>> asyncCallback) {
      this.list(sourceType, url, asyncCallback, (InvocationConfig)null);
   }

   public void list(PendingTypes.SourceType sourceType, String url, AsyncCallback<List<Summary>> asyncCallback, InvocationConfig invocationConfig) {
      StructValueBuilder strBuilder = new StructValueBuilder(PendingDefinitions.__listInput, this.converter);
      strBuilder.addStructField("source_type", sourceType);
      strBuilder.addStructField("url", url);
      this.invokeMethodAsync(new MethodIdentifier(this.ifaceId, "list"), strBuilder, PendingDefinitions.__listInput, PendingDefinitions.__listOutput, Arrays.asList(new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.error;
         }
      }, new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.notFound;
         }
      }, new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.unauthenticated;
         }
      }, new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.unauthorized;
         }
      }), invocationConfig, asyncCallback);
   }

   public PendingTypes.Info get(String version) {
      return this.get(version, (InvocationConfig)null);
   }

   public PendingTypes.Info get(String version, InvocationConfig invocationConfig) {
      StructValueBuilder strBuilder = new StructValueBuilder(PendingDefinitions.__getInput, this.converter);
      strBuilder.addStructField("version", version);
      PendingTypes.Info result = null;
      result = (PendingTypes.Info)this.invokeMethod(new MethodIdentifier(this.ifaceId, "get"), strBuilder, PendingDefinitions.__getInput, PendingDefinitions.__getOutput, Arrays.asList(new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.error;
         }
      }, new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.unauthenticated;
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
            return com.vmware.vapi.std.errors.StructDefinitions.alreadyInDesiredState;
         }
      }), invocationConfig);
      return result;
   }

   public void get(String version, AsyncCallback<PendingTypes.Info> asyncCallback) {
      this.get(version, asyncCallback, (InvocationConfig)null);
   }

   public void get(String version, AsyncCallback<PendingTypes.Info> asyncCallback, InvocationConfig invocationConfig) {
      StructValueBuilder strBuilder = new StructValueBuilder(PendingDefinitions.__getInput, this.converter);
      strBuilder.addStructField("version", version);
      this.invokeMethodAsync(new MethodIdentifier(this.ifaceId, "get"), strBuilder, PendingDefinitions.__getInput, PendingDefinitions.__getOutput, Arrays.asList(new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.error;
         }
      }, new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.unauthenticated;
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
            return com.vmware.vapi.std.errors.StructDefinitions.alreadyInDesiredState;
         }
      }), invocationConfig, asyncCallback);
   }

   public PendingTypes.PrecheckResult precheck(String version) {
      return this.precheck(version, (InvocationConfig)null);
   }

   public PendingTypes.PrecheckResult precheck(String version, InvocationConfig invocationConfig) {
      StructValueBuilder strBuilder = new StructValueBuilder(PendingDefinitions.__precheckInput, this.converter);
      strBuilder.addStructField("version", version);
      PendingTypes.PrecheckResult result = null;
      result = (PendingTypes.PrecheckResult)this.invokeMethod(new MethodIdentifier(this.ifaceId, "precheck"), strBuilder, PendingDefinitions.__precheckInput, PendingDefinitions.__precheckOutput, Arrays.asList(new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.error;
         }
      }, new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.unauthenticated;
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
            return com.vmware.vapi.std.errors.StructDefinitions.alreadyInDesiredState;
         }
      }, new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.notAllowedInCurrentState;
         }
      }), invocationConfig);
      return result;
   }

   public void precheck(String version, AsyncCallback<PendingTypes.PrecheckResult> asyncCallback) {
      this.precheck(version, asyncCallback, (InvocationConfig)null);
   }

   public void precheck(String version, AsyncCallback<PendingTypes.PrecheckResult> asyncCallback, InvocationConfig invocationConfig) {
      StructValueBuilder strBuilder = new StructValueBuilder(PendingDefinitions.__precheckInput, this.converter);
      strBuilder.addStructField("version", version);
      this.invokeMethodAsync(new MethodIdentifier(this.ifaceId, "precheck"), strBuilder, PendingDefinitions.__precheckInput, PendingDefinitions.__precheckOutput, Arrays.asList(new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.error;
         }
      }, new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.unauthenticated;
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
            return com.vmware.vapi.std.errors.StructDefinitions.alreadyInDesiredState;
         }
      }, new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.notAllowedInCurrentState;
         }
      }), invocationConfig, asyncCallback);
   }

   public void stage(String version) {
      this.stage(version, (InvocationConfig)null);
   }

   public void stage(String version, InvocationConfig invocationConfig) {
      StructValueBuilder strBuilder = new StructValueBuilder(PendingDefinitions.__stageInput, this.converter);
      strBuilder.addStructField("version", version);
      this.invokeMethod(new MethodIdentifier(this.ifaceId, "stage"), strBuilder, PendingDefinitions.__stageInput, PendingDefinitions.__stageOutput, Arrays.asList(new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.error;
         }
      }, new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.unauthenticated;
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
            return com.vmware.vapi.std.errors.StructDefinitions.alreadyInDesiredState;
         }
      }, new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.alreadyExists;
         }
      }, new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.notAllowedInCurrentState;
         }
      }), invocationConfig);
   }

   public void stage(String version, AsyncCallback<Void> asyncCallback) {
      this.stage(version, asyncCallback, (InvocationConfig)null);
   }

   public void stage(String version, AsyncCallback<Void> asyncCallback, InvocationConfig invocationConfig) {
      StructValueBuilder strBuilder = new StructValueBuilder(PendingDefinitions.__stageInput, this.converter);
      strBuilder.addStructField("version", version);
      this.invokeMethodAsync(new MethodIdentifier(this.ifaceId, "stage"), strBuilder, PendingDefinitions.__stageInput, PendingDefinitions.__stageOutput, Arrays.asList(new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.error;
         }
      }, new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.unauthenticated;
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
            return com.vmware.vapi.std.errors.StructDefinitions.alreadyInDesiredState;
         }
      }, new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.alreadyExists;
         }
      }, new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.notAllowedInCurrentState;
         }
      }), invocationConfig, asyncCallback);
   }

   public Notifications validate(String version, Map<String, String> userData) {
      return this.validate(version, userData, (InvocationConfig)null);
   }

   public Notifications validate(String version, Map<String, String> userData, InvocationConfig invocationConfig) {
      StructValueBuilder strBuilder = new StructValueBuilder(PendingDefinitions.__validateInput, this.converter);
      strBuilder.addStructField("version", version);
      strBuilder.addStructField("user_data", userData);
      Notifications result = null;
      result = (Notifications)this.invokeMethod(new MethodIdentifier(this.ifaceId, "validate"), strBuilder, PendingDefinitions.__validateInput, PendingDefinitions.__validateOutput, Arrays.asList(new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.error;
         }
      }, new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.unauthenticated;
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
            return com.vmware.vapi.std.errors.StructDefinitions.alreadyInDesiredState;
         }
      }, new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.notAllowedInCurrentState;
         }
      }), invocationConfig);
      return result;
   }

   public void validate(String version, Map<String, String> userData, AsyncCallback<Notifications> asyncCallback) {
      this.validate(version, userData, asyncCallback, (InvocationConfig)null);
   }

   public void validate(String version, Map<String, String> userData, AsyncCallback<Notifications> asyncCallback, InvocationConfig invocationConfig) {
      StructValueBuilder strBuilder = new StructValueBuilder(PendingDefinitions.__validateInput, this.converter);
      strBuilder.addStructField("version", version);
      strBuilder.addStructField("user_data", userData);
      this.invokeMethodAsync(new MethodIdentifier(this.ifaceId, "validate"), strBuilder, PendingDefinitions.__validateInput, PendingDefinitions.__validateOutput, Arrays.asList(new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.error;
         }
      }, new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.unauthenticated;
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
            return com.vmware.vapi.std.errors.StructDefinitions.alreadyInDesiredState;
         }
      }, new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.notAllowedInCurrentState;
         }
      }), invocationConfig, asyncCallback);
   }

   public void install(String version, Map<String, String> userData) {
      this.install(version, userData, (InvocationConfig)null);
   }

   public void install(String version, Map<String, String> userData, InvocationConfig invocationConfig) {
      StructValueBuilder strBuilder = new StructValueBuilder(PendingDefinitions.__installInput, this.converter);
      strBuilder.addStructField("version", version);
      strBuilder.addStructField("user_data", userData);
      this.invokeMethod(new MethodIdentifier(this.ifaceId, "install"), strBuilder, PendingDefinitions.__installInput, PendingDefinitions.__installOutput, Arrays.asList(new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.error;
         }
      }, new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.unauthenticated;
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
            return com.vmware.vapi.std.errors.StructDefinitions.alreadyInDesiredState;
         }
      }, new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.notAllowedInCurrentState;
         }
      }), invocationConfig);
   }

   public void install(String version, Map<String, String> userData, AsyncCallback<Void> asyncCallback) {
      this.install(version, userData, asyncCallback, (InvocationConfig)null);
   }

   public void install(String version, Map<String, String> userData, AsyncCallback<Void> asyncCallback, InvocationConfig invocationConfig) {
      StructValueBuilder strBuilder = new StructValueBuilder(PendingDefinitions.__installInput, this.converter);
      strBuilder.addStructField("version", version);
      strBuilder.addStructField("user_data", userData);
      this.invokeMethodAsync(new MethodIdentifier(this.ifaceId, "install"), strBuilder, PendingDefinitions.__installInput, PendingDefinitions.__installOutput, Arrays.asList(new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.error;
         }
      }, new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.unauthenticated;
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
            return com.vmware.vapi.std.errors.StructDefinitions.alreadyInDesiredState;
         }
      }, new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.notAllowedInCurrentState;
         }
      }), invocationConfig, asyncCallback);
   }

   public void stageAndInstall(String version, Map<String, String> userData) {
      this.stageAndInstall(version, userData, (InvocationConfig)null);
   }

   public void stageAndInstall(String version, Map<String, String> userData, InvocationConfig invocationConfig) {
      StructValueBuilder strBuilder = new StructValueBuilder(PendingDefinitions.__stageAndInstallInput, this.converter);
      strBuilder.addStructField("version", version);
      strBuilder.addStructField("user_data", userData);
      this.invokeMethod(new MethodIdentifier(this.ifaceId, "stage_and_install"), strBuilder, PendingDefinitions.__stageAndInstallInput, PendingDefinitions.__stageAndInstallOutput, Arrays.asList(new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.error;
         }
      }, new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.unauthenticated;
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
            return com.vmware.vapi.std.errors.StructDefinitions.alreadyInDesiredState;
         }
      }, new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.notAllowedInCurrentState;
         }
      }), invocationConfig);
   }

   public void stageAndInstall(String version, Map<String, String> userData, AsyncCallback<Void> asyncCallback) {
      this.stageAndInstall(version, userData, asyncCallback, (InvocationConfig)null);
   }

   public void stageAndInstall(String version, Map<String, String> userData, AsyncCallback<Void> asyncCallback, InvocationConfig invocationConfig) {
      StructValueBuilder strBuilder = new StructValueBuilder(PendingDefinitions.__stageAndInstallInput, this.converter);
      strBuilder.addStructField("version", version);
      strBuilder.addStructField("user_data", userData);
      this.invokeMethodAsync(new MethodIdentifier(this.ifaceId, "stage_and_install"), strBuilder, PendingDefinitions.__stageAndInstallInput, PendingDefinitions.__stageAndInstallOutput, Arrays.asList(new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.error;
         }
      }, new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.unauthenticated;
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
            return com.vmware.vapi.std.errors.StructDefinitions.alreadyInDesiredState;
         }
      }, new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.notAllowedInCurrentState;
         }
      }), invocationConfig, asyncCallback);
   }
}
