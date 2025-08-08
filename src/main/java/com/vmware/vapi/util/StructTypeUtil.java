package com.vmware.vapi.util;

import com.vmware.vapi.bindings.type.StructType;
import com.vmware.vapi.std.errors.StructDefinitions;
import com.vmware.vapi.std.introspection.OperationDefinitions;
import com.vmware.vapi.std.introspection.ProviderDefinitions;
import com.vmware.vapi.std.introspection.ServiceDefinitions;
import java.util.Map;
import org.apache.commons.lang.Validate;

public final class StructTypeUtil {
   public static void populateCanonicalNameToStructTypeMap(Map<String, StructType> mapping) {
      Validate.notNull(mapping);
      add(mapping, "com.vmware.vapi.std.errors.already_exists", StructDefinitions.alreadyExists);
      add(mapping, "com.vmware.vapi.std.errors.already_in_desired_state", StructDefinitions.alreadyInDesiredState);
      add(mapping, "com.vmware.vapi.std.errors.argument_locations", StructDefinitions.argumentLocations);
      add(mapping, "com.vmware.vapi.std.errors.canceled", StructDefinitions.canceled);
      add(mapping, "com.vmware.vapi.std.errors.concurrent_change", StructDefinitions.concurrentChange);
      add(mapping, "com.vmware.vapi.std.errors.error", StructDefinitions.error);
      add(mapping, "com.vmware.vapi.std.errors.feature_in_use", StructDefinitions.featureInUse);
      add(mapping, "com.vmware.vapi.std.errors.file_locations", StructDefinitions.fileLocations);
      add(mapping, "com.vmware.vapi.std.errors.internal_server_error", StructDefinitions.internalServerError);
      add(mapping, "com.vmware.vapi.std.errors.invalid_argument", StructDefinitions.invalidArgument);
      add(mapping, "com.vmware.vapi.std.errors.invalid_element_configuration", StructDefinitions.invalidElementConfiguration);
      add(mapping, "com.vmware.vapi.std.errors.invalid_element_type", StructDefinitions.invalidElementType);
      add(mapping, "com.vmware.vapi.std.errors.invalid_request", StructDefinitions.invalidRequest);
      add(mapping, "com.vmware.vapi.std.errors.not_allowed_in_current_state", StructDefinitions.notAllowedInCurrentState);
      add(mapping, "com.vmware.vapi.std.errors.not_found", StructDefinitions.notFound);
      add(mapping, "com.vmware.vapi.std.errors.operation_not_found", StructDefinitions.operationNotFound);
      add(mapping, "com.vmware.vapi.std.errors.resource_busy", StructDefinitions.resourceBusy);
      add(mapping, "com.vmware.vapi.std.errors.resource_in_use", StructDefinitions.resourceInUse);
      add(mapping, "com.vmware.vapi.std.errors.resource_inaccessible", StructDefinitions.resourceInaccessible);
      add(mapping, "com.vmware.vapi.std.errors.service_unavailable", StructDefinitions.serviceUnavailable);
      add(mapping, "com.vmware.vapi.std.errors.timed_out", StructDefinitions.timedOut);
      add(mapping, "com.vmware.vapi.std.errors.transient_indication", StructDefinitions.transientIndication);
      add(mapping, "com.vmware.vapi.std.errors.unable_to_allocate_resource", StructDefinitions.unableToAllocateResource);
      add(mapping, "com.vmware.vapi.std.errors.unauthenticated", StructDefinitions.unauthenticated);
      add(mapping, "com.vmware.vapi.std.errors.unauthorized", StructDefinitions.unauthorized);
      add(mapping, "com.vmware.vapi.std.errors.unexpected_input", StructDefinitions.unexpectedInput);
      add(mapping, "com.vmware.vapi.std.errors.unsupported", StructDefinitions.unsupported);
      add(mapping, "com.vmware.vapi.std.interposition.invocation_request", com.vmware.vapi.std.interposition.StructDefinitions.invocationRequest);
      add(mapping, "com.vmware.vapi.std.interposition.invocation_result", com.vmware.vapi.std.interposition.StructDefinitions.invocationResult);
      add(mapping, "com.vmware.vapi.std.interposition.security_principal", com.vmware.vapi.std.interposition.StructDefinitions.securityPrincipal);
      add(mapping, "com.vmware.vapi.std.introspection.operation.data_definition", OperationDefinitions.dataDefinition);
      add(mapping, "com.vmware.vapi.std.introspection.operation.info", OperationDefinitions.info);
      add(mapping, "com.vmware.vapi.std.introspection.provider.info", ProviderDefinitions.info);
      add(mapping, "com.vmware.vapi.std.introspection.service.info", ServiceDefinitions.info);
      add(mapping, "com.vmware.vapi.std.authentication_scheme", com.vmware.vapi.std.StructDefinitions.authenticationScheme);
      add(mapping, "com.vmware.vapi.std.dynamic_ID", com.vmware.vapi.std.StructDefinitions.dynamicID);
      add(mapping, "com.vmware.vapi.std.localizable_message", com.vmware.vapi.std.StructDefinitions.localizableMessage);
   }

   private static void add(Map<String, StructType> mapping, String key, StructType structType) {
      if (mapping.containsKey(key)) {
         throw new IllegalArgumentException("Two structures with the same canonical name detected: " + key + ". Unable to populate the map.");
      } else {
         mapping.put(key, structType);
      }
   }
}
