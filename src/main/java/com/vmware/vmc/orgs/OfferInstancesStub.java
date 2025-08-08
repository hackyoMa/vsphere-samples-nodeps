package com.vmware.vmc.orgs;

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
import com.vmware.vmc.model.OfferInstancesHolder;
import java.util.Arrays;

public class OfferInstancesStub extends Stub implements OfferInstances {
   public OfferInstancesStub(ApiProvider apiProvider, TypeConverter typeConverter, StubConfigurationBase config) {
      super(apiProvider, typeConverter, new InterfaceIdentifier("com.vmware.vmc.orgs.offer_instances"), config);
   }

   public OfferInstancesStub(ApiProvider apiProvider, StubConfigurationBase config) {
      this(apiProvider, (TypeConverter)null, config);
   }

   public OfferInstancesHolder list(String org, String region, String productType) {
      return this.list(org, region, productType, (InvocationConfig)null);
   }

   public OfferInstancesHolder list(String org, String region, String productType, InvocationConfig invocationConfig) {
      StructValueBuilder strBuilder = new StructValueBuilder(OfferInstancesDefinitions.__listInput, this.converter);
      strBuilder.addStructField("org", org);
      strBuilder.addStructField("region", region);
      strBuilder.addStructField("product_type", productType);
      OfferInstancesHolder result = null;
      result = (OfferInstancesHolder)this.invokeMethod(new MethodIdentifier(this.ifaceId, "list"), strBuilder, OfferInstancesDefinitions.__listInput, OfferInstancesDefinitions.__listOutput, Arrays.asList(new TypeReference<StructType>() {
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

   public void list(String org, String region, String productType, AsyncCallback<OfferInstancesHolder> asyncCallback) {
      this.list(org, region, productType, asyncCallback, (InvocationConfig)null);
   }

   public void list(String org, String region, String productType, AsyncCallback<OfferInstancesHolder> asyncCallback, InvocationConfig invocationConfig) {
      StructValueBuilder strBuilder = new StructValueBuilder(OfferInstancesDefinitions.__listInput, this.converter);
      strBuilder.addStructField("org", org);
      strBuilder.addStructField("region", region);
      strBuilder.addStructField("product_type", productType);
      this.invokeMethodAsync(new MethodIdentifier(this.ifaceId, "list"), strBuilder, OfferInstancesDefinitions.__listInput, OfferInstancesDefinitions.__listOutput, Arrays.asList(new TypeReference<StructType>() {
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
