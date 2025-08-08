package com.vmware.appliance.access;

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

public class ShellStub extends Stub implements Shell {
   public ShellStub(ApiProvider apiProvider, TypeConverter typeConverter, StubConfigurationBase config) {
      super(apiProvider, typeConverter, new InterfaceIdentifier("com.vmware.appliance.access.shell"), config);
   }

   public ShellStub(ApiProvider apiProvider, StubConfigurationBase config) {
      this(apiProvider, (TypeConverter)null, config);
   }

   public void set(ShellTypes.ShellConfig config) {
      this.set(config, (InvocationConfig)null);
   }

   public void set(ShellTypes.ShellConfig config, InvocationConfig invocationConfig) {
      StructValueBuilder strBuilder = new StructValueBuilder(ShellDefinitions.__setInput, this.converter);
      strBuilder.addStructField("config", config);
      this.invokeMethod(new MethodIdentifier(this.ifaceId, "set"), strBuilder, ShellDefinitions.__setInput, ShellDefinitions.__setOutput, Arrays.asList(new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.error;
         }
      }), invocationConfig);
   }

   public void set(ShellTypes.ShellConfig config, AsyncCallback<Void> asyncCallback) {
      this.set(config, asyncCallback, (InvocationConfig)null);
   }

   public void set(ShellTypes.ShellConfig config, AsyncCallback<Void> asyncCallback, InvocationConfig invocationConfig) {
      StructValueBuilder strBuilder = new StructValueBuilder(ShellDefinitions.__setInput, this.converter);
      strBuilder.addStructField("config", config);
      this.invokeMethodAsync(new MethodIdentifier(this.ifaceId, "set"), strBuilder, ShellDefinitions.__setInput, ShellDefinitions.__setOutput, Arrays.asList(new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.error;
         }
      }), invocationConfig, asyncCallback);
   }

   public ShellTypes.ShellConfig get() {
      return this.get((InvocationConfig)null);
   }

   public ShellTypes.ShellConfig get(InvocationConfig invocationConfig) {
      StructValueBuilder strBuilder = new StructValueBuilder(ShellDefinitions.__getInput, this.converter);
      ShellTypes.ShellConfig result = null;
      result = (ShellTypes.ShellConfig)this.invokeMethod(new MethodIdentifier(this.ifaceId, "get"), strBuilder, ShellDefinitions.__getInput, ShellDefinitions.__getOutput, Arrays.asList(new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.error;
         }
      }), invocationConfig);
      return result;
   }

   public void get(AsyncCallback<ShellTypes.ShellConfig> asyncCallback) {
      this.get(asyncCallback, (InvocationConfig)null);
   }

   public void get(AsyncCallback<ShellTypes.ShellConfig> asyncCallback, InvocationConfig invocationConfig) {
      StructValueBuilder strBuilder = new StructValueBuilder(ShellDefinitions.__getInput, this.converter);
      this.invokeMethodAsync(new MethodIdentifier(this.ifaceId, "get"), strBuilder, ShellDefinitions.__getInput, ShellDefinitions.__getOutput, Arrays.asList(new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.error;
         }
      }), invocationConfig, asyncCallback);
   }
}
