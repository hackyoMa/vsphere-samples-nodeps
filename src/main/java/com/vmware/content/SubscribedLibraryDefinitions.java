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

public class SubscribedLibraryDefinitions {
   public static final StructType probeResult = probeResultInit();
   public static final StructType __createInput = __createInputInit();
   public static final com.vmware.vapi.bindings.type.Type __createOutput = new IdType("com.vmware.content.Library");
   public static final StructType __deleteInput = __deleteInputInit();
   public static final com.vmware.vapi.bindings.type.Type __deleteOutput = new VoidType();
   public static final StructType __evictInput = __evictInputInit();
   public static final com.vmware.vapi.bindings.type.Type __evictOutput = new VoidType();
   public static final StructType __getInput = __getInputInit();
   public static final com.vmware.vapi.bindings.type.Type __getOutput = new TypeReference<StructType>() {
      public StructType resolve() {
         return StructDefinitions.libraryModel;
      }
   };
   public static final StructType __listInput = __listInputInit();
   public static final com.vmware.vapi.bindings.type.Type __listOutput = new ListType(new IdType("com.vmware.content.Library"));
   public static final StructType __syncInput = __syncInputInit();
   public static final com.vmware.vapi.bindings.type.Type __syncOutput = new VoidType();
   public static final StructType __updateInput = __updateInputInit();
   public static final com.vmware.vapi.bindings.type.Type __updateOutput = new VoidType();
   public static final StructType __probeInput = __probeInputInit();
   public static final com.vmware.vapi.bindings.type.Type __probeOutput = new TypeReference<StructType>() {
      public StructType resolve() {
         return SubscribedLibraryDefinitions.probeResult;
      }
   };

   private static StructType probeResultInit() {
      StructType.FieldNameDetails details = null;
      List<ConstraintValidator> validators = null;
      Map<String, com.vmware.vapi.bindings.type.Type> fields = new LinkedHashMap();
      Map<String, StructType.FieldNameDetails> fieldNameDetails = new HashMap();
      fields.put("status", new EnumType("com.vmware.content.subscribed_library.probe_result.status", SubscribedLibraryTypes.ProbeResult.Status.class));
      details = new StructType.FieldNameDetails("status", "status", "getStatus", "setStatus");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("ssl_thumbprint", new OptionalType(new StringType()));
      details = new StructType.FieldNameDetails("ssl_thumbprint", "sslThumbprint", "getSslThumbprint", "setSslThumbprint");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("error_messages", new ListType(new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.StructDefinitions.localizableMessage;
         }
      }));
      details = new StructType.FieldNameDetails("error_messages", "errorMessages", "getErrorMessages", "setErrorMessages");
      fieldNameDetails.put(details.getCanonicalName(), details);
      return new StructType("com.vmware.content.subscribed_library.probe_result", fields, SubscribedLibraryTypes.ProbeResult.class, (List)validators, false, (List)null, fieldNameDetails);
   }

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

   private static StructType __evictInputInit() {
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

   private static StructType __syncInputInit() {
      List<ConstraintValidator> validators = null;
      Map<String, com.vmware.vapi.bindings.type.Type> fields = new HashMap();
      fields.put("library_id", new IdType("com.vmware.content.Library"));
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

   private static StructType __probeInputInit() {
      List<ConstraintValidator> validators = null;
      Map<String, com.vmware.vapi.bindings.type.Type> fields = new HashMap();
      fields.put("subscription_info", new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.content.library.StructDefinitions.subscriptionInfo;
         }
      });
      return new StructType("operation-input", fields, StructValue.class, (List)validators, false, (List)null, (Map)null);
   }
}
