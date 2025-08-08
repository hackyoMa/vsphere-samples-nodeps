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

public class SoftwarepackagesStub extends Stub implements Softwarepackages {
   public SoftwarepackagesStub(ApiProvider apiProvider, TypeConverter typeConverter, StubConfigurationBase config) {
      super(apiProvider, typeConverter, new InterfaceIdentifier("com.vmware.appliance.health.softwarepackages"), config);
   }

   public SoftwarepackagesStub(ApiProvider apiProvider, StubConfigurationBase config) {
      this(apiProvider, (TypeConverter)null, config);
   }

   public SoftwarepackagesTypes.HealthLevel get() {
      return this.get((InvocationConfig)null);
   }

   public SoftwarepackagesTypes.HealthLevel get(InvocationConfig invocationConfig) {
      StructValueBuilder strBuilder = new StructValueBuilder(SoftwarepackagesDefinitions.__getInput, this.converter);
      SoftwarepackagesTypes.HealthLevel result = null;
      result = (SoftwarepackagesTypes.HealthLevel)this.invokeMethod(new MethodIdentifier(this.ifaceId, "get"), strBuilder, SoftwarepackagesDefinitions.__getInput, SoftwarepackagesDefinitions.__getOutput, Arrays.asList(new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.error;
         }
      }), invocationConfig);
      return result;
   }

   public void get(AsyncCallback<SoftwarepackagesTypes.HealthLevel> asyncCallback) {
      this.get(asyncCallback, (InvocationConfig)null);
   }

   public void get(AsyncCallback<SoftwarepackagesTypes.HealthLevel> asyncCallback, InvocationConfig invocationConfig) {
      StructValueBuilder strBuilder = new StructValueBuilder(SoftwarepackagesDefinitions.__getInput, this.converter);
      this.invokeMethodAsync(new MethodIdentifier(this.ifaceId, "get"), strBuilder, SoftwarepackagesDefinitions.__getInput, SoftwarepackagesDefinitions.__getOutput, Arrays.asList(new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.error;
         }
      }), invocationConfig, asyncCallback);
   }
}
