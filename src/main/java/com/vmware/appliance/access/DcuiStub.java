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

public class DcuiStub extends Stub implements Dcui {
   public DcuiStub(ApiProvider apiProvider, TypeConverter typeConverter, StubConfigurationBase config) {
      super(apiProvider, typeConverter, new InterfaceIdentifier("com.vmware.appliance.access.dcui"), config);
   }

   public DcuiStub(ApiProvider apiProvider, StubConfigurationBase config) {
      this(apiProvider, (TypeConverter)null, config);
   }

   public void set(boolean enabled) {
      this.set(enabled, (InvocationConfig)null);
   }

   public void set(boolean enabled, InvocationConfig invocationConfig) {
      StructValueBuilder strBuilder = new StructValueBuilder(DcuiDefinitions.__setInput, this.converter);
      strBuilder.addStructField("enabled", enabled);
      this.invokeMethod(new MethodIdentifier(this.ifaceId, "set"), strBuilder, DcuiDefinitions.__setInput, DcuiDefinitions.__setOutput, Arrays.asList(new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.error;
         }
      }), invocationConfig);
   }

   public void set(boolean enabled, AsyncCallback<Void> asyncCallback) {
      this.set(enabled, asyncCallback, (InvocationConfig)null);
   }

   public void set(boolean enabled, AsyncCallback<Void> asyncCallback, InvocationConfig invocationConfig) {
      StructValueBuilder strBuilder = new StructValueBuilder(DcuiDefinitions.__setInput, this.converter);
      strBuilder.addStructField("enabled", enabled);
      this.invokeMethodAsync(new MethodIdentifier(this.ifaceId, "set"), strBuilder, DcuiDefinitions.__setInput, DcuiDefinitions.__setOutput, Arrays.asList(new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.error;
         }
      }), invocationConfig, asyncCallback);
   }

   public boolean get() {
      return this.get((InvocationConfig)null);
   }

   public boolean get(InvocationConfig invocationConfig) {
      StructValueBuilder strBuilder = new StructValueBuilder(DcuiDefinitions.__getInput, this.converter);
      Boolean result = null;
      result = (Boolean)this.invokeMethod(new MethodIdentifier(this.ifaceId, "get"), strBuilder, DcuiDefinitions.__getInput, DcuiDefinitions.__getOutput, Arrays.asList(new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.error;
         }
      }), invocationConfig);
      return result;
   }

   public void get(AsyncCallback<Boolean> asyncCallback) {
      this.get(asyncCallback, (InvocationConfig)null);
   }

   public void get(AsyncCallback<Boolean> asyncCallback, InvocationConfig invocationConfig) {
      StructValueBuilder strBuilder = new StructValueBuilder(DcuiDefinitions.__getInput, this.converter);
      this.invokeMethodAsync(new MethodIdentifier(this.ifaceId, "get"), strBuilder, DcuiDefinitions.__getInput, DcuiDefinitions.__getOutput, Arrays.asList(new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.error;
         }
      }), invocationConfig, asyncCallback);
   }
}
