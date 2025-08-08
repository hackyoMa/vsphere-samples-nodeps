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

public class TimesyncStub extends Stub implements Timesync {
   public TimesyncStub(ApiProvider apiProvider, TypeConverter typeConverter, StubConfigurationBase config) {
      super(apiProvider, typeConverter, new InterfaceIdentifier("com.vmware.appliance.timesync"), config);
   }

   public TimesyncStub(ApiProvider apiProvider, StubConfigurationBase config) {
      this(apiProvider, (TypeConverter)null, config);
   }

   public void set(TimesyncTypes.TimeSyncMode mode) {
      this.set(mode, (InvocationConfig)null);
   }

   public void set(TimesyncTypes.TimeSyncMode mode, InvocationConfig invocationConfig) {
      StructValueBuilder strBuilder = new StructValueBuilder(TimesyncDefinitions.__setInput, this.converter);
      strBuilder.addStructField("mode", mode);
      this.invokeMethod(new MethodIdentifier(this.ifaceId, "set"), strBuilder, TimesyncDefinitions.__setInput, TimesyncDefinitions.__setOutput, Arrays.asList(new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.error;
         }
      }), invocationConfig);
   }

   public void set(TimesyncTypes.TimeSyncMode mode, AsyncCallback<Void> asyncCallback) {
      this.set(mode, asyncCallback, (InvocationConfig)null);
   }

   public void set(TimesyncTypes.TimeSyncMode mode, AsyncCallback<Void> asyncCallback, InvocationConfig invocationConfig) {
      StructValueBuilder strBuilder = new StructValueBuilder(TimesyncDefinitions.__setInput, this.converter);
      strBuilder.addStructField("mode", mode);
      this.invokeMethodAsync(new MethodIdentifier(this.ifaceId, "set"), strBuilder, TimesyncDefinitions.__setInput, TimesyncDefinitions.__setOutput, Arrays.asList(new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.error;
         }
      }), invocationConfig, asyncCallback);
   }

   public TimesyncTypes.TimeSyncMode get() {
      return this.get((InvocationConfig)null);
   }

   public TimesyncTypes.TimeSyncMode get(InvocationConfig invocationConfig) {
      StructValueBuilder strBuilder = new StructValueBuilder(TimesyncDefinitions.__getInput, this.converter);
      TimesyncTypes.TimeSyncMode result = null;
      result = (TimesyncTypes.TimeSyncMode)this.invokeMethod(new MethodIdentifier(this.ifaceId, "get"), strBuilder, TimesyncDefinitions.__getInput, TimesyncDefinitions.__getOutput, Arrays.asList(new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.error;
         }
      }), invocationConfig);
      return result;
   }

   public void get(AsyncCallback<TimesyncTypes.TimeSyncMode> asyncCallback) {
      this.get(asyncCallback, (InvocationConfig)null);
   }

   public void get(AsyncCallback<TimesyncTypes.TimeSyncMode> asyncCallback, InvocationConfig invocationConfig) {
      StructValueBuilder strBuilder = new StructValueBuilder(TimesyncDefinitions.__getInput, this.converter);
      this.invokeMethodAsync(new MethodIdentifier(this.ifaceId, "get"), strBuilder, TimesyncDefinitions.__getInput, TimesyncDefinitions.__getOutput, Arrays.asList(new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.error;
         }
      }), invocationConfig, asyncCallback);
   }
}
