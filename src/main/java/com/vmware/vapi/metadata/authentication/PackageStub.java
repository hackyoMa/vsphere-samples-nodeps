package com.vmware.vapi.metadata.authentication;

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
import java.util.Collection;
import java.util.List;

public class PackageStub extends Stub implements Package {
   public PackageStub(ApiProvider apiProvider, TypeConverter typeConverter, StubConfigurationBase config) {
      super(apiProvider, typeConverter, new InterfaceIdentifier("com.vmware.vapi.metadata.authentication.package"), config);
   }

   public PackageStub(ApiProvider apiProvider, StubConfigurationBase config) {
      this(apiProvider, (TypeConverter)null, config);
   }

   public List<String> list() {
      return this.list((InvocationConfig)null);
   }

   public List<String> list(InvocationConfig invocationConfig) {
      StructValueBuilder strBuilder = new StructValueBuilder(PackageDefinitions.__listInput, this.converter);
      List<String> result = null;
      result = (List)this.invokeMethod(new MethodIdentifier(this.ifaceId, "list"), strBuilder, PackageDefinitions.__listInput, PackageDefinitions.__listOutput, (Collection)null, invocationConfig);
      return result;
   }

   public void list(AsyncCallback<List<String>> asyncCallback) {
      this.list(asyncCallback, (InvocationConfig)null);
   }

   public void list(AsyncCallback<List<String>> asyncCallback, InvocationConfig invocationConfig) {
      StructValueBuilder strBuilder = new StructValueBuilder(PackageDefinitions.__listInput, this.converter);
      this.invokeMethodAsync(new MethodIdentifier(this.ifaceId, "list"), strBuilder, PackageDefinitions.__listInput, PackageDefinitions.__listOutput, (Collection)null, invocationConfig, asyncCallback);
   }

   public PackageInfo get(String packageId) {
      return this.get(packageId, (InvocationConfig)null);
   }

   public PackageInfo get(String packageId, InvocationConfig invocationConfig) {
      StructValueBuilder strBuilder = new StructValueBuilder(PackageDefinitions.__getInput, this.converter);
      strBuilder.addStructField("package_id", packageId);
      PackageInfo result = null;
      result = (PackageInfo)this.invokeMethod(new MethodIdentifier(this.ifaceId, "get"), strBuilder, PackageDefinitions.__getInput, PackageDefinitions.__getOutput, Arrays.asList(new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.notFound;
         }
      }), invocationConfig);
      return result;
   }

   public void get(String packageId, AsyncCallback<PackageInfo> asyncCallback) {
      this.get(packageId, asyncCallback, (InvocationConfig)null);
   }

   public void get(String packageId, AsyncCallback<PackageInfo> asyncCallback, InvocationConfig invocationConfig) {
      StructValueBuilder strBuilder = new StructValueBuilder(PackageDefinitions.__getInput, this.converter);
      strBuilder.addStructField("package_id", packageId);
      this.invokeMethodAsync(new MethodIdentifier(this.ifaceId, "get"), strBuilder, PackageDefinitions.__getInput, PackageDefinitions.__getOutput, Arrays.asList(new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.notFound;
         }
      }), invocationConfig, asyncCallback);
   }
}
