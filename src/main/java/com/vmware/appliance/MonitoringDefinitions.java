package com.vmware.appliance;

import com.vmware.vapi.bindings.type.DateTimeType;
import com.vmware.vapi.bindings.type.EnumType;
import com.vmware.vapi.bindings.type.IdType;
import com.vmware.vapi.bindings.type.ListType;
import com.vmware.vapi.bindings.type.StringType;
import com.vmware.vapi.bindings.type.StructType;
import com.vmware.vapi.bindings.type.Type;
import com.vmware.vapi.bindings.type.TypeReference;
import com.vmware.vapi.data.StructValue;
import com.vmware.vapi.internal.bindings.OperationDef;
import com.vmware.vapi.internal.data.ConstraintValidator;
import java.util.Arrays;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public class MonitoringDefinitions {
   public static final StructType monitoredItemData = monitoredItemDataInit();
   public static final StructType monitoredItemDataRequest = monitoredItemDataRequestInit();
   public static final StructType monitoredItem = monitoredItemInit();
   public static final StructType __queryInput = __queryInputInit();
   public static final Type __queryOutput = new ListType(new TypeReference<StructType>() {
      public StructType resolve() {
         return MonitoringDefinitions.monitoredItemData;
      }
   });
   public static final OperationDef __queryDef = __queryDefInit();
   public static final StructType __listInput = __listInputInit();
   public static final Type __listOutput = new ListType(new TypeReference<StructType>() {
      public StructType resolve() {
         return MonitoringDefinitions.monitoredItem;
      }
   });
   public static final OperationDef __listDef = __listDefInit();
   public static final StructType __getInput = __getInputInit();
   public static final Type __getOutput = new TypeReference<StructType>() {
      public StructType resolve() {
         return MonitoringDefinitions.monitoredItem;
      }
   };
   public static final OperationDef __getDef = __getDefInit();
   public static final List<OperationDef> __operationDefs;

   private static StructType monitoredItemDataInit() {
      StructType.FieldNameDetails details = null;
      List<ConstraintValidator> validators = null;
      Map<String, Type> fields = new LinkedHashMap();
      Map<String, StructType.FieldNameDetails> fieldNameDetails = new HashMap();
      fields.put("name", new IdType("com.vmware.appliance.monitoring"));
      details = new StructType.FieldNameDetails("name", "name", "getName", "setName");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("interval", new EnumType("com.vmware.appliance.monitoring.interval_type", MonitoringTypes.IntervalType.class));
      details = new StructType.FieldNameDetails("interval", "interval", "getInterval", "setInterval");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("function", new EnumType("com.vmware.appliance.monitoring.function_type", MonitoringTypes.FunctionType.class));
      details = new StructType.FieldNameDetails("function", "function", "getFunction", "setFunction");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("start_time", new DateTimeType());
      details = new StructType.FieldNameDetails("start_time", "startTime", "getStartTime", "setStartTime");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("end_time", new DateTimeType());
      details = new StructType.FieldNameDetails("end_time", "endTime", "getEndTime", "setEndTime");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("data", new ListType(new StringType()));
      details = new StructType.FieldNameDetails("data", "data", "getData", "setData");
      fieldNameDetails.put(details.getCanonicalName(), details);
      return new StructType("com.vmware.appliance.monitoring.monitored_item_data", fields, MonitoringTypes.MonitoredItemData.class, (List)validators, false, (List)null, fieldNameDetails);
   }

   private static StructType monitoredItemDataRequestInit() {
      StructType.FieldNameDetails details = null;
      List<ConstraintValidator> validators = null;
      Map<String, Type> fields = new LinkedHashMap();
      Map<String, StructType.FieldNameDetails> fieldNameDetails = new HashMap();
      fields.put("names", new ListType(new IdType("com.vmware.appliance.monitoring")));
      details = new StructType.FieldNameDetails("names", "names", "getNames", "setNames");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("interval", new EnumType("com.vmware.appliance.monitoring.interval_type", MonitoringTypes.IntervalType.class));
      details = new StructType.FieldNameDetails("interval", "interval", "getInterval", "setInterval");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("function", new EnumType("com.vmware.appliance.monitoring.function_type", MonitoringTypes.FunctionType.class));
      details = new StructType.FieldNameDetails("function", "function", "getFunction", "setFunction");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("start_time", new DateTimeType());
      details = new StructType.FieldNameDetails("start_time", "startTime", "getStartTime", "setStartTime");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("end_time", new DateTimeType());
      details = new StructType.FieldNameDetails("end_time", "endTime", "getEndTime", "setEndTime");
      fieldNameDetails.put(details.getCanonicalName(), details);
      return new StructType("com.vmware.appliance.monitoring.monitored_item_data_request", fields, MonitoringTypes.MonitoredItemDataRequest.class, (List)validators, false, (List)null, fieldNameDetails);
   }

   private static StructType monitoredItemInit() {
      StructType.FieldNameDetails details = null;
      List<ConstraintValidator> validators = null;
      Map<String, Type> fields = new LinkedHashMap();
      Map<String, StructType.FieldNameDetails> fieldNameDetails = new HashMap();
      fields.put("id", new IdType("com.vmware.appliance.monitoring"));
      details = new StructType.FieldNameDetails("id", "id", "getId", "setId");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("name", new StringType());
      details = new StructType.FieldNameDetails("name", "name", "getName", "setName");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("units", new StringType());
      details = new StructType.FieldNameDetails("units", "units", "getUnits", "setUnits");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("category", new StringType());
      details = new StructType.FieldNameDetails("category", "category", "getCategory", "setCategory");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("instance", new StringType());
      details = new StructType.FieldNameDetails("instance", "instance", "getInstance", "setInstance");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("description", new StringType());
      details = new StructType.FieldNameDetails("description", "description", "getDescription", "setDescription");
      fieldNameDetails.put(details.getCanonicalName(), details);
      return new StructType("com.vmware.appliance.monitoring.monitored_item", fields, MonitoringTypes.MonitoredItem.class, (List)validators, false, (List)null, fieldNameDetails);
   }

   private static StructType __queryInputInit() {
      List<ConstraintValidator> validators = null;
      Map<String, Type> fields = new HashMap();
      fields.put("item", new TypeReference<StructType>() {
         public StructType resolve() {
            return MonitoringDefinitions.monitoredItemDataRequest;
         }
      });
      return new StructType("operation-input", fields, StructValue.class, (List)validators, false, (List)null, (Map)null);
   }

   private static OperationDef __queryDefInit() {
      OperationDef operationDef = new OperationDef("query", "/appliance/monitoring/query", "GET", (String)null, (String)null);
      return operationDef;
   }

   private static StructType __listInputInit() {
      List<ConstraintValidator> validators = null;
      Map<String, Type> fields = new HashMap();
      return new StructType("operation-input", fields, StructValue.class, (List)validators, false, (List)null, (Map)null);
   }

   private static OperationDef __listDefInit() {
      OperationDef operationDef = new OperationDef("list", "/appliance/monitoring", "GET", (String)null, (String)null);
      return operationDef;
   }

   private static StructType __getInputInit() {
      List<ConstraintValidator> validators = null;
      Map<String, Type> fields = new HashMap();
      fields.put("stat_id", new IdType("com.vmware.appliance.monitoring"));
      return new StructType("operation-input", fields, StructValue.class, (List)validators, false, (List)null, (Map)null);
   }

   private static OperationDef __getDefInit() {
      OperationDef operationDef = new OperationDef("get", "/appliance/monitoring/{stat_id}", "GET", (String)null, (String)null);
      operationDef.registerPathVariable("stat_id", "stat_id");
      return operationDef;
   }

   static {
      __operationDefs = Arrays.asList(__queryDef, __listDef, __getDef);
   }
}
