package com.vmware.content.library.item;

import com.vmware.vapi.bindings.type.IdType;
import com.vmware.vapi.bindings.type.IntegerType;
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
import java.util.List;
import java.util.Map;

public class UpdateSessionDefinitions {
   public static final StructType __createInput = __createInputInit();
   public static final Type __createOutput = new IdType("com.vmware.content.library.item.UpdateSession");
   public static final StructType __getInput = __getInputInit();
   public static final Type __getOutput = new TypeReference<StructType>() {
      public StructType resolve() {
         return StructDefinitions.updateSessionModel;
      }
   };
   public static final StructType __listInput = __listInputInit();
   public static final Type __listOutput = new ListType(new IdType("com.vmware.content.library.item.UpdateSession"));
   public static final StructType __completeInput = __completeInputInit();
   public static final Type __completeOutput = new VoidType();
   public static final StructType __keepAliveInput = __keepAliveInputInit();
   public static final Type __keepAliveOutput = new VoidType();
   public static final StructType __cancelInput = __cancelInputInit();
   public static final Type __cancelOutput = new VoidType();
   public static final StructType __failInput = __failInputInit();
   public static final Type __failOutput = new VoidType();
   public static final StructType __deleteInput = __deleteInputInit();
   public static final Type __deleteOutput = new VoidType();

   private static StructType __createInputInit() {
      List<ConstraintValidator> validators = null;
      Map<String, Type> fields = new HashMap();
      fields.put("client_token", new OptionalType(new StringType()));
      fields.put("create_spec", new TypeReference<StructType>() {
         public StructType resolve() {
            return StructDefinitions.updateSessionModel;
         }
      });
      return new StructType("operation-input", fields, StructValue.class, (List)validators, false, (List)null, (Map)null);
   }

   private static StructType __getInputInit() {
      List<ConstraintValidator> validators = null;
      Map<String, Type> fields = new HashMap();
      fields.put("update_session_id", new IdType("com.vmware.content.library.item.UpdateSession"));
      return new StructType("operation-input", fields, StructValue.class, (List)validators, false, (List)null, (Map)null);
   }

   private static StructType __listInputInit() {
      List<ConstraintValidator> validators = null;
      Map<String, Type> fields = new HashMap();
      fields.put("library_item_id", new OptionalType(new IdType("com.vmware.content.library.item.UpdateSession")));
      return new StructType("operation-input", fields, StructValue.class, (List)validators, false, (List)null, (Map)null);
   }

   private static StructType __completeInputInit() {
      List<ConstraintValidator> validators = null;
      Map<String, Type> fields = new HashMap();
      fields.put("update_session_id", new IdType("com.vmware.content.library.item.UpdateSession"));
      return new StructType("operation-input", fields, StructValue.class, (List)validators, false, (List)null, (Map)null);
   }

   private static StructType __keepAliveInputInit() {
      List<ConstraintValidator> validators = null;
      Map<String, Type> fields = new HashMap();
      fields.put("update_session_id", new IdType("com.vmware.content.library.item.UpdateSession"));
      fields.put("client_progress", new OptionalType(new IntegerType()));
      return new StructType("operation-input", fields, StructValue.class, (List)validators, false, (List)null, (Map)null);
   }

   private static StructType __cancelInputInit() {
      List<ConstraintValidator> validators = null;
      Map<String, Type> fields = new HashMap();
      fields.put("update_session_id", new IdType("com.vmware.content.library.item.UpdateSession"));
      return new StructType("operation-input", fields, StructValue.class, (List)validators, false, (List)null, (Map)null);
   }

   private static StructType __failInputInit() {
      List<ConstraintValidator> validators = null;
      Map<String, Type> fields = new HashMap();
      fields.put("update_session_id", new IdType("com.vmware.content.library.item.UpdateSession"));
      fields.put("client_error_message", new StringType());
      return new StructType("operation-input", fields, StructValue.class, (List)validators, false, (List)null, (Map)null);
   }

   private static StructType __deleteInputInit() {
      List<ConstraintValidator> validators = null;
      Map<String, Type> fields = new HashMap();
      fields.put("update_session_id", new IdType("com.vmware.content.library.item.UpdateSession"));
      return new StructType("operation-input", fields, StructValue.class, (List)validators, false, (List)null, (Map)null);
   }
}
