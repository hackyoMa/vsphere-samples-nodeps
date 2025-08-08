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

public class ShutdownStub extends Stub implements Shutdown {
   public ShutdownStub(ApiProvider apiProvider, TypeConverter typeConverter, StubConfigurationBase config) {
      super(apiProvider, typeConverter, new InterfaceIdentifier("com.vmware.appliance.shutdown"), config);
   }

   public ShutdownStub(ApiProvider apiProvider, StubConfigurationBase config) {
      this(apiProvider, (TypeConverter)null, config);
   }

   public void cancel() {
      this.cancel((InvocationConfig)null);
   }

   public void cancel(InvocationConfig invocationConfig) {
      StructValueBuilder strBuilder = new StructValueBuilder(ShutdownDefinitions.__cancelInput, this.converter);
      this.invokeMethod(new MethodIdentifier(this.ifaceId, "cancel"), strBuilder, ShutdownDefinitions.__cancelInput, ShutdownDefinitions.__cancelOutput, Arrays.asList(new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.error;
         }
      }), invocationConfig);
   }

   public void cancel(AsyncCallback<Void> asyncCallback) {
      this.cancel(asyncCallback, (InvocationConfig)null);
   }

   public void cancel(AsyncCallback<Void> asyncCallback, InvocationConfig invocationConfig) {
      StructValueBuilder strBuilder = new StructValueBuilder(ShutdownDefinitions.__cancelInput, this.converter);
      this.invokeMethodAsync(new MethodIdentifier(this.ifaceId, "cancel"), strBuilder, ShutdownDefinitions.__cancelInput, ShutdownDefinitions.__cancelOutput, Arrays.asList(new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.error;
         }
      }), invocationConfig, asyncCallback);
   }

   public void poweroff(long delay, String reason) {
      this.poweroff(delay, reason, (InvocationConfig)null);
   }

   public void poweroff(long delay, String reason, InvocationConfig invocationConfig) {
      StructValueBuilder strBuilder = new StructValueBuilder(ShutdownDefinitions.__poweroffInput, this.converter);
      strBuilder.addStructField("delay", delay);
      strBuilder.addStructField("reason", reason);
      this.invokeMethod(new MethodIdentifier(this.ifaceId, "poweroff"), strBuilder, ShutdownDefinitions.__poweroffInput, ShutdownDefinitions.__poweroffOutput, Arrays.asList(new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.error;
         }
      }), invocationConfig);
   }

   public void poweroff(long delay, String reason, AsyncCallback<Void> asyncCallback) {
      this.poweroff(delay, reason, asyncCallback, (InvocationConfig)null);
   }

   public void poweroff(long delay, String reason, AsyncCallback<Void> asyncCallback, InvocationConfig invocationConfig) {
      StructValueBuilder strBuilder = new StructValueBuilder(ShutdownDefinitions.__poweroffInput, this.converter);
      strBuilder.addStructField("delay", delay);
      strBuilder.addStructField("reason", reason);
      this.invokeMethodAsync(new MethodIdentifier(this.ifaceId, "poweroff"), strBuilder, ShutdownDefinitions.__poweroffInput, ShutdownDefinitions.__poweroffOutput, Arrays.asList(new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.error;
         }
      }), invocationConfig, asyncCallback);
   }

   public void reboot(long delay, String reason) {
      this.reboot(delay, reason, (InvocationConfig)null);
   }

   public void reboot(long delay, String reason, InvocationConfig invocationConfig) {
      StructValueBuilder strBuilder = new StructValueBuilder(ShutdownDefinitions.__rebootInput, this.converter);
      strBuilder.addStructField("delay", delay);
      strBuilder.addStructField("reason", reason);
      this.invokeMethod(new MethodIdentifier(this.ifaceId, "reboot"), strBuilder, ShutdownDefinitions.__rebootInput, ShutdownDefinitions.__rebootOutput, Arrays.asList(new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.error;
         }
      }), invocationConfig);
   }

   public void reboot(long delay, String reason, AsyncCallback<Void> asyncCallback) {
      this.reboot(delay, reason, asyncCallback, (InvocationConfig)null);
   }

   public void reboot(long delay, String reason, AsyncCallback<Void> asyncCallback, InvocationConfig invocationConfig) {
      StructValueBuilder strBuilder = new StructValueBuilder(ShutdownDefinitions.__rebootInput, this.converter);
      strBuilder.addStructField("delay", delay);
      strBuilder.addStructField("reason", reason);
      this.invokeMethodAsync(new MethodIdentifier(this.ifaceId, "reboot"), strBuilder, ShutdownDefinitions.__rebootInput, ShutdownDefinitions.__rebootOutput, Arrays.asList(new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.error;
         }
      }), invocationConfig, asyncCallback);
   }

   public ShutdownTypes.ShutdownConfig get() {
      return this.get((InvocationConfig)null);
   }

   public ShutdownTypes.ShutdownConfig get(InvocationConfig invocationConfig) {
      StructValueBuilder strBuilder = new StructValueBuilder(ShutdownDefinitions.__getInput, this.converter);
      ShutdownTypes.ShutdownConfig result = null;
      result = (ShutdownTypes.ShutdownConfig)this.invokeMethod(new MethodIdentifier(this.ifaceId, "get"), strBuilder, ShutdownDefinitions.__getInput, ShutdownDefinitions.__getOutput, Arrays.asList(new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.error;
         }
      }), invocationConfig);
      return result;
   }

   public void get(AsyncCallback<ShutdownTypes.ShutdownConfig> asyncCallback) {
      this.get(asyncCallback, (InvocationConfig)null);
   }

   public void get(AsyncCallback<ShutdownTypes.ShutdownConfig> asyncCallback, InvocationConfig invocationConfig) {
      StructValueBuilder strBuilder = new StructValueBuilder(ShutdownDefinitions.__getInput, this.converter);
      this.invokeMethodAsync(new MethodIdentifier(this.ifaceId, "get"), strBuilder, ShutdownDefinitions.__getInput, ShutdownDefinitions.__getOutput, Arrays.asList(new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.error;
         }
      }), invocationConfig, asyncCallback);
   }
}
