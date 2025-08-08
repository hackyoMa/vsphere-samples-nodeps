package com.vmware.vmc.orgs.account_link;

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
import com.vmware.vmc.model.AwsCompatibleSubnets;
import com.vmware.vmc.model.AwsSubnet;
import java.util.Arrays;

public class CompatibleSubnetsStub extends Stub implements CompatibleSubnets {
   public CompatibleSubnetsStub(ApiProvider apiProvider, TypeConverter typeConverter, StubConfigurationBase config) {
      super(apiProvider, typeConverter, new InterfaceIdentifier("com.vmware.vmc.orgs.account_link.compatible_subnets"), config);
   }

   public CompatibleSubnetsStub(ApiProvider apiProvider, StubConfigurationBase config) {
      this(apiProvider, (TypeConverter)null, config);
   }

   public AwsCompatibleSubnets get(String org, String linkedAccountId, String region) {
      return this.get(org, linkedAccountId, region, (InvocationConfig)null);
   }

   public AwsCompatibleSubnets get(String org, String linkedAccountId, String region, InvocationConfig invocationConfig) {
      StructValueBuilder strBuilder = new StructValueBuilder(CompatibleSubnetsDefinitions.__getInput, this.converter);
      strBuilder.addStructField("org", org);
      strBuilder.addStructField("linked_account_id", linkedAccountId);
      strBuilder.addStructField("region", region);
      AwsCompatibleSubnets result = null;
      result = (AwsCompatibleSubnets)this.invokeMethod(new MethodIdentifier(this.ifaceId, "get"), strBuilder, CompatibleSubnetsDefinitions.__getInput, CompatibleSubnetsDefinitions.__getOutput, Arrays.asList(new TypeReference<StructType>() {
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

   public void get(String org, String linkedAccountId, String region, AsyncCallback<AwsCompatibleSubnets> asyncCallback) {
      this.get(org, linkedAccountId, region, asyncCallback, (InvocationConfig)null);
   }

   public void get(String org, String linkedAccountId, String region, AsyncCallback<AwsCompatibleSubnets> asyncCallback, InvocationConfig invocationConfig) {
      StructValueBuilder strBuilder = new StructValueBuilder(CompatibleSubnetsDefinitions.__getInput, this.converter);
      strBuilder.addStructField("org", org);
      strBuilder.addStructField("linked_account_id", linkedAccountId);
      strBuilder.addStructField("region", region);
      this.invokeMethodAsync(new MethodIdentifier(this.ifaceId, "get"), strBuilder, CompatibleSubnetsDefinitions.__getInput, CompatibleSubnetsDefinitions.__getOutput, Arrays.asList(new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.unauthorized;
         }
      }, new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.unauthenticated;
         }
      }), invocationConfig, asyncCallback);
   }

   public AwsSubnet post(String org) {
      return this.post(org, (InvocationConfig)null);
   }

   public AwsSubnet post(String org, InvocationConfig invocationConfig) {
      StructValueBuilder strBuilder = new StructValueBuilder(CompatibleSubnetsDefinitions.__postInput, this.converter);
      strBuilder.addStructField("org", org);
      AwsSubnet result = null;
      result = (AwsSubnet)this.invokeMethod(new MethodIdentifier(this.ifaceId, "post"), strBuilder, CompatibleSubnetsDefinitions.__postInput, CompatibleSubnetsDefinitions.__postOutput, Arrays.asList(new TypeReference<StructType>() {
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

   public void post(String org, AsyncCallback<AwsSubnet> asyncCallback) {
      this.post(org, asyncCallback, (InvocationConfig)null);
   }

   public void post(String org, AsyncCallback<AwsSubnet> asyncCallback, InvocationConfig invocationConfig) {
      StructValueBuilder strBuilder = new StructValueBuilder(CompatibleSubnetsDefinitions.__postInput, this.converter);
      strBuilder.addStructField("org", org);
      this.invokeMethodAsync(new MethodIdentifier(this.ifaceId, "post"), strBuilder, CompatibleSubnetsDefinitions.__postInput, CompatibleSubnetsDefinitions.__postOutput, Arrays.asList(new TypeReference<StructType>() {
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
