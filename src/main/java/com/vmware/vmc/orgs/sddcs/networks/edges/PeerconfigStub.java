package com.vmware.vmc.orgs.sddcs.networks.edges;

import com.vmware.vapi.bindings.Structure;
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

public class PeerconfigStub extends Stub implements Peerconfig {
   public PeerconfigStub(ApiProvider apiProvider, TypeConverter typeConverter, StubConfigurationBase config) {
      super(apiProvider, typeConverter, new InterfaceIdentifier("com.vmware.vmc.orgs.sddcs.networks.edges.peerconfig"), config);
   }

   public PeerconfigStub(ApiProvider apiProvider, StubConfigurationBase config) {
      this(apiProvider, (TypeConverter)null, config);
   }

   public Structure get(String org, String sddc, String edgeId, String objecttype, String objectid, String templateid) {
      return this.get(org, sddc, edgeId, objecttype, objectid, templateid, (InvocationConfig)null);
   }

   public Structure get(String org, String sddc, String edgeId, String objecttype, String objectid, String templateid, InvocationConfig invocationConfig) {
      StructValueBuilder strBuilder = new StructValueBuilder(PeerconfigDefinitions.__getInput, this.converter);
      strBuilder.addStructField("org", org);
      strBuilder.addStructField("sddc", sddc);
      strBuilder.addStructField("edge_id", edgeId);
      strBuilder.addStructField("objecttype", objecttype);
      strBuilder.addStructField("objectid", objectid);
      strBuilder.addStructField("templateid", templateid);
      Structure result = null;
      result = (Structure)this.invokeMethod(new MethodIdentifier(this.ifaceId, "get"), strBuilder, PeerconfigDefinitions.__getInput, PeerconfigDefinitions.__getOutput, Arrays.asList(new TypeReference<StructType>() {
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

   public void get(String org, String sddc, String edgeId, String objecttype, String objectid, String templateid, AsyncCallback<Structure> asyncCallback) {
      this.get(org, sddc, edgeId, objecttype, objectid, templateid, asyncCallback, (InvocationConfig)null);
   }

   public void get(String org, String sddc, String edgeId, String objecttype, String objectid, String templateid, AsyncCallback<Structure> asyncCallback, InvocationConfig invocationConfig) {
      StructValueBuilder strBuilder = new StructValueBuilder(PeerconfigDefinitions.__getInput, this.converter);
      strBuilder.addStructField("org", org);
      strBuilder.addStructField("sddc", sddc);
      strBuilder.addStructField("edge_id", edgeId);
      strBuilder.addStructField("objecttype", objecttype);
      strBuilder.addStructField("objectid", objectid);
      strBuilder.addStructField("templateid", templateid);
      this.invokeMethodAsync(new MethodIdentifier(this.ifaceId, "get"), strBuilder, PeerconfigDefinitions.__getInput, PeerconfigDefinitions.__getOutput, Arrays.asList(new TypeReference<StructType>() {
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
