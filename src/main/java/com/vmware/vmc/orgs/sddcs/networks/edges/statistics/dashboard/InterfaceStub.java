package com.vmware.vmc.orgs.sddcs.networks.edges.statistics.dashboard;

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
import com.vmware.vmc.model.DashboardStatistics;
import java.util.Arrays;

public class InterfaceStub extends Stub implements Interface {
   public InterfaceStub(ApiProvider apiProvider, TypeConverter typeConverter, StubConfigurationBase config) {
      super(apiProvider, typeConverter, new InterfaceIdentifier("com.vmware.vmc.orgs.sddcs.networks.edges.statistics.dashboard.interface"), config);
   }

   public InterfaceStub(ApiProvider apiProvider, StubConfigurationBase config) {
      this(apiProvider, (TypeConverter)null, config);
   }

   public DashboardStatistics get(String org, String sddc, String edgeId, String interval) {
      return this.get(org, sddc, edgeId, interval, (InvocationConfig)null);
   }

   public DashboardStatistics get(String org, String sddc, String edgeId, String interval, InvocationConfig invocationConfig) {
      StructValueBuilder strBuilder = new StructValueBuilder(InterfaceDefinitions.__getInput, this.converter);
      strBuilder.addStructField("org", org);
      strBuilder.addStructField("sddc", sddc);
      strBuilder.addStructField("edge_id", edgeId);
      strBuilder.addStructField("interval", interval);
      DashboardStatistics result = null;
      result = (DashboardStatistics)this.invokeMethod(new MethodIdentifier(this.ifaceId, "get"), strBuilder, InterfaceDefinitions.__getInput, InterfaceDefinitions.__getOutput, Arrays.asList(new TypeReference<StructType>() {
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

   public void get(String org, String sddc, String edgeId, String interval, AsyncCallback<DashboardStatistics> asyncCallback) {
      this.get(org, sddc, edgeId, interval, asyncCallback, (InvocationConfig)null);
   }

   public void get(String org, String sddc, String edgeId, String interval, AsyncCallback<DashboardStatistics> asyncCallback, InvocationConfig invocationConfig) {
      StructValueBuilder strBuilder = new StructValueBuilder(InterfaceDefinitions.__getInput, this.converter);
      strBuilder.addStructField("org", org);
      strBuilder.addStructField("sddc", sddc);
      strBuilder.addStructField("edge_id", edgeId);
      strBuilder.addStructField("interval", interval);
      this.invokeMethodAsync(new MethodIdentifier(this.ifaceId, "get"), strBuilder, InterfaceDefinitions.__getInput, InterfaceDefinitions.__getOutput, Arrays.asList(new TypeReference<StructType>() {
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
