package com.vmware.vapi.std.errors;

import com.vmware.vapi.bindings.type.BooleanType;
import com.vmware.vapi.bindings.type.DynamicStructType;
import com.vmware.vapi.bindings.type.ErrorType;
import com.vmware.vapi.bindings.type.ListType;
import com.vmware.vapi.bindings.type.OptionalType;
import com.vmware.vapi.bindings.type.StringType;
import com.vmware.vapi.bindings.type.StructType;
import com.vmware.vapi.bindings.type.Type;
import com.vmware.vapi.bindings.type.TypeReference;
import com.vmware.vapi.internal.data.ConstraintValidator;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public class StructDefinitions {
   public static final ErrorType alreadyExists = alreadyExistsInit();
   public static final ErrorType alreadyInDesiredState = alreadyInDesiredStateInit();
   public static final StructType argumentLocations = argumentLocationsInit();
   public static final ErrorType canceled = canceledInit();
   public static final ErrorType concurrentChange = concurrentChangeInit();
   public static final ErrorType error = errorInit();
   public static final ErrorType featureInUse = featureInUseInit();
   public static final StructType fileLocations = fileLocationsInit();
   public static final ErrorType internalServerError = internalServerErrorInit();
   public static final ErrorType invalidArgument = invalidArgumentInit();
   public static final ErrorType invalidElementConfiguration = invalidElementConfigurationInit();
   public static final ErrorType invalidElementType = invalidElementTypeInit();
   public static final ErrorType invalidRequest = invalidRequestInit();
   public static final ErrorType notAllowedInCurrentState = notAllowedInCurrentStateInit();
   public static final ErrorType notFound = notFoundInit();
   public static final ErrorType operationNotFound = operationNotFoundInit();
   public static final ErrorType resourceBusy = resourceBusyInit();
   public static final ErrorType resourceInUse = resourceInUseInit();
   public static final ErrorType resourceInaccessible = resourceInaccessibleInit();
   public static final ErrorType serviceUnavailable = serviceUnavailableInit();
   public static final ErrorType timedOut = timedOutInit();
   public static final StructType transientIndication = transientIndicationInit();
   public static final ErrorType unableToAllocateResource = unableToAllocateResourceInit();
   public static final ErrorType unauthenticated = unauthenticatedInit();
   public static final ErrorType unauthorized = unauthorizedInit();
   public static final ErrorType unexpectedInput = unexpectedInputInit();
   public static final ErrorType unsupported = unsupportedInit();

   private static ErrorType alreadyExistsInit() {
      StructType.FieldNameDetails details = null;
      Map<String, Type> fields = new LinkedHashMap();
      Map<String, StructType.FieldNameDetails> fieldNameDetails = new HashMap();
      fields.put("messages", new ListType(new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.StructDefinitions.localizableMessage;
         }
      }));
      details = new StructType.FieldNameDetails("messages", "messages", "getMessages", "setMessages");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("data", new OptionalType(new DynamicStructType()));
      details = new StructType.FieldNameDetails("data", "data", "getData", "setData");
      fieldNameDetails.put(details.getCanonicalName(), details);
      return new ErrorType("com.vmware.vapi.std.errors.already_exists", fields, AlreadyExists.class, fieldNameDetails);
   }

   private static ErrorType alreadyInDesiredStateInit() {
      StructType.FieldNameDetails details = null;
      Map<String, Type> fields = new LinkedHashMap();
      Map<String, StructType.FieldNameDetails> fieldNameDetails = new HashMap();
      fields.put("messages", new ListType(new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.StructDefinitions.localizableMessage;
         }
      }));
      details = new StructType.FieldNameDetails("messages", "messages", "getMessages", "setMessages");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("data", new OptionalType(new DynamicStructType()));
      details = new StructType.FieldNameDetails("data", "data", "getData", "setData");
      fieldNameDetails.put(details.getCanonicalName(), details);
      return new ErrorType("com.vmware.vapi.std.errors.already_in_desired_state", fields, AlreadyInDesiredState.class, fieldNameDetails);
   }

   private static StructType argumentLocationsInit() {
      StructType.FieldNameDetails details = null;
      List<ConstraintValidator> validators = null;
      Map<String, Type> fields = new LinkedHashMap();
      Map<String, StructType.FieldNameDetails> fieldNameDetails = new HashMap();
      fields.put("primary", new StringType());
      details = new StructType.FieldNameDetails("primary", "primary", "getPrimary", "setPrimary");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("secondary", new ListType(new StringType()));
      details = new StructType.FieldNameDetails("secondary", "secondary", "getSecondary", "setSecondary");
      fieldNameDetails.put(details.getCanonicalName(), details);
      return new StructType("com.vmware.vapi.std.errors.argument_locations", fields, ArgumentLocations.class, (List)validators, false, (List)null, fieldNameDetails);
   }

   private static ErrorType canceledInit() {
      StructType.FieldNameDetails details = null;
      Map<String, Type> fields = new LinkedHashMap();
      Map<String, StructType.FieldNameDetails> fieldNameDetails = new HashMap();
      fields.put("messages", new ListType(new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.StructDefinitions.localizableMessage;
         }
      }));
      details = new StructType.FieldNameDetails("messages", "messages", "getMessages", "setMessages");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("data", new OptionalType(new DynamicStructType()));
      details = new StructType.FieldNameDetails("data", "data", "getData", "setData");
      fieldNameDetails.put(details.getCanonicalName(), details);
      return new ErrorType("com.vmware.vapi.std.errors.canceled", fields, Canceled.class, fieldNameDetails);
   }

   private static ErrorType concurrentChangeInit() {
      StructType.FieldNameDetails details = null;
      Map<String, Type> fields = new LinkedHashMap();
      Map<String, StructType.FieldNameDetails> fieldNameDetails = new HashMap();
      fields.put("messages", new ListType(new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.StructDefinitions.localizableMessage;
         }
      }));
      details = new StructType.FieldNameDetails("messages", "messages", "getMessages", "setMessages");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("data", new OptionalType(new DynamicStructType()));
      details = new StructType.FieldNameDetails("data", "data", "getData", "setData");
      fieldNameDetails.put(details.getCanonicalName(), details);
      return new ErrorType("com.vmware.vapi.std.errors.concurrent_change", fields, ConcurrentChange.class, fieldNameDetails);
   }

   private static ErrorType errorInit() {
      StructType.FieldNameDetails details = null;
      Map<String, Type> fields = new LinkedHashMap();
      Map<String, StructType.FieldNameDetails> fieldNameDetails = new HashMap();
      fields.put("messages", new ListType(new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.StructDefinitions.localizableMessage;
         }
      }));
      details = new StructType.FieldNameDetails("messages", "messages", "getMessages", "setMessages");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("data", new OptionalType(new DynamicStructType()));
      details = new StructType.FieldNameDetails("data", "data", "getData", "setData");
      fieldNameDetails.put(details.getCanonicalName(), details);
      return new ErrorType("com.vmware.vapi.std.errors.error", fields, Error.class, fieldNameDetails);
   }

   private static ErrorType featureInUseInit() {
      StructType.FieldNameDetails details = null;
      Map<String, Type> fields = new LinkedHashMap();
      Map<String, StructType.FieldNameDetails> fieldNameDetails = new HashMap();
      fields.put("messages", new ListType(new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.StructDefinitions.localizableMessage;
         }
      }));
      details = new StructType.FieldNameDetails("messages", "messages", "getMessages", "setMessages");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("data", new OptionalType(new DynamicStructType()));
      details = new StructType.FieldNameDetails("data", "data", "getData", "setData");
      fieldNameDetails.put(details.getCanonicalName(), details);
      return new ErrorType("com.vmware.vapi.std.errors.feature_in_use", fields, FeatureInUse.class, fieldNameDetails);
   }

   private static StructType fileLocationsInit() {
      StructType.FieldNameDetails details = null;
      List<ConstraintValidator> validators = null;
      Map<String, Type> fields = new LinkedHashMap();
      Map<String, StructType.FieldNameDetails> fieldNameDetails = new HashMap();
      fields.put("primary", new StringType());
      details = new StructType.FieldNameDetails("primary", "primary", "getPrimary", "setPrimary");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("secondary", new ListType(new StringType()));
      details = new StructType.FieldNameDetails("secondary", "secondary", "getSecondary", "setSecondary");
      fieldNameDetails.put(details.getCanonicalName(), details);
      return new StructType("com.vmware.vapi.std.errors.file_locations", fields, FileLocations.class, (List)validators, false, (List)null, fieldNameDetails);
   }

   private static ErrorType internalServerErrorInit() {
      StructType.FieldNameDetails details = null;
      Map<String, Type> fields = new LinkedHashMap();
      Map<String, StructType.FieldNameDetails> fieldNameDetails = new HashMap();
      fields.put("messages", new ListType(new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.StructDefinitions.localizableMessage;
         }
      }));
      details = new StructType.FieldNameDetails("messages", "messages", "getMessages", "setMessages");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("data", new OptionalType(new DynamicStructType()));
      details = new StructType.FieldNameDetails("data", "data", "getData", "setData");
      fieldNameDetails.put(details.getCanonicalName(), details);
      return new ErrorType("com.vmware.vapi.std.errors.internal_server_error", fields, InternalServerError.class, fieldNameDetails);
   }

   private static ErrorType invalidArgumentInit() {
      StructType.FieldNameDetails details = null;
      Map<String, Type> fields = new LinkedHashMap();
      Map<String, StructType.FieldNameDetails> fieldNameDetails = new HashMap();
      fields.put("messages", new ListType(new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.StructDefinitions.localizableMessage;
         }
      }));
      details = new StructType.FieldNameDetails("messages", "messages", "getMessages", "setMessages");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("data", new OptionalType(new DynamicStructType()));
      details = new StructType.FieldNameDetails("data", "data", "getData", "setData");
      fieldNameDetails.put(details.getCanonicalName(), details);
      return new ErrorType("com.vmware.vapi.std.errors.invalid_argument", fields, InvalidArgument.class, fieldNameDetails);
   }

   private static ErrorType invalidElementConfigurationInit() {
      StructType.FieldNameDetails details = null;
      Map<String, Type> fields = new LinkedHashMap();
      Map<String, StructType.FieldNameDetails> fieldNameDetails = new HashMap();
      fields.put("messages", new ListType(new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.StructDefinitions.localizableMessage;
         }
      }));
      details = new StructType.FieldNameDetails("messages", "messages", "getMessages", "setMessages");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("data", new OptionalType(new DynamicStructType()));
      details = new StructType.FieldNameDetails("data", "data", "getData", "setData");
      fieldNameDetails.put(details.getCanonicalName(), details);
      return new ErrorType("com.vmware.vapi.std.errors.invalid_element_configuration", fields, InvalidElementConfiguration.class, fieldNameDetails);
   }

   private static ErrorType invalidElementTypeInit() {
      StructType.FieldNameDetails details = null;
      Map<String, Type> fields = new LinkedHashMap();
      Map<String, StructType.FieldNameDetails> fieldNameDetails = new HashMap();
      fields.put("messages", new ListType(new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.StructDefinitions.localizableMessage;
         }
      }));
      details = new StructType.FieldNameDetails("messages", "messages", "getMessages", "setMessages");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("data", new OptionalType(new DynamicStructType()));
      details = new StructType.FieldNameDetails("data", "data", "getData", "setData");
      fieldNameDetails.put(details.getCanonicalName(), details);
      return new ErrorType("com.vmware.vapi.std.errors.invalid_element_type", fields, InvalidElementType.class, fieldNameDetails);
   }

   private static ErrorType invalidRequestInit() {
      StructType.FieldNameDetails details = null;
      Map<String, Type> fields = new LinkedHashMap();
      Map<String, StructType.FieldNameDetails> fieldNameDetails = new HashMap();
      fields.put("messages", new ListType(new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.StructDefinitions.localizableMessage;
         }
      }));
      details = new StructType.FieldNameDetails("messages", "messages", "getMessages", "setMessages");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("data", new OptionalType(new DynamicStructType()));
      details = new StructType.FieldNameDetails("data", "data", "getData", "setData");
      fieldNameDetails.put(details.getCanonicalName(), details);
      return new ErrorType("com.vmware.vapi.std.errors.invalid_request", fields, InvalidRequest.class, fieldNameDetails);
   }

   private static ErrorType notAllowedInCurrentStateInit() {
      StructType.FieldNameDetails details = null;
      Map<String, Type> fields = new LinkedHashMap();
      Map<String, StructType.FieldNameDetails> fieldNameDetails = new HashMap();
      fields.put("messages", new ListType(new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.StructDefinitions.localizableMessage;
         }
      }));
      details = new StructType.FieldNameDetails("messages", "messages", "getMessages", "setMessages");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("data", new OptionalType(new DynamicStructType()));
      details = new StructType.FieldNameDetails("data", "data", "getData", "setData");
      fieldNameDetails.put(details.getCanonicalName(), details);
      return new ErrorType("com.vmware.vapi.std.errors.not_allowed_in_current_state", fields, NotAllowedInCurrentState.class, fieldNameDetails);
   }

   private static ErrorType notFoundInit() {
      StructType.FieldNameDetails details = null;
      Map<String, Type> fields = new LinkedHashMap();
      Map<String, StructType.FieldNameDetails> fieldNameDetails = new HashMap();
      fields.put("messages", new ListType(new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.StructDefinitions.localizableMessage;
         }
      }));
      details = new StructType.FieldNameDetails("messages", "messages", "getMessages", "setMessages");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("data", new OptionalType(new DynamicStructType()));
      details = new StructType.FieldNameDetails("data", "data", "getData", "setData");
      fieldNameDetails.put(details.getCanonicalName(), details);
      return new ErrorType("com.vmware.vapi.std.errors.not_found", fields, NotFound.class, fieldNameDetails);
   }

   private static ErrorType operationNotFoundInit() {
      StructType.FieldNameDetails details = null;
      Map<String, Type> fields = new LinkedHashMap();
      Map<String, StructType.FieldNameDetails> fieldNameDetails = new HashMap();
      fields.put("messages", new ListType(new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.StructDefinitions.localizableMessage;
         }
      }));
      details = new StructType.FieldNameDetails("messages", "messages", "getMessages", "setMessages");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("data", new OptionalType(new DynamicStructType()));
      details = new StructType.FieldNameDetails("data", "data", "getData", "setData");
      fieldNameDetails.put(details.getCanonicalName(), details);
      return new ErrorType("com.vmware.vapi.std.errors.operation_not_found", fields, OperationNotFound.class, fieldNameDetails);
   }

   private static ErrorType resourceBusyInit() {
      StructType.FieldNameDetails details = null;
      Map<String, Type> fields = new LinkedHashMap();
      Map<String, StructType.FieldNameDetails> fieldNameDetails = new HashMap();
      fields.put("messages", new ListType(new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.StructDefinitions.localizableMessage;
         }
      }));
      details = new StructType.FieldNameDetails("messages", "messages", "getMessages", "setMessages");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("data", new OptionalType(new DynamicStructType()));
      details = new StructType.FieldNameDetails("data", "data", "getData", "setData");
      fieldNameDetails.put(details.getCanonicalName(), details);
      return new ErrorType("com.vmware.vapi.std.errors.resource_busy", fields, ResourceBusy.class, fieldNameDetails);
   }

   private static ErrorType resourceInUseInit() {
      StructType.FieldNameDetails details = null;
      Map<String, Type> fields = new LinkedHashMap();
      Map<String, StructType.FieldNameDetails> fieldNameDetails = new HashMap();
      fields.put("messages", new ListType(new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.StructDefinitions.localizableMessage;
         }
      }));
      details = new StructType.FieldNameDetails("messages", "messages", "getMessages", "setMessages");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("data", new OptionalType(new DynamicStructType()));
      details = new StructType.FieldNameDetails("data", "data", "getData", "setData");
      fieldNameDetails.put(details.getCanonicalName(), details);
      return new ErrorType("com.vmware.vapi.std.errors.resource_in_use", fields, ResourceInUse.class, fieldNameDetails);
   }

   private static ErrorType resourceInaccessibleInit() {
      StructType.FieldNameDetails details = null;
      Map<String, Type> fields = new LinkedHashMap();
      Map<String, StructType.FieldNameDetails> fieldNameDetails = new HashMap();
      fields.put("messages", new ListType(new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.StructDefinitions.localizableMessage;
         }
      }));
      details = new StructType.FieldNameDetails("messages", "messages", "getMessages", "setMessages");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("data", new OptionalType(new DynamicStructType()));
      details = new StructType.FieldNameDetails("data", "data", "getData", "setData");
      fieldNameDetails.put(details.getCanonicalName(), details);
      return new ErrorType("com.vmware.vapi.std.errors.resource_inaccessible", fields, ResourceInaccessible.class, fieldNameDetails);
   }

   private static ErrorType serviceUnavailableInit() {
      StructType.FieldNameDetails details = null;
      Map<String, Type> fields = new LinkedHashMap();
      Map<String, StructType.FieldNameDetails> fieldNameDetails = new HashMap();
      fields.put("messages", new ListType(new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.StructDefinitions.localizableMessage;
         }
      }));
      details = new StructType.FieldNameDetails("messages", "messages", "getMessages", "setMessages");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("data", new OptionalType(new DynamicStructType()));
      details = new StructType.FieldNameDetails("data", "data", "getData", "setData");
      fieldNameDetails.put(details.getCanonicalName(), details);
      return new ErrorType("com.vmware.vapi.std.errors.service_unavailable", fields, ServiceUnavailable.class, fieldNameDetails);
   }

   private static ErrorType timedOutInit() {
      StructType.FieldNameDetails details = null;
      Map<String, Type> fields = new LinkedHashMap();
      Map<String, StructType.FieldNameDetails> fieldNameDetails = new HashMap();
      fields.put("messages", new ListType(new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.StructDefinitions.localizableMessage;
         }
      }));
      details = new StructType.FieldNameDetails("messages", "messages", "getMessages", "setMessages");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("data", new OptionalType(new DynamicStructType()));
      details = new StructType.FieldNameDetails("data", "data", "getData", "setData");
      fieldNameDetails.put(details.getCanonicalName(), details);
      return new ErrorType("com.vmware.vapi.std.errors.timed_out", fields, TimedOut.class, fieldNameDetails);
   }

   private static StructType transientIndicationInit() {
      StructType.FieldNameDetails details = null;
      List<ConstraintValidator> validators = null;
      Map<String, Type> fields = new LinkedHashMap();
      Map<String, StructType.FieldNameDetails> fieldNameDetails = new HashMap();
      fields.put("is_transient", new BooleanType());
      details = new StructType.FieldNameDetails("is_transient", "isTransient", "getIsTransient", "setIsTransient");
      fieldNameDetails.put(details.getCanonicalName(), details);
      return new StructType("com.vmware.vapi.std.errors.transient_indication", fields, TransientIndication.class, (List)validators, false, (List)null, fieldNameDetails);
   }

   private static ErrorType unableToAllocateResourceInit() {
      StructType.FieldNameDetails details = null;
      Map<String, Type> fields = new LinkedHashMap();
      Map<String, StructType.FieldNameDetails> fieldNameDetails = new HashMap();
      fields.put("messages", new ListType(new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.StructDefinitions.localizableMessage;
         }
      }));
      details = new StructType.FieldNameDetails("messages", "messages", "getMessages", "setMessages");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("data", new OptionalType(new DynamicStructType()));
      details = new StructType.FieldNameDetails("data", "data", "getData", "setData");
      fieldNameDetails.put(details.getCanonicalName(), details);
      return new ErrorType("com.vmware.vapi.std.errors.unable_to_allocate_resource", fields, UnableToAllocateResource.class, fieldNameDetails);
   }

   private static ErrorType unauthenticatedInit() {
      StructType.FieldNameDetails details = null;
      Map<String, Type> fields = new LinkedHashMap();
      Map<String, StructType.FieldNameDetails> fieldNameDetails = new HashMap();
      fields.put("messages", new ListType(new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.StructDefinitions.localizableMessage;
         }
      }));
      details = new StructType.FieldNameDetails("messages", "messages", "getMessages", "setMessages");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("data", new OptionalType(new DynamicStructType()));
      details = new StructType.FieldNameDetails("data", "data", "getData", "setData");
      fieldNameDetails.put(details.getCanonicalName(), details);
      return new ErrorType("com.vmware.vapi.std.errors.unauthenticated", fields, Unauthenticated.class, fieldNameDetails);
   }

   private static ErrorType unauthorizedInit() {
      StructType.FieldNameDetails details = null;
      Map<String, Type> fields = new LinkedHashMap();
      Map<String, StructType.FieldNameDetails> fieldNameDetails = new HashMap();
      fields.put("messages", new ListType(new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.StructDefinitions.localizableMessage;
         }
      }));
      details = new StructType.FieldNameDetails("messages", "messages", "getMessages", "setMessages");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("data", new OptionalType(new DynamicStructType()));
      details = new StructType.FieldNameDetails("data", "data", "getData", "setData");
      fieldNameDetails.put(details.getCanonicalName(), details);
      return new ErrorType("com.vmware.vapi.std.errors.unauthorized", fields, Unauthorized.class, fieldNameDetails);
   }

   private static ErrorType unexpectedInputInit() {
      StructType.FieldNameDetails details = null;
      Map<String, Type> fields = new LinkedHashMap();
      Map<String, StructType.FieldNameDetails> fieldNameDetails = new HashMap();
      fields.put("messages", new ListType(new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.StructDefinitions.localizableMessage;
         }
      }));
      details = new StructType.FieldNameDetails("messages", "messages", "getMessages", "setMessages");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("data", new OptionalType(new DynamicStructType()));
      details = new StructType.FieldNameDetails("data", "data", "getData", "setData");
      fieldNameDetails.put(details.getCanonicalName(), details);
      return new ErrorType("com.vmware.vapi.std.errors.unexpected_input", fields, UnexpectedInput.class, fieldNameDetails);
   }

   private static ErrorType unsupportedInit() {
      StructType.FieldNameDetails details = null;
      Map<String, Type> fields = new LinkedHashMap();
      Map<String, StructType.FieldNameDetails> fieldNameDetails = new HashMap();
      fields.put("messages", new ListType(new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.StructDefinitions.localizableMessage;
         }
      }));
      details = new StructType.FieldNameDetails("messages", "messages", "getMessages", "setMessages");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("data", new OptionalType(new DynamicStructType()));
      details = new StructType.FieldNameDetails("data", "data", "getData", "setData");
      fieldNameDetails.put(details.getCanonicalName(), details);
      return new ErrorType("com.vmware.vapi.std.errors.unsupported", fields, Unsupported.class, fieldNameDetails);
   }
}
