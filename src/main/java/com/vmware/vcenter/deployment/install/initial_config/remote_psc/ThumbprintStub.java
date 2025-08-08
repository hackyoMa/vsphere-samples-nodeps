package com.vmware.vcenter.deployment.install.initial_config.remote_psc;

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

public class ThumbprintStub extends Stub implements Thumbprint {
   public ThumbprintStub(ApiProvider apiProvider, TypeConverter typeConverter, StubConfigurationBase config) {
      super(apiProvider, typeConverter, new InterfaceIdentifier("com.vmware.vcenter.deployment.install.initial_config.remote_psc.thumbprint"), config);
   }

   public ThumbprintStub(ApiProvider apiProvider, StubConfigurationBase config) {
      this(apiProvider, (TypeConverter)null, config);
   }

   public String get(ThumbprintTypes.RemoteSpec spec) {
      return this.get(spec, (InvocationConfig)null);
   }

   public String get(ThumbprintTypes.RemoteSpec spec, InvocationConfig invocationConfig) {
      StructValueBuilder strBuilder = new StructValueBuilder(ThumbprintDefinitions.__getInput, this.converter);
      strBuilder.addStructField("spec", spec);
      String result = null;
      result = (String)this.invokeMethod(new MethodIdentifier(this.ifaceId, "get"), strBuilder, ThumbprintDefinitions.__getInput, ThumbprintDefinitions.__getOutput, Arrays.asList(new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.unauthenticated;
         }
      }, new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.error;
         }
      }), invocationConfig);
      return result;
   }

   public void get(ThumbprintTypes.RemoteSpec spec, AsyncCallback<String> asyncCallback) {
      this.get(spec, asyncCallback, (InvocationConfig)null);
   }

   public void get(ThumbprintTypes.RemoteSpec spec, AsyncCallback<String> asyncCallback, InvocationConfig invocationConfig) {
      StructValueBuilder strBuilder = new StructValueBuilder(ThumbprintDefinitions.__getInput, this.converter);
      strBuilder.addStructField("spec", spec);
      this.invokeMethodAsync(new MethodIdentifier(this.ifaceId, "get"), strBuilder, ThumbprintDefinitions.__getInput, ThumbprintDefinitions.__getOutput, Arrays.asList(new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.unauthenticated;
         }
      }, new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.error;
         }
      }), invocationConfig, asyncCallback);
   }
}
