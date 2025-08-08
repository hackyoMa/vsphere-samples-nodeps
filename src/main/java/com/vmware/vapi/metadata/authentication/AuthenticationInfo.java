package com.vmware.vapi.metadata.authentication;

import com.vmware.vapi.bindings.ApiEnumeration;
import com.vmware.vapi.bindings.StaticStructure;
import com.vmware.vapi.bindings.Structure;
import com.vmware.vapi.bindings.type.StructType;
import com.vmware.vapi.client.exception.BindingsException;
import com.vmware.vapi.data.DataValue;
import com.vmware.vapi.data.StructValue;
import com.vmware.vapi.internal.bindings.BindingsUtil;
import java.io.Serializable;
import java.util.Map;
import java.util.Set;
import org.apache.commons.lang.Validate;

public final class AuthenticationInfo implements Serializable, StaticStructure {
   private static final long serialVersionUID = 1L;
   private AuthenticationInfo.SchemeType schemeType;
   private String sessionManager;
   private String scheme;
   protected final StructValue __dynamicStructureFields;

   public AuthenticationInfo() {
      this(createEmptyStructValue());
   }

   protected AuthenticationInfo(StructValue __dynamicStructureFields) {
      Validate.notNull(__dynamicStructureFields);
      this.__dynamicStructureFields = __dynamicStructureFields;
   }

   public AuthenticationInfo.SchemeType getSchemeType() {
      return this.schemeType;
   }

   public void setSchemeType(AuthenticationInfo.SchemeType schemeType) {
      this.schemeType = schemeType;
   }

   public String getSessionManager() {
      return this.sessionManager;
   }

   public void setSessionManager(String sessionManager) {
      this.sessionManager = sessionManager;
   }

   public String getScheme() {
      return this.scheme;
   }

   public void setScheme(String scheme) {
      this.scheme = scheme;
   }

   public StructType _getType() {
      return StructDefinitions.authenticationInfo;
   }

   public StructValue _getDataValue() {
      StructValue dataValue = this.__dynamicStructureFields.copy();
      this._updateDataValue(dataValue);
      return dataValue;
   }

   protected void _updateDataValue(StructValue structValue) {
      structValue.setField("scheme_type", BindingsUtil.toDataValue(this.schemeType, this._getType().getField("scheme_type")));
      structValue.setField("session_manager", BindingsUtil.toDataValue(this.sessionManager, this._getType().getField("session_manager")));
      structValue.setField("scheme", BindingsUtil.toDataValue(this.scheme, this._getType().getField("scheme")));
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
      return StructDefinitions.authenticationInfo;
   }

   public String _getCanonicalName() {
      return this.__dynamicStructureFields.getName();
   }

   public static String _getCanonicalTypeName() {
      return _getClassType().getName();
   }

   public static AuthenticationInfo _newInstance(StructValue structValue) {
      return new AuthenticationInfo(structValue);
   }

   private static StructValue createEmptyStructValue() {
      return new StructValue(StructDefinitions.authenticationInfo.getName());
   }

   public static final class Builder {
      private AuthenticationInfo.SchemeType schemeType;
      private String sessionManager;
      private String scheme;

      public Builder(AuthenticationInfo.SchemeType schemeType, String scheme) {
         this.schemeType = schemeType;
         this.scheme = scheme;
      }

      public AuthenticationInfo.Builder setSessionManager(String sessionManager) {
         this.sessionManager = sessionManager;
         return this;
      }

      public AuthenticationInfo build() {
         AuthenticationInfo result = new AuthenticationInfo();
         result.setSchemeType(this.schemeType);
         result.setSessionManager(this.sessionManager);
         result.setScheme(this.scheme);
         return result;
      }
   }

   public static final class SchemeType extends ApiEnumeration<AuthenticationInfo.SchemeType> {
      public static final AuthenticationInfo.SchemeType SESSIONLESS = new AuthenticationInfo.SchemeType("SESSIONLESS");
      public static final AuthenticationInfo.SchemeType SESSION_AWARE = new AuthenticationInfo.SchemeType("SESSION_AWARE");
      private static final long serialVersionUID = 1L;
      private static final AuthenticationInfo.SchemeType[] $VALUES;
      private static final Map<String, AuthenticationInfo.SchemeType> $NAME_TO_VALUE_MAP;

      private SchemeType() {
         super(AuthenticationInfo.SchemeType.Values._UNKNOWN.name());
      }

      private SchemeType(String name) {
         super(name);
      }

      public static AuthenticationInfo.SchemeType[] values() {
         return (AuthenticationInfo.SchemeType[])$VALUES.clone();
      }

      public static AuthenticationInfo.SchemeType valueOf(String name) {
         if (name == null) {
            throw new NullPointerException();
         } else {
            AuthenticationInfo.SchemeType predefined = (AuthenticationInfo.SchemeType)$NAME_TO_VALUE_MAP.get(name);
            return predefined != null ? predefined : new AuthenticationInfo.SchemeType(name);
         }
      }

      public boolean isUnknown() {
         return this.getEnumValue() == AuthenticationInfo.SchemeType.Values._UNKNOWN;
      }

      public AuthenticationInfo.SchemeType.Values getEnumValue() {
         try {
            return AuthenticationInfo.SchemeType.Values.valueOf(this.name());
         } catch (IllegalArgumentException var2) {
            return AuthenticationInfo.SchemeType.Values._UNKNOWN;
         }
      }

      private Object readResolve() {
         return valueOf(this.name());
      }

      static {
         $VALUES = new AuthenticationInfo.SchemeType[]{SESSIONLESS, SESSION_AWARE};
         $NAME_TO_VALUE_MAP = ApiEnumeration.buildNameMap($VALUES);
      }

      public static enum Values {
         SESSIONLESS,
         SESSION_AWARE,
         _UNKNOWN;
      }
   }
}
