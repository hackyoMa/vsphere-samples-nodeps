package com.vmware.appliance;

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

public class LocalAccountsStub extends Stub implements LocalAccounts {
   public LocalAccountsStub(ApiProvider apiProvider, TypeConverter typeConverter, StubConfigurationBase config) {
      super(apiProvider, typeConverter, new InterfaceIdentifier("com.vmware.appliance.local_accounts"), config);
   }

   public LocalAccountsStub(ApiProvider apiProvider, StubConfigurationBase config) {
      this(apiProvider, (TypeConverter)null, config);
   }

   public LocalAccountsTypes.Info get(String username) {
      return this.get(username, (InvocationConfig)null);
   }

   public LocalAccountsTypes.Info get(String username, InvocationConfig invocationConfig) {
      StructValueBuilder strBuilder = new StructValueBuilder(LocalAccountsDefinitions.__getInput, this.converter);
      strBuilder.addStructField("username", username);
      LocalAccountsTypes.Info result = null;
      result = (LocalAccountsTypes.Info)this.invokeMethod(new MethodIdentifier(this.ifaceId, "get"), strBuilder, LocalAccountsDefinitions.__getInput, LocalAccountsDefinitions.__getOutput, Arrays.asList(new TypeReference<StructType>() {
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

   public void get(String username, AsyncCallback<LocalAccountsTypes.Info> asyncCallback) {
      this.get(username, asyncCallback, (InvocationConfig)null);
   }

   public void get(String username, AsyncCallback<LocalAccountsTypes.Info> asyncCallback, InvocationConfig invocationConfig) {
      StructValueBuilder strBuilder = new StructValueBuilder(LocalAccountsDefinitions.__getInput, this.converter);
      strBuilder.addStructField("username", username);
      this.invokeMethodAsync(new MethodIdentifier(this.ifaceId, "get"), strBuilder, LocalAccountsDefinitions.__getInput, LocalAccountsDefinitions.__getOutput, Arrays.asList(new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.notFound;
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
      StructValueBuilder strBuilder = new StructValueBuilder(LocalAccountsDefinitions.__listInput, this.converter);
      List<String> result = null;
      result = (List)this.invokeMethod(new MethodIdentifier(this.ifaceId, "list"), strBuilder, LocalAccountsDefinitions.__listInput, LocalAccountsDefinitions.__listOutput, Arrays.asList(new TypeReference<StructType>() {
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
      StructValueBuilder strBuilder = new StructValueBuilder(LocalAccountsDefinitions.__listInput, this.converter);
      this.invokeMethodAsync(new MethodIdentifier(this.ifaceId, "list"), strBuilder, LocalAccountsDefinitions.__listInput, LocalAccountsDefinitions.__listOutput, Arrays.asList(new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.error;
         }
      }), invocationConfig, asyncCallback);
   }

   public void create(String username, LocalAccountsTypes.Config config) {
      this.create(username, config, (InvocationConfig)null);
   }

   public void create(String username, LocalAccountsTypes.Config config, InvocationConfig invocationConfig) {
      StructValueBuilder strBuilder = new StructValueBuilder(LocalAccountsDefinitions.__createInput, this.converter);
      strBuilder.addStructField("username", username);
      strBuilder.addStructField("config", config);
      this.invokeMethod(new MethodIdentifier(this.ifaceId, "create"), strBuilder, LocalAccountsDefinitions.__createInput, LocalAccountsDefinitions.__createOutput, Arrays.asList(new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.alreadyExists;
         }
      }, new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.invalidArgument;
         }
      }, new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.error;
         }
      }), invocationConfig);
   }

   public void create(String username, LocalAccountsTypes.Config config, AsyncCallback<Void> asyncCallback) {
      this.create(username, config, asyncCallback, (InvocationConfig)null);
   }

   public void create(String username, LocalAccountsTypes.Config config, AsyncCallback<Void> asyncCallback, InvocationConfig invocationConfig) {
      StructValueBuilder strBuilder = new StructValueBuilder(LocalAccountsDefinitions.__createInput, this.converter);
      strBuilder.addStructField("username", username);
      strBuilder.addStructField("config", config);
      this.invokeMethodAsync(new MethodIdentifier(this.ifaceId, "create"), strBuilder, LocalAccountsDefinitions.__createInput, LocalAccountsDefinitions.__createOutput, Arrays.asList(new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.alreadyExists;
         }
      }, new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.invalidArgument;
         }
      }, new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.error;
         }
      }), invocationConfig, asyncCallback);
   }

   public void set(String username, LocalAccountsTypes.Config config) {
      this.set(username, config, (InvocationConfig)null);
   }

   public void set(String username, LocalAccountsTypes.Config config, InvocationConfig invocationConfig) {
      StructValueBuilder strBuilder = new StructValueBuilder(LocalAccountsDefinitions.__setInput, this.converter);
      strBuilder.addStructField("username", username);
      strBuilder.addStructField("config", config);
      this.invokeMethod(new MethodIdentifier(this.ifaceId, "set"), strBuilder, LocalAccountsDefinitions.__setInput, LocalAccountsDefinitions.__setOutput, Arrays.asList(new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.notFound;
         }
      }, new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.error;
         }
      }), invocationConfig);
   }

   public void set(String username, LocalAccountsTypes.Config config, AsyncCallback<Void> asyncCallback) {
      this.set(username, config, asyncCallback, (InvocationConfig)null);
   }

   public void set(String username, LocalAccountsTypes.Config config, AsyncCallback<Void> asyncCallback, InvocationConfig invocationConfig) {
      StructValueBuilder strBuilder = new StructValueBuilder(LocalAccountsDefinitions.__setInput, this.converter);
      strBuilder.addStructField("username", username);
      strBuilder.addStructField("config", config);
      this.invokeMethodAsync(new MethodIdentifier(this.ifaceId, "set"), strBuilder, LocalAccountsDefinitions.__setInput, LocalAccountsDefinitions.__setOutput, Arrays.asList(new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.notFound;
         }
      }, new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.error;
         }
      }), invocationConfig, asyncCallback);
   }

   public void update(String username, LocalAccountsTypes.UpdateConfig config) {
      this.update(username, config, (InvocationConfig)null);
   }

   public void update(String username, LocalAccountsTypes.UpdateConfig config, InvocationConfig invocationConfig) {
      StructValueBuilder strBuilder = new StructValueBuilder(LocalAccountsDefinitions.__updateInput, this.converter);
      strBuilder.addStructField("username", username);
      strBuilder.addStructField("config", config);
      this.invokeMethod(new MethodIdentifier(this.ifaceId, "update"), strBuilder, LocalAccountsDefinitions.__updateInput, LocalAccountsDefinitions.__updateOutput, Arrays.asList(new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.notFound;
         }
      }, new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.error;
         }
      }), invocationConfig);
   }

   public void update(String username, LocalAccountsTypes.UpdateConfig config, AsyncCallback<Void> asyncCallback) {
      this.update(username, config, asyncCallback, (InvocationConfig)null);
   }

   public void update(String username, LocalAccountsTypes.UpdateConfig config, AsyncCallback<Void> asyncCallback, InvocationConfig invocationConfig) {
      StructValueBuilder strBuilder = new StructValueBuilder(LocalAccountsDefinitions.__updateInput, this.converter);
      strBuilder.addStructField("username", username);
      strBuilder.addStructField("config", config);
      this.invokeMethodAsync(new MethodIdentifier(this.ifaceId, "update"), strBuilder, LocalAccountsDefinitions.__updateInput, LocalAccountsDefinitions.__updateOutput, Arrays.asList(new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.notFound;
         }
      }, new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.error;
         }
      }), invocationConfig, asyncCallback);
   }

   public void delete(String username) {
      this.delete(username, (InvocationConfig)null);
   }

   public void delete(String username, InvocationConfig invocationConfig) {
      StructValueBuilder strBuilder = new StructValueBuilder(LocalAccountsDefinitions.__deleteInput, this.converter);
      strBuilder.addStructField("username", username);
      this.invokeMethod(new MethodIdentifier(this.ifaceId, "delete"), strBuilder, LocalAccountsDefinitions.__deleteInput, LocalAccountsDefinitions.__deleteOutput, Arrays.asList(new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.notFound;
         }
      }, new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.error;
         }
      }), invocationConfig);
   }

   public void delete(String username, AsyncCallback<Void> asyncCallback) {
      this.delete(username, asyncCallback, (InvocationConfig)null);
   }

   public void delete(String username, AsyncCallback<Void> asyncCallback, InvocationConfig invocationConfig) {
      StructValueBuilder strBuilder = new StructValueBuilder(LocalAccountsDefinitions.__deleteInput, this.converter);
      strBuilder.addStructField("username", username);
      this.invokeMethodAsync(new MethodIdentifier(this.ifaceId, "delete"), strBuilder, LocalAccountsDefinitions.__deleteInput, LocalAccountsDefinitions.__deleteOutput, Arrays.asList(new TypeReference<StructType>() {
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
