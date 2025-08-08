package com.vmware.appliance.health;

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
import java.util.Calendar;

public class SystemStub extends Stub implements System {
   public SystemStub(ApiProvider apiProvider, TypeConverter typeConverter, StubConfigurationBase config) {
      super(apiProvider, typeConverter, new InterfaceIdentifier("com.vmware.appliance.health.system"), config);
   }

   public SystemStub(ApiProvider apiProvider, StubConfigurationBase config) {
      this(apiProvider, (TypeConverter)null, config);
   }

   public Calendar lastcheck() {
      return this.lastcheck((InvocationConfig)null);
   }

   public Calendar lastcheck(InvocationConfig invocationConfig) {
      StructValueBuilder strBuilder = new StructValueBuilder(SystemDefinitions.__lastcheckInput, this.converter);
      Calendar result = null;
      result = (Calendar)this.invokeMethod(new MethodIdentifier(this.ifaceId, "lastcheck"), strBuilder, SystemDefinitions.__lastcheckInput, SystemDefinitions.__lastcheckOutput, Arrays.asList(new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.error;
         }
      }), invocationConfig);
      return result;
   }

   public void lastcheck(AsyncCallback<Calendar> asyncCallback) {
      this.lastcheck(asyncCallback, (InvocationConfig)null);
   }

   public void lastcheck(AsyncCallback<Calendar> asyncCallback, InvocationConfig invocationConfig) {
      StructValueBuilder strBuilder = new StructValueBuilder(SystemDefinitions.__lastcheckInput, this.converter);
      this.invokeMethodAsync(new MethodIdentifier(this.ifaceId, "lastcheck"), strBuilder, SystemDefinitions.__lastcheckInput, SystemDefinitions.__lastcheckOutput, Arrays.asList(new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.error;
         }
      }), invocationConfig, asyncCallback);
   }

   public SystemTypes.HealthLevel get() {
      return this.get((InvocationConfig)null);
   }

   public SystemTypes.HealthLevel get(InvocationConfig invocationConfig) {
      StructValueBuilder strBuilder = new StructValueBuilder(SystemDefinitions.__getInput, this.converter);
      SystemTypes.HealthLevel result = null;
      result = (SystemTypes.HealthLevel)this.invokeMethod(new MethodIdentifier(this.ifaceId, "get"), strBuilder, SystemDefinitions.__getInput, SystemDefinitions.__getOutput, Arrays.asList(new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.error;
         }
      }), invocationConfig);
      return result;
   }

   public void get(AsyncCallback<SystemTypes.HealthLevel> asyncCallback) {
      this.get(asyncCallback, (InvocationConfig)null);
   }

   public void get(AsyncCallback<SystemTypes.HealthLevel> asyncCallback, InvocationConfig invocationConfig) {
      StructValueBuilder strBuilder = new StructValueBuilder(SystemDefinitions.__getInput, this.converter);
      this.invokeMethodAsync(new MethodIdentifier(this.ifaceId, "get"), strBuilder, SystemDefinitions.__getInput, SystemDefinitions.__getOutput, Arrays.asList(new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.error;
         }
      }), invocationConfig, asyncCallback);
   }
}
