package com.vmware.content;

import com.vmware.vapi.bindings.type.EnumType;
import com.vmware.vapi.bindings.type.IdType;
import com.vmware.vapi.bindings.type.ListType;
import com.vmware.vapi.bindings.type.OptionalType;
import com.vmware.vapi.bindings.type.StringType;
import com.vmware.vapi.bindings.type.StructType;
import com.vmware.vapi.bindings.type.TypeReference;
import com.vmware.vapi.bindings.type.VoidType;
import com.vmware.vapi.data.StructValue;
import com.vmware.vapi.internal.data.ConstraintValidator;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public class LibraryDefinitions {
   public static final StructType findSpec = findSpecInit();
   public static final StructType __getInput = __getInputInit();
   public static final com.vmware.vapi.bindings.type.Type __getOutput = new TypeReference<StructType>() {
      public StructType resolve() {
         return StructDefinitions.libraryModel;
      }
   };
   public static final StructType __listInput = __listInputInit();
   public static final com.vmware.vapi.bindings.type.Type __listOutput = new ListType(new IdType("com.vmware.content.Library"));
   public static final StructType __findInput = __findInputInit();
   public static final com.vmware.vapi.bindings.type.Type __findOutput = new ListType(new IdType("com.vmware.content.Library"));
   public static final StructType __updateInput = __updateInputInit();
   public static final com.vmware.vapi.bindings.type.Type __updateOutput = new VoidType();

   private static StructType findSpecInit() {
      StructType.FieldNameDetails details = null;
      List<ConstraintValidator> validators = null;
      Map<String, com.vmware.vapi.bindings.type.Type> fields = new LinkedHashMap();
      Map<String, StructType.FieldNameDetails> fieldNameDetails = new HashMap();
      fields.put("name", new OptionalType(new StringType()));
      details = new StructType.FieldNameDetails("name", "name", "getName", "setName");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("type", new OptionalType(new EnumType("com.vmware.content.library_model.library_type", LibraryModel.LibraryType.class)));
      details = new StructType.FieldNameDetails("type", "type", "getType", "setType");
      fieldNameDetails.put(details.getCanonicalName(), details);
      return new StructType("com.vmware.content.library.find_spec", fields, LibraryTypes.FindSpec.class, (List)validators, false, (List)null, fieldNameDetails);
   }

   private static StructType __getInputInit() {
      List<ConstraintValidator> validators = null;
      Map<String, com.vmware.vapi.bindings.type.Type> fields = new HashMap();
      fields.put("library_id", new IdType("com.vmware.content.Library"));
      return new StructType("operation-input", fields, StructValue.class, (List)validators, false, (List)null, (Map)null);
   }

   private static StructType __listInputInit() {
      List<ConstraintValidator> validators = null;
      Map<String, com.vmware.vapi.bindings.type.Type> fields = new HashMap();
      return new StructType("operation-input", fields, StructValue.class, (List)validators, false, (List)null, (Map)null);
   }

   private static StructType __findInputInit() {
      List<ConstraintValidator> validators = null;
      Map<String, com.vmware.vapi.bindings.type.Type> fields = new HashMap();
      fields.put("spec", new TypeReference<StructType>() {
         public StructType resolve() {
            return LibraryDefinitions.findSpec;
         }
      });
      return new StructType("operation-input", fields, StructValue.class, (List)validators, false, (List)null, (Map)null);
   }

   private static StructType __updateInputInit() {
      List<ConstraintValidator> validators = null;
      Map<String, com.vmware.vapi.bindings.type.Type> fields = new HashMap();
      fields.put("library_id", new IdType("com.vmware.content.Library"));
      fields.put("update_spec", new TypeReference<StructType>() {
         public StructType resolve() {
            return StructDefinitions.libraryModel;
         }
      });
      return new StructType("operation-input", fields, StructValue.class, (List)validators, false, (List)null, (Map)null);
   }
}
