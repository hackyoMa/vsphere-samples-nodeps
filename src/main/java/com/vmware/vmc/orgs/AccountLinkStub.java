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
import java.util.Arrays;

public class AccountLinkStub extends Stub implements AccountLink {
   public AccountLinkStub(ApiProvider apiProvider, TypeConverter typeConverter, StubConfigurationBase config) {
      super(apiProvider, typeConverter, new InterfaceIdentifier("com.vmware.vmc.orgs.account_link"), config);
   }

   public AccountLinkStub(ApiProvider apiProvider, StubConfigurationBase config) {
      this(apiProvider, (TypeConverter)null, config);
   }

   public void create(String org) {
      this.create(org, (InvocationConfig)null);
   }

   public void create(String org, InvocationConfig invocationConfig) {
      StructValueBuilder strBuilder = new StructValueBuilder(AccountLinkDefinitions.__createInput, this.converter);
      strBuilder.addStructField("org", org);
      this.invokeMethod(new MethodIdentifier(this.ifaceId, "create"), strBuilder, AccountLinkDefinitions.__createInput, AccountLinkDefinitions.__createOutput, Arrays.asList(new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.error;
         }
      }), invocationConfig);
   }

   public void create(String org, AsyncCallback<Void> asyncCallback) {
      this.create(org, asyncCallback, (InvocationConfig)null);
   }

   public void create(String org, AsyncCallback<Void> asyncCallback, InvocationConfig invocationConfig) {
      StructValueBuilder strBuilder = new StructValueBuilder(AccountLinkDefinitions.__createInput, this.converter);
      strBuilder.addStructField("org", org);
      this.invokeMethodAsync(new MethodIdentifier(this.ifaceId, "create"), strBuilder, AccountLinkDefinitions.__createInput, AccountLinkDefinitions.__createOutput, Arrays.asList(new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.error;
         }
      }), invocationConfig, asyncCallback);
   }
}
