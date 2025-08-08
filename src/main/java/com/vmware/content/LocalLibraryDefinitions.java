package com.vmware.content;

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
import java.util.List;
import java.util.Map;

public class LocalLibraryDefinitions {
   public static final StructType __createInput = __createInputInit();
   public static final com.vmware.vapi.bindings.type.Type __createOutput = new IdType("com.vmware.content.Library");
   public static final StructType __deleteInput = __deleteInputInit();
   public static final com.vmware.vapi.bindings.type.Type __deleteOutput = new VoidType();
   public static final StructType __getInput = __getInputInit();
   public static final com.vmware.vapi.bindings.type.Type __getOutput = new TypeReference<StructType>() {
      public StructType resolve() {
         return StructDefinitions.libraryModel;
      }
   };
   public static final StructType __listInput = __listInputInit();
   public static final com.vmware.vapi.bindings.type.Type __listOutput = new ListType(new IdType("com.vmware.content.Library"));
   public static final StructType __updateInput = __updateInputInit();
   public static final com.vmware.vapi.bindings.type.Type __updateOutput = new VoidType();

   private static StructType __createInputInit() {
      List<ConstraintValidator> validators = null;
      Map<String, com.vmware.vapi.bindings.type.Type> fields = new HashMap();
      fields.put("client_token", new OptionalType(new StringType()));
      fields.put("create_spec", new TypeReference<StructType>() {
         public StructType resolve() {
            return StructDefinitions.libraryModel;
         }
      });
      return new StructType("operation-input", fields, StructValue.class, (List)validators, false, (List)null, (Map)null);
   }

   private static StructType __deleteInputInit() {
      List<ConstraintValidator> validators = null;
      Map<String, com.vmware.vapi.bindings.type.Type> fields = new HashMap();
      fields.put("library_id", new IdType("com.vmware.content.Library"));
      return new StructType("operation-input", fields, StructValue.class, (List)validators, false, (List)null, (Map)null);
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
