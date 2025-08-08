package com.vmware.appliance.recovery;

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

public class RestoreStub extends Stub implements Restore {
   public RestoreStub(ApiProvider apiProvider, TypeConverter typeConverter, StubConfigurationBase config) {
      super(apiProvider, typeConverter, new InterfaceIdentifier("com.vmware.appliance.recovery.restore"), config);
   }

   public RestoreStub(ApiProvider apiProvider, StubConfigurationBase config) {
      this(apiProvider, (TypeConverter)null, config);
   }

   public RestoreTypes.Metadata validate(RestoreTypes.RestoreRequest piece) {
      return this.validate(piece, (InvocationConfig)null);
   }

   public RestoreTypes.Metadata validate(RestoreTypes.RestoreRequest piece, InvocationConfig invocationConfig) {
      StructValueBuilder strBuilder = new StructValueBuilder(RestoreDefinitions.__validateInput, this.converter);
      strBuilder.addStructField("piece", piece);
      RestoreTypes.Metadata result = null;
      result = (RestoreTypes.Metadata)this.invokeMethod(new MethodIdentifier(this.ifaceId, "validate"), strBuilder, RestoreDefinitions.__validateInput, RestoreDefinitions.__validateOutput, Arrays.asList(new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.error;
         }
      }), invocationConfig);
      return result;
   }

   public void validate(RestoreTypes.RestoreRequest piece, AsyncCallback<RestoreTypes.Metadata> asyncCallback) {
      this.validate(piece, asyncCallback, (InvocationConfig)null);
   }

   public void validate(RestoreTypes.RestoreRequest piece, AsyncCallback<RestoreTypes.Metadata> asyncCallback, InvocationConfig invocationConfig) {
      StructValueBuilder strBuilder = new StructValueBuilder(RestoreDefinitions.__validateInput, this.converter);
      strBuilder.addStructField("piece", piece);
      this.invokeMethodAsync(new MethodIdentifier(this.ifaceId, "validate"), strBuilder, RestoreDefinitions.__validateInput, RestoreDefinitions.__validateOutput, Arrays.asList(new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.error;
         }
      }), invocationConfig, asyncCallback);
   }
}
