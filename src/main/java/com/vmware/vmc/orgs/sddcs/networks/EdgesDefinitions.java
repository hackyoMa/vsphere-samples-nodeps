package com.vmware.vmc.orgs.sddcs.networks;

import com.vmware.vapi.bindings.type.BooleanType;
import com.vmware.vapi.bindings.type.IntegerType;
import com.vmware.vapi.bindings.type.OptionalType;
import com.vmware.vapi.bindings.type.StringType;
import com.vmware.vapi.bindings.type.StructType;
import com.vmware.vapi.bindings.type.Type;
import com.vmware.vapi.bindings.type.TypeReference;
import com.vmware.vapi.data.StructValue;
import com.vmware.vapi.internal.bindings.OperationDef;
import com.vmware.vapi.internal.data.ConstraintValidator;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class EdgesDefinitions {
   public static final StructType __getInput = __getInputInit();
   public static final Type __getOutput = new TypeReference<StructType>() {
      public StructType resolve() {
         return com.vmware.vmc.model.StructDefinitions.pagedEdgeList;
      }
   };
   public static final OperationDef __getDef = __getDefInit();
   public static final List<OperationDef> __operationDefs;

   private static StructType __getInputInit() {
      List<ConstraintValidator> validators = null;
      Map<String, Type> fields = new HashMap();
      fields.put("org", new StringType());
      fields.put("sddc", new StringType());
      fields.put("edge_type", new StringType());
      fields.put("prev_edge_id", new OptionalType(new StringType()));
      fields.put("start_index", new OptionalType(new IntegerType()));
      fields.put("page_size", new OptionalType(new IntegerType()));
      fields.put("sort_order_ascending", new OptionalType(new BooleanType()));
      fields.put("sort_by", new OptionalType(new StringType()));
      fields.put("filter", new OptionalType(new StringType()));
      fields.put("ld_rname", new OptionalType(new StringType()));
      return new StructType("operation-input", fields, StructValue.class, (List)validators, false, (List)null, (Map)null);
   }

   private static OperationDef __getDefInit() {
      OperationDef operationDef = new OperationDef("get", "/vmc/api/orgs/{org}/sddcs/{sddc}/networks/4.0/edges", "GET", "application/json", "application/json");
      operationDef.registerPathVariable("org", "org");
      operationDef.registerPathVariable("sddc", "sddc");
      operationDef.registerRequestParam("edgeType", "edge_type");
      operationDef.registerRequestParam("prevEdgeId", "prev_edge_id");
      operationDef.registerRequestParam("startIndex", "start_index");
      operationDef.registerRequestParam("pageSize", "page_size");
      operationDef.registerRequestParam("sortOrderAscending", "sort_order_ascending");
      operationDef.registerRequestParam("sortBy", "sort_by");
      operationDef.registerRequestParam("filter", "filter");
      operationDef.registerRequestParam("LDRname", "ld_rname");
      return operationDef;
   }

   static {
      __operationDefs = Arrays.asList(__getDef);
   }
}
