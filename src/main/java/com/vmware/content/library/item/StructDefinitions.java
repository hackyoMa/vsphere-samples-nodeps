package com.vmware.content.library.item;

import com.vmware.vapi.bindings.type.DateTimeType;
import com.vmware.vapi.bindings.type.EnumType;
import com.vmware.vapi.bindings.type.IdType;
import com.vmware.vapi.bindings.type.IntegerType;
import com.vmware.vapi.bindings.type.OptionalType;
import com.vmware.vapi.bindings.type.StringType;
import com.vmware.vapi.bindings.type.StructType;
import com.vmware.vapi.bindings.type.Type;
import com.vmware.vapi.bindings.type.TypeReference;
import com.vmware.vapi.bindings.type.UriType;
import com.vmware.vapi.internal.data.ConstraintValidator;
import java.util.Arrays;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public class StructDefinitions {
   public static final StructType downloadSessionModel = downloadSessionModelInit();
   public static final StructType transferEndpoint = transferEndpointInit();
   public static final StructType updateSessionModel = updateSessionModelInit();

   private static StructType downloadSessionModelInit() {
      StructType.FieldNameDetails details = null;
      List<ConstraintValidator> validators = null;
      Map<String, Type> fields = new LinkedHashMap();
      Map<String, StructType.FieldNameDetails> fieldNameDetails = new HashMap();
      fields.put("id", new OptionalType(new IdType("com.vmware.content.library.item.DownloadSession")));
      details = new StructType.FieldNameDetails("id", "id", "getId", "setId");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("library_item_id", new OptionalType(new IdType("com.vmware.content.library.Item")));
      details = new StructType.FieldNameDetails("library_item_id", "libraryItemId", "getLibraryItemId", "setLibraryItemId");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("library_item_content_version", new OptionalType(new StringType()));
      details = new StructType.FieldNameDetails("library_item_content_version", "libraryItemContentVersion", "getLibraryItemContentVersion", "setLibraryItemContentVersion");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("error_message", new OptionalType(new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.StructDefinitions.localizableMessage;
         }
      }));
      details = new StructType.FieldNameDetails("error_message", "errorMessage", "getErrorMessage", "setErrorMessage");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("client_progress", new OptionalType(new IntegerType()));
      details = new StructType.FieldNameDetails("client_progress", "clientProgress", "getClientProgress", "setClientProgress");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("state", new OptionalType(new EnumType("com.vmware.content.library.item.download_session_model.state", DownloadSessionModel.State.class)));
      details = new StructType.FieldNameDetails("state", "state", "getState", "setState");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("expiration_time", new OptionalType(new DateTimeType()));
      details = new StructType.FieldNameDetails("expiration_time", "expirationTime", "getExpirationTime", "setExpirationTime");
      fieldNameDetails.put(details.getCanonicalName(), details);
      return new StructType("com.vmware.content.library.item.download_session_model", fields, DownloadSessionModel.class, (List)validators, true, Arrays.asList("id"), fieldNameDetails);
   }

   private static StructType transferEndpointInit() {
      StructType.FieldNameDetails details = null;
      List<ConstraintValidator> validators = null;
      Map<String, Type> fields = new LinkedHashMap();
      Map<String, StructType.FieldNameDetails> fieldNameDetails = new HashMap();
      fields.put("uri", new UriType());
      details = new StructType.FieldNameDetails("uri", "uri", "getUri", "setUri");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("ssl_certificate_thumbprint", new OptionalType(new StringType()));
      details = new StructType.FieldNameDetails("ssl_certificate_thumbprint", "sslCertificateThumbprint", "getSslCertificateThumbprint", "setSslCertificateThumbprint");
      fieldNameDetails.put(details.getCanonicalName(), details);
      return new StructType("com.vmware.content.library.item.transfer_endpoint", fields, TransferEndpoint.class, (List)validators, false, (List)null, fieldNameDetails);
   }

   private static StructType updateSessionModelInit() {
      StructType.FieldNameDetails details = null;
      List<ConstraintValidator> validators = null;
      Map<String, Type> fields = new LinkedHashMap();
      Map<String, StructType.FieldNameDetails> fieldNameDetails = new HashMap();
      fields.put("id", new OptionalType(new IdType("com.vmware.content.library.item.UpdateSession")));
      details = new StructType.FieldNameDetails("id", "id", "getId", "setId");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("library_item_id", new OptionalType(new IdType("com.vmware.content.library.Item")));
      details = new StructType.FieldNameDetails("library_item_id", "libraryItemId", "getLibraryItemId", "setLibraryItemId");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("library_item_content_version", new OptionalType(new StringType()));
      details = new StructType.FieldNameDetails("library_item_content_version", "libraryItemContentVersion", "getLibraryItemContentVersion", "setLibraryItemContentVersion");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("error_message", new OptionalType(new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.StructDefinitions.localizableMessage;
         }
      }));
      details = new StructType.FieldNameDetails("error_message", "errorMessage", "getErrorMessage", "setErrorMessage");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("client_progress", new OptionalType(new IntegerType()));
      details = new StructType.FieldNameDetails("client_progress", "clientProgress", "getClientProgress", "setClientProgress");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("state", new OptionalType(new EnumType("com.vmware.content.library.item.update_session_model.state", UpdateSessionModel.State.class)));
      details = new StructType.FieldNameDetails("state", "state", "getState", "setState");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("expiration_time", new OptionalType(new DateTimeType()));
      details = new StructType.FieldNameDetails("expiration_time", "expirationTime", "getExpirationTime", "setExpirationTime");
      fieldNameDetails.put(details.getCanonicalName(), details);
      return new StructType("com.vmware.content.library.item.update_session_model", fields, UpdateSessionModel.class, (List)validators, true, Arrays.asList("id"), fieldNameDetails);
   }
}
