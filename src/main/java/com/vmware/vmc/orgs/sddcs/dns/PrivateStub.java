package com.vmware.vmc.orgs.sddcs.dns;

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
import com.vmware.vmc.model.Task;
import java.util.Arrays;

public class PrivateStub extends Stub implements Private {
   public PrivateStub(ApiProvider apiProvider, TypeConverter typeConverter, StubConfigurationBase config) {
      super(apiProvider, typeConverter, new InterfaceIdentifier("com.vmware.vmc.orgs.sddcs.dns.private"), config);
   }

   public PrivateStub(ApiProvider apiProvider, StubConfigurationBase config) {
      this(apiProvider, (TypeConverter)null, config);
   }

   public Task update(String org, String sddc) {
      return this.update(org, sddc, (InvocationConfig)null);
   }

   public Task update(String org, String sddc, InvocationConfig invocationConfig) {
      StructValueBuilder strBuilder = new StructValueBuilder(PrivateDefinitions.__updateInput, this.converter);
      strBuilder.addStructField("org", org);
      strBuilder.addStructField("sddc", sddc);
      Task result = null;
      result = (Task)this.invokeMethod(new MethodIdentifier(this.ifaceId, "update"), strBuilder, PrivateDefinitions.__updateInput, PrivateDefinitions.__updateOutput, Arrays.asList(new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.invalidRequest;
         }
      }, new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.unauthorized;
         }
      }, new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.unauthenticated;
         }
      }), invocationConfig);
      return result;
   }

   public void update(String org, String sddc, AsyncCallback<Task> asyncCallback) {
      this.update(org, sddc, asyncCallback, (InvocationConfig)null);
   }

   public void update(String org, String sddc, AsyncCallback<Task> asyncCallback, InvocationConfig invocationConfig) {
      StructValueBuilder strBuilder = new StructValueBuilder(PrivateDefinitions.__updateInput, this.converter);
      strBuilder.addStructField("org", org);
      strBuilder.addStructField("sddc", sddc);
      this.invokeMethodAsync(new MethodIdentifier(this.ifaceId, "update"), strBuilder, PrivateDefinitions.__updateInput, PrivateDefinitions.__updateOutput, Arrays.asList(new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.invalidRequest;
         }
      }, new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.unauthorized;
         }
      }, new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.unauthenticated;
         }
      }), invocationConfig, asyncCallback);
   }
}
