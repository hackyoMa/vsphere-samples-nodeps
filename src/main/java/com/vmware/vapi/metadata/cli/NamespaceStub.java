package com.vmware.vapi.metadata.cli;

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

public class NamespaceStub extends Stub implements Namespace {
   public NamespaceStub(ApiProvider apiProvider, TypeConverter typeConverter, StubConfigurationBase config) {
      super(apiProvider, typeConverter, new InterfaceIdentifier("com.vmware.vapi.metadata.cli.namespace"), config);
   }

   public NamespaceStub(ApiProvider apiProvider, StubConfigurationBase config) {
      this(apiProvider, (TypeConverter)null, config);
   }

   public List<NamespaceTypes.Identity> list() {
      return this.list((InvocationConfig)null);
   }

   public List<NamespaceTypes.Identity> list(InvocationConfig invocationConfig) {
      StructValueBuilder strBuilder = new StructValueBuilder(NamespaceDefinitions.__listInput, this.converter);
      List<NamespaceTypes.Identity> result = null;
      result = (List)this.invokeMethod(new MethodIdentifier(this.ifaceId, "list"), strBuilder, NamespaceDefinitions.__listInput, NamespaceDefinitions.__listOutput, (Collection)null, invocationConfig);
      return result;
   }

   public void list(AsyncCallback<List<NamespaceTypes.Identity>> asyncCallback) {
      this.list(asyncCallback, (InvocationConfig)null);
   }

   public void list(AsyncCallback<List<NamespaceTypes.Identity>> asyncCallback, InvocationConfig invocationConfig) {
      StructValueBuilder strBuilder = new StructValueBuilder(NamespaceDefinitions.__listInput, this.converter);
      this.invokeMethodAsync(new MethodIdentifier(this.ifaceId, "list"), strBuilder, NamespaceDefinitions.__listInput, NamespaceDefinitions.__listOutput, (Collection)null, invocationConfig, asyncCallback);
   }

   public NamespaceTypes.Info get(NamespaceTypes.Identity identity) {
      return this.get(identity, (InvocationConfig)null);
   }

   public NamespaceTypes.Info get(NamespaceTypes.Identity identity, InvocationConfig invocationConfig) {
      StructValueBuilder strBuilder = new StructValueBuilder(NamespaceDefinitions.__getInput, this.converter);
      strBuilder.addStructField("identity", identity);
      NamespaceTypes.Info result = null;
      result = (NamespaceTypes.Info)this.invokeMethod(new MethodIdentifier(this.ifaceId, "get"), strBuilder, NamespaceDefinitions.__getInput, NamespaceDefinitions.__getOutput, Arrays.asList(new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.notFound;
         }
      }), invocationConfig);
      return result;
   }

   public void get(NamespaceTypes.Identity identity, AsyncCallback<NamespaceTypes.Info> asyncCallback) {
      this.get(identity, asyncCallback, (InvocationConfig)null);
   }

   public void get(NamespaceTypes.Identity identity, AsyncCallback<NamespaceTypes.Info> asyncCallback, InvocationConfig invocationConfig) {
      StructValueBuilder strBuilder = new StructValueBuilder(NamespaceDefinitions.__getInput, this.converter);
      strBuilder.addStructField("identity", identity);
      this.invokeMethodAsync(new MethodIdentifier(this.ifaceId, "get"), strBuilder, NamespaceDefinitions.__getInput, NamespaceDefinitions.__getOutput, Arrays.asList(new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.notFound;
         }
      }), invocationConfig, asyncCallback);
   }

   public String fingerprint() {
      return this.fingerprint((InvocationConfig)null);
   }

   public String fingerprint(InvocationConfig invocationConfig) {
      StructValueBuilder strBuilder = new StructValueBuilder(NamespaceDefinitions.__fingerprintInput, this.converter);
      String result = null;
      result = (String)this.invokeMethod(new MethodIdentifier(this.ifaceId, "fingerprint"), strBuilder, NamespaceDefinitions.__fingerprintInput, NamespaceDefinitions.__fingerprintOutput, (Collection)null, invocationConfig);
      return result;
   }

   public void fingerprint(AsyncCallback<String> asyncCallback) {
      this.fingerprint(asyncCallback, (InvocationConfig)null);
   }

   public void fingerprint(AsyncCallback<String> asyncCallback, InvocationConfig invocationConfig) {
      StructValueBuilder strBuilder = new StructValueBuilder(NamespaceDefinitions.__fingerprintInput, this.converter);
      this.invokeMethodAsync(new MethodIdentifier(this.ifaceId, "fingerprint"), strBuilder, NamespaceDefinitions.__fingerprintInput, NamespaceDefinitions.__fingerprintOutput, (Collection)null, invocationConfig, asyncCallback);
   }
}
