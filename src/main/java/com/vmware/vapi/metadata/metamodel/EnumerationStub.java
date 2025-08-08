package com.vmware.vapi.metadata.metamodel;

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

public class EnumerationStub extends Stub implements Enumeration {
   public EnumerationStub(ApiProvider apiProvider, TypeConverter typeConverter, StubConfigurationBase config) {
      super(apiProvider, typeConverter, new InterfaceIdentifier("com.vmware.vapi.metadata.metamodel.enumeration"), config);
   }

   public EnumerationStub(ApiProvider apiProvider, StubConfigurationBase config) {
      this(apiProvider, (TypeConverter)null, config);
   }

   public List<String> list() {
      return this.list((InvocationConfig)null);
   }

   public List<String> list(InvocationConfig invocationConfig) {
      StructValueBuilder strBuilder = new StructValueBuilder(EnumerationDefinitions.__listInput, this.converter);
      List<String> result = null;
      result = (List)this.invokeMethod(new MethodIdentifier(this.ifaceId, "list"), strBuilder, EnumerationDefinitions.__listInput, EnumerationDefinitions.__listOutput, (Collection)null, invocationConfig);
      return result;
   }

   public void list(AsyncCallback<List<String>> asyncCallback) {
      this.list(asyncCallback, (InvocationConfig)null);
   }

   public void list(AsyncCallback<List<String>> asyncCallback, InvocationConfig invocationConfig) {
      StructValueBuilder strBuilder = new StructValueBuilder(EnumerationDefinitions.__listInput, this.converter);
      this.invokeMethodAsync(new MethodIdentifier(this.ifaceId, "list"), strBuilder, EnumerationDefinitions.__listInput, EnumerationDefinitions.__listOutput, (Collection)null, invocationConfig, asyncCallback);
   }

   public EnumerationInfo get(String enumerationId) {
      return this.get(enumerationId, (InvocationConfig)null);
   }

   public EnumerationInfo get(String enumerationId, InvocationConfig invocationConfig) {
      StructValueBuilder strBuilder = new StructValueBuilder(EnumerationDefinitions.__getInput, this.converter);
      strBuilder.addStructField("enumeration_id", enumerationId);
      EnumerationInfo result = null;
      result = (EnumerationInfo)this.invokeMethod(new MethodIdentifier(this.ifaceId, "get"), strBuilder, EnumerationDefinitions.__getInput, EnumerationDefinitions.__getOutput, Arrays.asList(new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.notFound;
         }
      }), invocationConfig);
      return result;
   }

   public void get(String enumerationId, AsyncCallback<EnumerationInfo> asyncCallback) {
      this.get(enumerationId, asyncCallback, (InvocationConfig)null);
   }

   public void get(String enumerationId, AsyncCallback<EnumerationInfo> asyncCallback, InvocationConfig invocationConfig) {
      StructValueBuilder strBuilder = new StructValueBuilder(EnumerationDefinitions.__getInput, this.converter);
      strBuilder.addStructField("enumeration_id", enumerationId);
      this.invokeMethodAsync(new MethodIdentifier(this.ifaceId, "get"), strBuilder, EnumerationDefinitions.__getInput, EnumerationDefinitions.__getOutput, Arrays.asList(new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.notFound;
         }
      }), invocationConfig, asyncCallback);
   }
}
