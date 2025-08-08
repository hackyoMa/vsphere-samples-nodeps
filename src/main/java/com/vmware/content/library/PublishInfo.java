package com.vmware.content.library;

import com.vmware.vapi.bindings.ApiEnumeration;
import com.vmware.vapi.bindings.StaticStructure;
import com.vmware.vapi.bindings.Structure;
import com.vmware.vapi.bindings.type.StructType;
import com.vmware.vapi.client.exception.BindingsException;
import com.vmware.vapi.data.DataValue;
import com.vmware.vapi.data.StructValue;
import com.vmware.vapi.internal.bindings.BindingsUtil;
import java.io.Serializable;
import java.net.URI;
import java.util.Map;
import java.util.Set;
import org.apache.commons.lang.Validate;

public final class PublishInfo implements Serializable, StaticStructure {
   private static final long serialVersionUID = 1L;
   private PublishInfo.AuthenticationMethod authenticationMethod;
   private Boolean published;
   private URI publishUrl;
   private String userName;
   private char[] password;
   private char[] currentPassword;
   private Boolean persistJsonEnabled;
   protected final StructValue __dynamicStructureFields;

   public PublishInfo() {
      this(createEmptyStructValue());
   }

   protected PublishInfo(StructValue __dynamicStructureFields) {
      Validate.notNull(__dynamicStructureFields);
      this.__dynamicStructureFields = __dynamicStructureFields;
   }

   public PublishInfo.AuthenticationMethod getAuthenticationMethod() {
      return this.authenticationMethod;
   }

   public void setAuthenticationMethod(PublishInfo.AuthenticationMethod authenticationMethod) {
      this.authenticationMethod = authenticationMethod;
   }

   public Boolean getPublished() {
      return this.published;
   }

   public void setPublished(Boolean published) {
      this.published = published;
   }

   public URI getPublishUrl() {
      return this.publishUrl;
   }

   public void setPublishUrl(URI publishUrl) {
      this.publishUrl = publishUrl;
   }

   public String getUserName() {
      return this.userName;
   }

   public void setUserName(String userName) {
      this.userName = userName;
   }

   public char[] getPassword() {
      return this.password;
   }

   public void setPassword(char[] password) {
      this.password = password;
   }

   public char[] getCurrentPassword() {
      return this.currentPassword;
   }

   public void setCurrentPassword(char[] currentPassword) {
      this.currentPassword = currentPassword;
   }

   public Boolean getPersistJsonEnabled() {
      return this.persistJsonEnabled;
   }

   public void setPersistJsonEnabled(Boolean persistJsonEnabled) {
      this.persistJsonEnabled = persistJsonEnabled;
   }

   public StructType _getType() {
      return StructDefinitions.publishInfo;
   }

   public StructValue _getDataValue() {
      StructValue dataValue = this.__dynamicStructureFields.copy();
      this._updateDataValue(dataValue);
      return dataValue;
   }

   protected void _updateDataValue(StructValue structValue) {
      structValue.setField("authentication_method", BindingsUtil.toDataValue(this.authenticationMethod, this._getType().getField("authentication_method")));
      structValue.setField("published", BindingsUtil.toDataValue(this.published, this._getType().getField("published")));
      structValue.setField("publish_url", BindingsUtil.toDataValue(this.publishUrl, this._getType().getField("publish_url")));
      structValue.setField("user_name", BindingsUtil.toDataValue(this.userName, this._getType().getField("user_name")));
      structValue.setField("password", BindingsUtil.toDataValue(this.password, this._getType().getField("password")));
      structValue.setField("current_password", BindingsUtil.toDataValue(this.currentPassword, this._getType().getField("current_password")));
      structValue.setField("persist_json_enabled", BindingsUtil.toDataValue(this.persistJsonEnabled, this._getType().getField("persist_json_enabled")));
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
      return StructDefinitions.publishInfo;
   }

   public String _getCanonicalName() {
      return this.__dynamicStructureFields.getName();
   }

   public static String _getCanonicalTypeName() {
      return _getClassType().getName();
   }

