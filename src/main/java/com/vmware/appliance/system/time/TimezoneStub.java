package com.vmware.appliance.system.time;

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

public class TimezoneStub extends Stub implements Timezone {
   public TimezoneStub(ApiProvider apiProvider, TypeConverter typeConverter, StubConfigurationBase config) {
      super(apiProvider, typeConverter, new InterfaceIdentifier("com.vmware.appliance.system.time.timezone"), config);
   }

   public TimezoneStub(ApiProvider apiProvider, StubConfigurationBase config) {
      this(apiProvider, (TypeConverter)null, config);
   }

   public void set(String name) {
      this.set(name, (InvocationConfig)null);
   }

   public void set(String name, InvocationConfig invocationConfig) {
      StructValueBuilder strBuilder = new StructValueBuilder(TimezoneDefinitions.__setInput, this.converter);
      strBuilder.addStructField("name", name);
      this.invokeMethod(new MethodIdentifier(this.ifaceId, "set"), strBuilder, TimezoneDefinitions.__setInput, TimezoneDefinitions.__setOutput, Arrays.asList(new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.invalidArgument;
         }
      }, new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.error;
         }
      }), invocationConfig);
   }

   public void set(String name, AsyncCallback<Void> asyncCallback) {
      this.set(name, asyncCallback, (InvocationConfig)null);
   }

   public void set(String name, AsyncCallback<Void> asyncCallback, InvocationConfig invocationConfig) {
      StructValueBuilder strBuilder = new StructValueBuilder(TimezoneDefinitions.__setInput, this.converter);
      strBuilder.addStructField("name", name);
      this.invokeMethodAsync(new MethodIdentifier(this.ifaceId, "set"), strBuilder, TimezoneDefinitions.__setInput, TimezoneDefinitions.__setOutput, Arrays.asList(new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.invalidArgument;
         }
      }, new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.error;
         }
      }), invocationConfig, asyncCallback);
   }

   public String get() {
      return this.get((InvocationConfig)null);
   }

   public String get(InvocationConfig invocationConfig) {
      StructValueBuilder strBuilder = new StructValueBuilder(TimezoneDefinitions.__getInput, this.converter);
      String result = null;
      result = (String)this.invokeMethod(new MethodIdentifier(this.ifaceId, "get"), strBuilder, TimezoneDefinitions.__getInput, TimezoneDefinitions.__getOutput, Arrays.asList(new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.error;
         }
      }), invocationConfig);
      return result;
   }

   public void get(AsyncCallback<String> asyncCallback) {
      this.get(asyncCallback, (InvocationConfig)null);
   }

   public void get(AsyncCallback<String> asyncCallback, InvocationConfig invocationConfig) {
      StructValueBuilder strBuilder = new StructValueBuilder(TimezoneDefinitions.__getInput, this.converter);
      this.invokeMethodAsync(new MethodIdentifier(this.ifaceId, "get"), strBuilder, TimezoneDefinitions.__getInput, TimezoneDefinitions.__getOutput, Arrays.asList(new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.error;
         }
      }), invocationConfig, asyncCallback);
   }
}
