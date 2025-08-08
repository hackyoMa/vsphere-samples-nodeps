package com.vmware.vmc.orgs.sddcs.networks.edges.dhcp;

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
import com.vmware.vmc.model.DhcpLeases;
import java.util.Arrays;

public class LeaseinfoStub extends Stub implements Leaseinfo {
   public LeaseinfoStub(ApiProvider apiProvider, TypeConverter typeConverter, StubConfigurationBase config) {
      super(apiProvider, typeConverter, new InterfaceIdentifier("com.vmware.vmc.orgs.sddcs.networks.edges.dhcp.leaseinfo"), config);
   }

   public LeaseinfoStub(ApiProvider apiProvider, StubConfigurationBase config) {
      this(apiProvider, (TypeConverter)null, config);
   }

   public DhcpLeases get(String org, String sddc, String edgeId) {
      return this.get(org, sddc, edgeId, (InvocationConfig)null);
   }

   public DhcpLeases get(String org, String sddc, String edgeId, InvocationConfig invocationConfig) {
      StructValueBuilder strBuilder = new StructValueBuilder(LeaseinfoDefinitions.__getInput, this.converter);
      strBuilder.addStructField("org", org);
      strBuilder.addStructField("sddc", sddc);
      strBuilder.addStructField("edge_id", edgeId);
      DhcpLeases result = null;
      result = (DhcpLeases)this.invokeMethod(new MethodIdentifier(this.ifaceId, "get"), strBuilder, LeaseinfoDefinitions.__getInput, LeaseinfoDefinitions.__getOutput, Arrays.asList(new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.invalidRequest;
         }
      }, new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.unauthorized;
         }
      }, new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.notFound;
         }
      }), invocationConfig);
      return result;
   }

   public void get(String org, String sddc, String edgeId, AsyncCallback<DhcpLeases> asyncCallback) {
      this.get(org, sddc, edgeId, asyncCallback, (InvocationConfig)null);
   }

   public void get(String org, String sddc, String edgeId, AsyncCallback<DhcpLeases> asyncCallback, InvocationConfig invocationConfig) {
      StructValueBuilder strBuilder = new StructValueBuilder(LeaseinfoDefinitions.__getInput, this.converter);
      strBuilder.addStructField("org", org);
      strBuilder.addStructField("sddc", sddc);
      strBuilder.addStructField("edge_id", edgeId);
      this.invokeMethodAsync(new MethodIdentifier(this.ifaceId, "get"), strBuilder, LeaseinfoDefinitions.__getInput, LeaseinfoDefinitions.__getOutput, Arrays.asList(new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.invalidRequest;
         }
      }, new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.unauthorized;
         }
      }, new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.notFound;
         }
      }), invocationConfig, asyncCallback);
   }
}
