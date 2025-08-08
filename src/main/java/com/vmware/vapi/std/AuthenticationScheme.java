package com.vmware.vapi.std;

import com.vmware.vapi.bindings.StaticStructure;
import com.vmware.vapi.bindings.Structure;
import com.vmware.vapi.bindings.type.StructType;
import com.vmware.vapi.client.exception.BindingsException;
import com.vmware.vapi.data.DataValue;
import com.vmware.vapi.data.StructValue;
import com.vmware.vapi.internal.bindings.BindingsUtil;
import java.io.Serializable;
import java.util.Set;
import org.apache.commons.lang.Validate;

public final class AuthenticationScheme implements Serializable, StaticStructure {
   private static final long serialVersionUID = 1L;
   public static final String NO_AUTHENTICATION = "com.vmware.vapi.std.security.no_authentication";
   public static final String SAML_BEARER_TOKEN = "com.vmware.vapi.std.security.saml_bearer_token";
   public static final String SAML_HOK_TOKEN = "com.vmware.vapi.std.security.saml_hok_token";
   public static final String SESSION_ID = "com.vmware.vapi.std.security.session_id";
   public static final String USER_PASSWORD = "com.vmware.vapi.std.security.user_pass";
   public static final String OAUTH_ACCESS_TOKEN = "com.vmware.vapi.std.security.oauth";
   protected final StructValue __dynamicStructureFields;

   public AuthenticationScheme() {
      this(createEmptyStructValue());
   }

   protected AuthenticationScheme(StructValue __dynamicStructureFields) {
      Validate.notNull(__dynamicStructureFields);
      this.__dynamicStructureFields = __dynamicStructureFields;
   }

   public StructType _getType() {
      return StructDefinitions.authenticationScheme;
   }

   public StructValue _getDataValue() {
      StructValue dataValue = this.__dynamicStructureFields.copy();
      this._updateDataValue(dataValue);
      return dataValue;
   }

   protected void _updateDataValue(StructValue structValue) {
   }

   public void _validate() {
      this._getType().validate(this._getDataValue());
   }

   public boolean equals(Object obj) {
      return BindingsUtil.areEqual(this, obj);
   }

   public int hashCode() {
      return BindingsUtil.computeHashCode(this);
   }

   public String toString() {
      return BindingsUtil.convertToString(this, this.__dynamicStructureFields);
   }

   public boolean _hasTypeNameOf(Class<? extends Structure> clazz) {
      return BindingsUtil.hasTypeNameOf(this.__dynamicStructureFields, clazz);
   }

   public <T extends Structure> T _convertTo(Class<T> clazz) {
      return BindingsUtil.convertTo(this, clazz);
   }

   public void _setDynamicField(String fieldName, DataValue fieldValue) {
      if (this._getType().getFieldNames().contains(fieldName)) {
         throw new BindingsException("The structure contains static field with name " + fieldName);
      } else {
         this.__dynamicStructureFields.setField(fieldName, fieldValue);
      }
   }

   public DataValue _getDynamicField(String fieldName) {
      if (!this.__dynamicStructureFields.getFieldNames().contains(fieldName)) {
         throw new BindingsException("The structure doesn't contain dynamic field with name " + fieldName);
      } else {
         return this.__dynamicStructureFields.getField(fieldName);
      }
   }

   public Set<String> _getDynamicFieldNames() {
      return this.__dynamicStructureFields.getFieldNames();
   }

   public static StructType _getClassType() {
      return StructDefinitions.authenticationScheme;
   }

   public String _getCanonicalName() {
      return this.__dynamicStructureFields.getName();
   }

   public static String _getCanonicalTypeName() {
      return _getClassType().getName();
   }

   public static AuthenticationScheme _newInstance(StructValue structValue) {
      return new AuthenticationScheme(structValue);
   }

   private static StructValue createEmptyStructValue() {
      return new StructValue(StructDefinitions.authenticationScheme.getName());
   }

   public static final class Builder {
      public AuthenticationScheme build() {
         AuthenticationScheme result = new AuthenticationScheme();
         return result;
      }
   }
}
