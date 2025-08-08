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
import com.vmware.vmc.model.AwsCustomerConnectedAccount;
import java.util.Arrays;
import java.util.List;

public class ConnectedAccountsStub extends Stub implements ConnectedAccounts {
   public ConnectedAccountsStub(ApiProvider apiProvider, TypeConverter typeConverter, StubConfigurationBase config) {
      super(apiProvider, typeConverter, new InterfaceIdentifier("com.vmware.vmc.orgs.account_link.connected_accounts"), config);
   }

   public ConnectedAccountsStub(ApiProvider apiProvider, StubConfigurationBase config) {
      this(apiProvider, (TypeConverter)null, config);
   }

   public AwsCustomerConnectedAccount delete(String org, String linkedAccountPathId, Boolean forceEvenWhenSddcPresent) {
      return this.delete(org, linkedAccountPathId, forceEvenWhenSddcPresent, (InvocationConfig)null);
   }

   public AwsCustomerConnectedAccount delete(String org, String linkedAccountPathId, Boolean forceEvenWhenSddcPresent, InvocationConfig invocationConfig) {
      StructValueBuilder strBuilder = new StructValueBuilder(ConnectedAccountsDefinitions.__deleteInput, this.converter);
      strBuilder.addStructField("org", org);
      strBuilder.addStructField("linked_account_path_id", linkedAccountPathId);
      strBuilder.addStructField("force_even_when_sddc_present", forceEvenWhenSddcPresent);
      AwsCustomerConnectedAccount result = null;
      result = (AwsCustomerConnectedAccount)this.invokeMethod(new MethodIdentifier(this.ifaceId, "delete"), strBuilder, ConnectedAccountsDefinitions.__deleteInput, ConnectedAccountsDefinitions.__deleteOutput, Arrays.asList(new TypeReference<StructType>() {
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

   public void delete(String org, String linkedAccountPathId, Boolean forceEvenWhenSddcPresent, AsyncCallback<AwsCustomerConnectedAccount> asyncCallback) {
      this.delete(org, linkedAccountPathId, forceEvenWhenSddcPresent, asyncCallback, (InvocationConfig)null);
   }

   public void delete(String org, String linkedAccountPathId, Boolean forceEvenWhenSddcPresent, AsyncCallback<AwsCustomerConnectedAccount> asyncCallback, InvocationConfig invocationConfig) {
      StructValueBuilder strBuilder = new StructValueBuilder(ConnectedAccountsDefinitions.__deleteInput, this.converter);
      strBuilder.addStructField("org", org);
      strBuilder.addStructField("linked_account_path_id", linkedAccountPathId);
      strBuilder.addStructField("force_even_when_sddc_present", forceEvenWhenSddcPresent);
      this.invokeMethodAsync(new MethodIdentifier(this.ifaceId, "delete"), strBuilder, ConnectedAccountsDefinitions.__deleteInput, ConnectedAccountsDefinitions.__deleteOutput, Arrays.asList(new TypeReference<StructType>() {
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

   public List<AwsCustomerConnectedAccount> get(String org) {
      return this.get(org, (InvocationConfig)null);
   }

   public List<AwsCustomerConnectedAccount> get(String org, InvocationConfig invocationConfig) {
      StructValueBuilder strBuilder = new StructValueBuilder(ConnectedAccountsDefinitions.__getInput, this.converter);
      strBuilder.addStructField("org", org);
      List<AwsCustomerConnectedAccount> result = null;
      result = (List)this.invokeMethod(new MethodIdentifier(this.ifaceId, "get"), strBuilder, ConnectedAccountsDefinitions.__getInput, ConnectedAccountsDefinitions.__getOutput, Arrays.asList(new TypeReference<StructType>() {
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

   public void get(String org, AsyncCallback<List<AwsCustomerConnectedAccount>> asyncCallback) {
      this.get(org, asyncCallback, (InvocationConfig)null);
   }

   public void get(String org, AsyncCallback<List<AwsCustomerConnectedAccount>> asyncCallback, InvocationConfig invocationConfig) {
      StructValueBuilder strBuilder = new StructValueBuilder(ConnectedAccountsDefinitions.__getInput, this.converter);
      strBuilder.addStructField("org", org);
      this.invokeMethodAsync(new MethodIdentifier(this.ifaceId, "get"), strBuilder, ConnectedAccountsDefinitions.__getInput, ConnectedAccountsDefinitions.__getOutput, Arrays.asList(new TypeReference<StructType>() {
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
