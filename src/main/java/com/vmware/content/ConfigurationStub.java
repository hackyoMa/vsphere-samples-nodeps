package com.vmware.content;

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
import java.util.Collection;

public class ConfigurationStub extends Stub implements Configuration {
   public ConfigurationStub(ApiProvider apiProvider, TypeConverter typeConverter, StubConfigurationBase config) {
      super(apiProvider, typeConverter, new InterfaceIdentifier("com.vmware.content.configuration"), config);
   }

   public ConfigurationStub(ApiProvider apiProvider, StubConfigurationBase config) {
      this(apiProvider, (TypeConverter)null, config);
   }

   public void update(ConfigurationModel model) {
      this.update(model, (InvocationConfig)null);
   }

   public void update(ConfigurationModel model, InvocationConfig invocationConfig) {
      StructValueBuilder strBuilder = new StructValueBuilder(ConfigurationDefinitions.__updateInput, this.converter);
      strBuilder.addStructField("model", model);
      this.invokeMethod(new MethodIdentifier(this.ifaceId, "update"), strBuilder, ConfigurationDefinitions.__updateInput, ConfigurationDefinitions.__updateOutput, Arrays.asList(new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.invalidArgument;
         }
      }), invocationConfig);
   }

   public void update(ConfigurationModel model, AsyncCallback<Void> asyncCallback) {
      this.update(model, asyncCallback, (InvocationConfig)null);
   }

   public void update(ConfigurationModel model, AsyncCallback<Void> asyncCallback, InvocationConfig invocationConfig) {
      StructValueBuilder strBuilder = new StructValueBuilder(ConfigurationDefinitions.__updateInput, this.converter);
      strBuilder.addStructField("model", model);
      this.invokeMethodAsync(new MethodIdentifier(this.ifaceId, "update"), strBuilder, ConfigurationDefinitions.__updateInput, ConfigurationDefinitions.__updateOutput, Arrays.asList(new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.invalidArgument;
         }
      }), invocationConfig, asyncCallback);
   }

   public ConfigurationModel get() {
      return this.get((InvocationConfig)null);
   }

   public ConfigurationModel get(InvocationConfig invocationConfig) {
      StructValueBuilder strBuilder = new StructValueBuilder(ConfigurationDefinitions.__getInput, this.converter);
      ConfigurationModel result = null;
      result = (ConfigurationModel)this.invokeMethod(new MethodIdentifier(this.ifaceId, "get"), strBuilder, ConfigurationDefinitions.__getInput, ConfigurationDefinitions.__getOutput, (Collection)null, invocationConfig);
      return result;
   }

   public void get(AsyncCallback<ConfigurationModel> asyncCallback) {
      this.get(asyncCallback, (InvocationConfig)null);
   }

   public void get(AsyncCallback<ConfigurationModel> asyncCallback, InvocationConfig invocationConfig) {
      StructValueBuilder strBuilder = new StructValueBuilder(ConfigurationDefinitions.__getInput, this.converter);
      this.invokeMethodAsync(new MethodIdentifier(this.ifaceId, "get"), strBuilder, ConfigurationDefinitions.__getInput, ConfigurationDefinitions.__getOutput, (Collection)null, invocationConfig, asyncCallback);
   }
}
