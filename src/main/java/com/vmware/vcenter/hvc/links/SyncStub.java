package com.vmware.vcenter.hvc.links;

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

public class SyncStub extends Stub implements Sync {
   public SyncStub(ApiProvider apiProvider, TypeConverter typeConverter, StubConfigurationBase config) {
      super(apiProvider, typeConverter, new InterfaceIdentifier("com.vmware.vcenter.hvc.links.sync"), config);
   }

   public SyncStub(ApiProvider apiProvider, StubConfigurationBase config) {
      this(apiProvider, (TypeConverter)null, config);
   }

   public void reset(String link) {
      this.reset(link, (InvocationConfig)null);
   }

   public void reset(String link, InvocationConfig invocationConfig) {
      StructValueBuilder strBuilder = new StructValueBuilder(SyncDefinitions.__resetInput, this.converter);
      strBuilder.addStructField("link", link);
      this.invokeMethod(new MethodIdentifier(this.ifaceId, "reset"), strBuilder, SyncDefinitions.__resetInput, SyncDefinitions.__resetOutput, Arrays.asList(new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.error;
         }
      }, new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.notFound;
         }
      }, new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.unauthorized;
         }
      }), invocationConfig);
   }

   public void reset(String link, AsyncCallback<Void> asyncCallback) {
      this.reset(link, asyncCallback, (InvocationConfig)null);
   }

   public void reset(String link, AsyncCallback<Void> asyncCallback, InvocationConfig invocationConfig) {
      StructValueBuilder strBuilder = new StructValueBuilder(SyncDefinitions.__resetInput, this.converter);
      strBuilder.addStructField("link", link);
      this.invokeMethodAsync(new MethodIdentifier(this.ifaceId, "reset"), strBuilder, SyncDefinitions.__resetInput, SyncDefinitions.__resetOutput, Arrays.asList(new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.error;
         }
      }, new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.notFound;
         }
      }, new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.unauthorized;
         }
      }), invocationConfig, asyncCallback);
   }
}
