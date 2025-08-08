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
import com.vmware.vmc.model.AwsSubnet;
import com.vmware.vmc.model.Task;
import java.util.Arrays;

public class CompatibleSubnetsAsyncStub extends Stub implements CompatibleSubnetsAsync {
   public CompatibleSubnetsAsyncStub(ApiProvider apiProvider, TypeConverter typeConverter, StubConfigurationBase config) {
      super(apiProvider, typeConverter, new InterfaceIdentifier("com.vmware.vmc.orgs.account_link.compatible_subnets_async"), config);
   }

   public CompatibleSubnetsAsyncStub(ApiProvider apiProvider, StubConfigurationBase config) {
      this(apiProvider, (TypeConverter)null, config);
   }

   public Task get(String org, String linkedAccountId, String region) {
      return this.get(org, linkedAccountId, region, (InvocationConfig)null);
   }

   public Task get(String org, String linkedAccountId, String region, InvocationConfig invocationConfig) {
      StructValueBuilder strBuilder = new StructValueBuilder(CompatibleSubnetsAsyncDefinitions.__getInput, this.converter);
      strBuilder.addStructField("org", org);
      strBuilder.addStructField("linked_account_id", linkedAccountId);
      strBuilder.addStructField("region", region);
      Task result = null;
      result = (Task)this.invokeMethod(new MethodIdentifier(this.ifaceId, "get"), strBuilder, CompatibleSubnetsAsyncDefinitions.__getInput, CompatibleSubnetsAsyncDefinitions.__getOutput, Arrays.asList(new TypeReference<StructType>() {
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

   public void get(String org, String linkedAccountId, String region, AsyncCallback<Task> asyncCallback) {
      this.get(org, linkedAccountId, region, asyncCallback, (InvocationConfig)null);
   }

   public void get(String org, String linkedAccountId, String region, AsyncCallback<Task> asyncCallback, InvocationConfig invocationConfig) {
      StructValueBuilder strBuilder = new StructValueBuilder(CompatibleSubnetsAsyncDefinitions.__getInput, this.converter);
      strBuilder.addStructField("org", org);
      strBuilder.addStructField("linked_account_id", linkedAccountId);
      strBuilder.addStructField("region", region);
      this.invokeMethodAsync(new MethodIdentifier(this.ifaceId, "get"), strBuilder, CompatibleSubnetsAsyncDefinitions.__getInput, CompatibleSubnetsAsyncDefinitions.__getOutput, Arrays.asList(new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.unauthorized;
         }
      }, new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.unauthenticated;
         }
      }), invocationConfig, asyncCallback);
   }

   public Task post(AwsSubnet awsSubnet, String org) {
      return this.post(awsSubnet, org, (InvocationConfig)null);
   }

   public Task post(AwsSubnet awsSubnet, String org, InvocationConfig invocationConfig) {
      StructValueBuilder strBuilder = new StructValueBuilder(CompatibleSubnetsAsyncDefinitions.__postInput, this.converter);
      strBuilder.addStructField("aws_subnet", awsSubnet);
      strBuilder.addStructField("org", org);
      Task result = null;
      result = (Task)this.invokeMethod(new MethodIdentifier(this.ifaceId, "post"), strBuilder, CompatibleSubnetsAsyncDefinitions.__postInput, CompatibleSubnetsAsyncDefinitions.__postOutput, Arrays.asList(new TypeReference<StructType>() {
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

   public void post(AwsSubnet awsSubnet, String org, AsyncCallback<Task> asyncCallback) {
      this.post(awsSubnet, org, asyncCallback, (InvocationConfig)null);
   }

   public void post(AwsSubnet awsSubnet, String org, AsyncCallback<Task> asyncCallback, InvocationConfig invocationConfig) {
      StructValueBuilder strBuilder = new StructValueBuilder(CompatibleSubnetsAsyncDefinitions.__postInput, this.converter);
      strBuilder.addStructField("aws_subnet", awsSubnet);
      strBuilder.addStructField("org", org);
      this.invokeMethodAsync(new MethodIdentifier(this.ifaceId, "post"), strBuilder, CompatibleSubnetsAsyncDefinitions.__postInput, CompatibleSubnetsAsyncDefinitions.__postOutput, Arrays.asList(new TypeReference<StructType>() {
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
