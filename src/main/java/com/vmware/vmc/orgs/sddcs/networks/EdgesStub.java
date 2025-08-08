package com.vmware.vmc.orgs.sddcs.networks;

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
import com.vmware.vmc.model.PagedEdgeList;
import java.util.Arrays;

public class EdgesStub extends Stub implements Edges {
   public EdgesStub(ApiProvider apiProvider, TypeConverter typeConverter, StubConfigurationBase config) {
      super(apiProvider, typeConverter, new InterfaceIdentifier("com.vmware.vmc.orgs.sddcs.networks.edges"), config);
   }

   public EdgesStub(ApiProvider apiProvider, StubConfigurationBase config) {
      this(apiProvider, (TypeConverter)null, config);
   }

   public PagedEdgeList get(String org, String sddc, String edgeType, String prevEdgeId, Long startIndex, Long pageSize, Boolean sortOrderAscending, String sortBy, String filter, String ldRname) {
      return this.get(org, sddc, edgeType, prevEdgeId, startIndex, pageSize, sortOrderAscending, sortBy, filter, ldRname, (InvocationConfig)null);
   }

   public PagedEdgeList get(String org, String sddc, String edgeType, String prevEdgeId, Long startIndex, Long pageSize, Boolean sortOrderAscending, String sortBy, String filter, String ldRname, InvocationConfig invocationConfig) {
      StructValueBuilder strBuilder = new StructValueBuilder(EdgesDefinitions.__getInput, this.converter);
      strBuilder.addStructField("org", org);
      strBuilder.addStructField("sddc", sddc);
      strBuilder.addStructField("edge_type", edgeType);
      strBuilder.addStructField("prev_edge_id", prevEdgeId);
      strBuilder.addStructField("start_index", startIndex);
      strBuilder.addStructField("page_size", pageSize);
      strBuilder.addStructField("sort_order_ascending", sortOrderAscending);
      strBuilder.addStructField("sort_by", sortBy);
      strBuilder.addStructField("filter", filter);
      strBuilder.addStructField("ld_rname", ldRname);
      PagedEdgeList result = null;
      result = (PagedEdgeList)this.invokeMethod(new MethodIdentifier(this.ifaceId, "get"), strBuilder, EdgesDefinitions.__getInput, EdgesDefinitions.__getOutput, Arrays.asList(new TypeReference<StructType>() {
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

   public void get(String org, String sddc, String edgeType, String prevEdgeId, Long startIndex, Long pageSize, Boolean sortOrderAscending, String sortBy, String filter, String ldRname, AsyncCallback<PagedEdgeList> asyncCallback) {
      this.get(org, sddc, edgeType, prevEdgeId, startIndex, pageSize, sortOrderAscending, sortBy, filter, ldRname, asyncCallback, (InvocationConfig)null);
   }

   public void get(String org, String sddc, String edgeType, String prevEdgeId, Long startIndex, Long pageSize, Boolean sortOrderAscending, String sortBy, String filter, String ldRname, AsyncCallback<PagedEdgeList> asyncCallback, InvocationConfig invocationConfig) {
      StructValueBuilder strBuilder = new StructValueBuilder(EdgesDefinitions.__getInput, this.converter);
      strBuilder.addStructField("org", org);
      strBuilder.addStructField("sddc", sddc);
      strBuilder.addStructField("edge_type", edgeType);
      strBuilder.addStructField("prev_edge_id", prevEdgeId);
      strBuilder.addStructField("start_index", startIndex);
      strBuilder.addStructField("page_size", pageSize);
      strBuilder.addStructField("sort_order_ascending", sortOrderAscending);
      strBuilder.addStructField("sort_by", sortBy);
      strBuilder.addStructField("filter", filter);
      strBuilder.addStructField("ld_rname", ldRname);
      this.invokeMethodAsync(new MethodIdentifier(this.ifaceId, "get"), strBuilder, EdgesDefinitions.__getInput, EdgesDefinitions.__getOutput, Arrays.asList(new TypeReference<StructType>() {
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
