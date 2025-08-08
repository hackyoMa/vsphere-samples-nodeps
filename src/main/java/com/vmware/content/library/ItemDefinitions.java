package com.vmware.content.library;

import com.vmware.vapi.bindings.type.BooleanType;
import com.vmware.vapi.bindings.type.IdType;
import com.vmware.vapi.bindings.type.ListType;
import com.vmware.vapi.bindings.type.OptionalType;
import com.vmware.vapi.bindings.type.StringType;
import com.vmware.vapi.bindings.type.StructType;
import com.vmware.vapi.bindings.type.Type;
import com.vmware.vapi.bindings.type.TypeReference;
import com.vmware.vapi.bindings.type.VoidType;
import com.vmware.vapi.data.StructValue;
import com.vmware.vapi.internal.data.ConstraintValidator;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public class ItemDefinitions {
   public static final StructType findSpec = findSpecInit();
   public static final StructType __copyInput = __copyInputInit();
   public static final Type __copyOutput = new IdType("com.vmware.content.library.Item");
   public static final StructType __createInput = __createInputInit();
   public static final Type __createOutput = new IdType("com.vmware.content.library.Item");
   public static final StructType __deleteInput = __deleteInputInit();
   public static final Type __deleteOutput = new VoidType();
   public static final StructType __getInput = __getInputInit();
   public static final Type __getOutput = new TypeReference<StructType>() {
      public StructType resolve() {
         return StructDefinitions.itemModel;
      }
   };
   public static final StructType __listInput = __listInputInit();
   public static final Type __listOutput = new ListType(new IdType("com.vmware.content.library.Item"));
   public static final StructType __findInput = __findInputInit();
   public static final Type __findOutput = new ListType(new IdType("com.vmware.content.library.Item"));
   public static final StructType __updateInput = __updateInputInit();
   public static final Type __updateOutput = new VoidType();

   private static StructType findSpecInit() {
      StructType.FieldNameDetails details = null;
      List<ConstraintValidator> validators = null;
      Map<String, Type> fields = new LinkedHashMap();
      Map<String, StructType.FieldNameDetails> fieldNameDetails = new HashMap();
      fields.put("name", new OptionalType(new StringType()));
      details = new StructType.FieldNameDetails("name", "name", "getName", "setName");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("library_id", new OptionalType(new IdType("com.vmware.content.Library")));
      details = new StructType.FieldNameDetails("library_id", "libraryId", "getLibraryId", "setLibraryId");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("source_id", new OptionalType(new IdType("com.vmware.content.library.Item")));
      details = new StructType.FieldNameDetails("source_id", "sourceId", "getSourceId", "setSourceId");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("type", new OptionalType(new StringType()));
      details = new StructType.FieldNameDetails("type", "type", "getType", "setType");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("cached", new OptionalType(new BooleanType()));
      details = new StructType.FieldNameDetails("cached", "cached", "getCached", "setCached");
      fieldNameDetails.put(details.getCanonicalName(), details);
      return new StructType("com.vmware.content.library.item.find_spec", fields, ItemTypes.FindSpec.class, (List)validators, false, (List)null, fieldNameDetails);
   }

   private static StructType __copyInputInit() {
      List<ConstraintValidator> validators = null;
      Map<String, Type> fields = new HashMap();
      fields.put("client_token", new OptionalType(new StringType()));
      fields.put("source_library_item_id", new IdType("com.vmware.content.library.Item"));
      fields.put("destination_create_spec", new TypeReference<StructType>() {
         public StructType resolve() {
            return StructDefinitions.itemModel;
         }
      });
      return new StructType("operation-input", fields, StructValue.class, (List)validators, false, (List)null, (Map)null);
   }

   private static StructType __createInputInit() {
      List<ConstraintValidator> validators = null;
      Map<String, Type> fields = new HashMap();
      fields.put("client_token", new OptionalType(new StringType()));
      fields.put("create_spec", new TypeReference<StructType>() {
         public StructType resolve() {
            return StructDefinitions.itemModel;
         }
      });
      return new StructType("operation-input", fields, StructValue.class, (List)validators, false, (List)null, (Map)null);
   }

   private static StructType __deleteInputInit() {
      List<ConstraintValidator> validators = null;
      Map<String, Type> fields = new HashMap();
      fields.put("library_item_id", new IdType("com.vmware.content.library.Item"));
      return new StructType("operation-input", fields, StructValue.class, (List)validators, false, (List)null, (Map)null);
   }

   private static StructType __getInputInit() {
      List<ConstraintValidator> validators = null;
      Map<String, Type> fields = new HashMap();
      fields.put("library_item_id", new IdType("com.vmware.content.library.Item"));
      return new StructType("operation-input", fields, StructValue.class, (List)validators, false, (List)null, (Map)null);
   }

   private static StructType __listInputInit() {
      List<ConstraintValidator> validators = null;
      Map<String, Type> fields = new HashMap();
      fields.put("library_id", new IdType("com.vmware.content.Library"));
      return new StructType("operation-input", fields, StructValue.class, (List)validators, false, (List)null, (Map)null);
   }

   private static StructType __findInputInit() {
      List<ConstraintValidator> validators = null;
      Map<String, Type> fields = new HashMap();
      fields.put("spec", new TypeReference<StructType>() {
         public StructType resolve() {
            return ItemDefinitions.findSpec;
         }
      });
      return new StructType("operation-input", fields, StructValue.class, (List)validators, false, (List)null, (Map)null);
   }

   private static StructType __updateInputInit() {
      List<ConstraintValidator> validators = null;
      Map<String, Type> fields = new HashMap();
      fields.put("library_item_id", new IdType("com.vmware.content.library.Item"));
      fields.put("update_spec", new TypeReference<StructType>() {
         public StructType resolve() {
            return StructDefinitions.itemModel;
         }
      });
      return new StructType("operation-input", fields, StructValue.class, (List)validators, false, (List)null, (Map)null);
   }
}
