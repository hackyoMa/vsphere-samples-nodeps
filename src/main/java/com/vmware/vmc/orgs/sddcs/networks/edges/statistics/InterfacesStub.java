package com.vmware.vmc.orgs.sddcs.networks.edges.statistics;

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
import com.vmware.vmc.model.CbmStatistics;
import java.util.Arrays;

public class InterfacesStub extends Stub implements Interfaces {
   public InterfacesStub(ApiProvider apiProvider, TypeConverter typeConverter, StubConfigurationBase config) {
      super(apiProvider, typeConverter, new InterfaceIdentifier("com.vmware.vmc.orgs.sddcs.networks.edges.statistics.interfaces"), config);
   }

   public InterfacesStub(ApiProvider apiProvider, StubConfigurationBase config) {
      this(apiProvider, (TypeConverter)null, config);
   }

   public CbmStatistics get(String org, String sddc, String edgeId, Long startTime, Long endTime) {
      return this.get(org, sddc, edgeId, startTime, endTime, (InvocationConfig)null);
   }

   public CbmStatistics get(String org, String sddc, String edgeId, Long startTime, Long endTime, InvocationConfig invocationConfig) {
      StructValueBuilder strBuilder = new StructValueBuilder(InterfacesDefinitions.__getInput, this.converter);
      strBuilder.addStructField("org", org);
      strBuilder.addStructField("sddc", sddc);
      strBuilder.addStructField("edge_id", edgeId);
      strBuilder.addStructField("start_time", startTime);
      strBuilder.addStructField("end_time", endTime);
      CbmStatistics result = null;
      result = (CbmStatistics)this.invokeMethod(new MethodIdentifier(this.ifaceId, "get"), strBuilder, InterfacesDefinitions.__getInput, InterfacesDefinitions.__getOutput, Arrays.asList(new TypeReference<StructType>() {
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

   public void get(String org, String sddc, String edgeId, Long startTime, Long endTime, AsyncCallback<CbmStatistics> asyncCallback) {
      this.get(org, sddc, edgeId, startTime, endTime, asyncCallback, (InvocationConfig)null);
   }

   public void get(String org, String sddc, String edgeId, Long startTime, Long endTime, AsyncCallback<CbmStatistics> asyncCallback, InvocationConfig invocationConfig) {
      StructValueBuilder strBuilder = new StructValueBuilder(InterfacesDefinitions.__getInput, this.converter);
      strBuilder.addStructField("org", org);
      strBuilder.addStructField("sddc", sddc);
      strBuilder.addStructField("edge_id", edgeId);
      strBuilder.addStructField("start_time", startTime);
      strBuilder.addStructField("end_time", endTime);
      this.invokeMethodAsync(new MethodIdentifier(this.ifaceId, "get"), strBuilder, InterfacesDefinitions.__getInput, InterfacesDefinitions.__getOutput, Arrays.asList(new TypeReference<StructType>() {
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