   public static PublishInfo _newInstance(StructValue structValue) {
      return new PublishInfo(structValue);
   }

   private static StructValue createEmptyStructValue() {
      return new StructValue(StructDefinitions.publishInfo.getName());
   }

   public static final class Builder {
      private PublishInfo.AuthenticationMethod authenticationMethod;
      private Boolean published;
      private URI publishUrl;
      private String userName;
      private char[] password;
      private char[] currentPassword;
      private Boolean persistJsonEnabled;

      public PublishInfo.Builder setAuthenticationMethod(PublishInfo.AuthenticationMethod authenticationMethod) {
         this.authenticationMethod = authenticationMethod;
         return this;
      }

      public PublishInfo.Builder setPublished(Boolean published) {
         this.published = published;
         return this;
      }

      public PublishInfo.Builder setPublishUrl(URI publishUrl) {
         this.publishUrl = publishUrl;
         return this;
      }

      public PublishInfo.Builder setUserName(String userName) {
         this.userName = userName;
         return this;
      }

      public PublishInfo.Builder setPassword(char[] password) {
         this.password = password;
         return this;
      }

      public PublishInfo.Builder setCurrentPassword(char[] currentPassword) {
         this.currentPassword = currentPassword;
         return this;
      }

      public PublishInfo.Builder setPersistJsonEnabled(Boolean persistJsonEnabled) {
         this.persistJsonEnabled = persistJsonEnabled;
         return this;
      }

      public PublishInfo build() {
         PublishInfo result = new PublishInfo();
         result.setAuthenticationMethod(this.authenticationMethod);
         result.setPublished(this.published);
         result.setPublishUrl(this.publishUrl);
         result.setUserName(this.userName);
         result.setPassword(this.password);
         result.setCurrentPassword(this.currentPassword);
         result.setPersistJsonEnabled(this.persistJsonEnabled);
         return result;
      }
   }

   public static final class AuthenticationMethod extends ApiEnumeration<PublishInfo.AuthenticationMethod> {
      public static final PublishInfo.AuthenticationMethod BASIC = new PublishInfo.AuthenticationMethod("BASIC");
      public static final PublishInfo.AuthenticationMethod NONE = new PublishInfo.AuthenticationMethod("NONE");
      private static final long serialVersionUID = 1L;
      private static final PublishInfo.AuthenticationMethod[] $VALUES;
      private static final Map<String, PublishInfo.AuthenticationMethod> $NAME_TO_VALUE_MAP;

      private AuthenticationMethod() {
         super(PublishInfo.AuthenticationMethod.Values._UNKNOWN.name());
      }

      private AuthenticationMethod(String name) {
         super(name);
      }

      public static PublishInfo.AuthenticationMethod[] values() {
         return (PublishInfo.AuthenticationMethod[])$VALUES.clone();
      }

      public static PublishInfo.AuthenticationMethod valueOf(String name) {
         if (name == null) {
            throw new NullPointerException();
         } else {
            PublishInfo.AuthenticationMethod predefined = (PublishInfo.AuthenticationMethod)$NAME_TO_VALUE_MAP.get(name);
            return predefined != null ? predefined : new PublishInfo.AuthenticationMethod(name);
         }
      }

      public boolean isUnknown() {
         return this.getEnumValue() == PublishInfo.AuthenticationMethod.Values._UNKNOWN;
      }

      public PublishInfo.AuthenticationMethod.Values getEnumValue() {
         try {
            return PublishInfo.AuthenticationMethod.Values.valueOf(this.name());
         } catch (IllegalArgumentException var2) {
            return PublishInfo.AuthenticationMethod.Values._UNKNOWN;
         }
      }

      private Object readResolve() {
         return valueOf(this.name());
      }

      static {
         $VALUES = new PublishInfo.AuthenticationMethod[]{BASIC, NONE};
         $NAME_TO_VALUE_MAP = ApiEnumeration.buildNameMap($VALUES);
      }

      public static enum Values {
         BASIC,
         NONE,
         _UNKNOWN;
      }
   }
}
