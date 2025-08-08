package com.vmware.vmc.orgs.sddcs.networks.edges;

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
import com.vmware.vmc.model.EdgeStatus;
import java.util.Arrays;

public class StatusStub extends Stub implements Status {
   public StatusStub(ApiProvider apiProvider, TypeConverter typeConverter, StubConfigurationBase config) {
      super(apiProvider, typeConverter, new InterfaceIdentifier("com.vmware.vmc.orgs.sddcs.networks.edges.status"), config);
   }

   public StatusStub(ApiProvider apiProvider, StubConfigurationBase config) {
      this(apiProvider, (TypeConverter)null, config);
   }

   public EdgeStatus get(String org, String sddc, String edgeId, Boolean getlatest, Boolean detailed) {
      return this.get(org, sddc, edgeId, getlatest, detailed, (InvocationConfig)null);
   }

   public EdgeStatus get(String org, String sddc, String edgeId, Boolean getlatest, Boolean detailed, InvocationConfig invocationConfig) {
      StructValueBuilder strBuilder = new StructValueBuilder(StatusDefinitions.__getInput, this.converter);
      strBuilder.addStructField("org", org);
      strBuilder.addStructField("sddc", sddc);
      strBuilder.addStructField("edge_id", edgeId);
      strBuilder.addStructField("getlatest", getlatest);
      strBuilder.addStructField("detailed", detailed);
      EdgeStatus result = null;
      result = (EdgeStatus)this.invokeMethod(new MethodIdentifier(this.ifaceId, "get"), strBuilder, StatusDefinitions.__getInput, StatusDefinitions.__getOutput, Arrays.asList(new TypeReference<StructType>() {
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

   public void get(String org, String sddc, String edgeId, Boolean getlatest, Boolean detailed, AsyncCallback<EdgeStatus> asyncCallback) {
      this.get(org, sddc, edgeId, getlatest, detailed, asyncCallback, (InvocationConfig)null);
   }

   public void get(String org, String sddc, String edgeId, Boolean getlatest, Boolean detailed, AsyncCallback<EdgeStatus> asyncCallback, InvocationConfig invocationConfig) {
      StructValueBuilder strBuilder = new StructValueBuilder(StatusDefinitions.__getInput, this.converter);
      strBuilder.addStructField("org", org);
      strBuilder.addStructField("sddc", sddc);
      strBuilder.addStructField("edge_id", edgeId);
      strBuilder.addStructField("getlatest", getlatest);
      strBuilder.addStructField("detailed", detailed);
      this.invokeMethodAsync(new MethodIdentifier(this.ifaceId, "get"), strBuilder, StatusDefinitions.__getInput, StatusDefinitions.__getOutput, Arrays.asList(new TypeReference<StructType>() {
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
