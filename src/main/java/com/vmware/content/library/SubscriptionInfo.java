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

public final class SubscriptionInfo implements Serializable, StaticStructure {
   private static final long serialVersionUID = 1L;
   private SubscriptionInfo.AuthenticationMethod authenticationMethod;
   private Boolean automaticSyncEnabled;
   private Boolean onDemand;
   private char[] password;
   private String sslThumbprint;
   private URI subscriptionUrl;
   private String userName;
   protected final StructValue __dynamicStructureFields;

   public SubscriptionInfo() {
      this(createEmptyStructValue());
   }

   protected SubscriptionInfo(StructValue __dynamicStructureFields) {
      Validate.notNull(__dynamicStructureFields);
      this.__dynamicStructureFields = __dynamicStructureFields;
   }

   public SubscriptionInfo.AuthenticationMethod getAuthenticationMethod() {
      return this.authenticationMethod;
   }

   public void setAuthenticationMethod(SubscriptionInfo.AuthenticationMethod authenticationMethod) {
      this.authenticationMethod = authenticationMethod;
   }

   public Boolean getAutomaticSyncEnabled() {
      return this.automaticSyncEnabled;
   }

   public void setAutomaticSyncEnabled(Boolean automaticSyncEnabled) {
      this.automaticSyncEnabled = automaticSyncEnabled;
   }

   public Boolean getOnDemand() {
      return this.onDemand;
   }

   public void setOnDemand(Boolean onDemand) {
      this.onDemand = onDemand;
   }

   public char[] getPassword() {
      return this.password;
   }

   public void setPassword(char[] password) {
      this.password = password;
   }

   public String getSslThumbprint() {
      return this.sslThumbprint;
   }

   public void setSslThumbprint(String sslThumbprint) {
      this.sslThumbprint = sslThumbprint;
   }

   public URI getSubscriptionUrl() {
      return this.subscriptionUrl;
   }

   public void setSubscriptionUrl(URI subscriptionUrl) {
      this.subscriptionUrl = subscriptionUrl;
   }

   public String getUserName() {
      return this.userName;
   }

   public void setUserName(String userName) {
      this.userName = userName;
   }

   public StructType _getType() {
      return StructDefinitions.subscriptionInfo;
   }

   public StructValue _getDataValue() {
      StructValue dataValue = this.__dynamicStructureFields.copy();
      this._updateDataValue(dataValue);
      return dataValue;
   }

   protected void _updateDataValue(StructValue structValue) {
      structValue.setField("authentication_method", BindingsUtil.toDataValue(this.authenticationMethod, this._getType().getField("authentication_method")));
      structValue.setField("automatic_sync_enabled", BindingsUtil.toDataValue(this.automaticSyncEnabled, this._getType().getField("automatic_sync_enabled")));
      structValue.setField("on_demand", BindingsUtil.toDataValue(this.onDemand, this._getType().getField("on_demand")));
      structValue.setField("password", BindingsUtil.toDataValue(this.password, this._getType().getField("password")));
      structValue.setField("ssl_thumbprint", BindingsUtil.toDataValue(this.sslThumbprint, this._getType().getField("ssl_thumbprint")));
      structValue.setField("subscription_url", BindingsUtil.toDataValue(this.subscriptionUrl, this._getType().getField("subscription_url")));
      structValue.setField("user_name", BindingsUtil.toDataValue(this.userName, this._getType().getField("user_name")));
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
      return StructDefinitions.subscriptionInfo;
   }

   public String _getCanonicalName() {
      return this.__dynamicStructureFields.getName();
   }

   public static String _getCanonicalTypeName() {
      return _getClassType().getName();
   }

   public static SubscriptionInfo _newInstance(StructValue structValue) {
      return new SubscriptionInfo(structValue);
   }

   private static StructValue createEmptyStructValue() {
      return new StructValue(StructDefinitions.subscriptionInfo.getName());
   }

   public static final class Builder {
      private SubscriptionInfo.AuthenticationMethod authenticationMethod;
      private Boolean automaticSyncEnabled;
      private Boolean onDemand;
      private char[] password;
      private String sslThumbprint;
      private URI subscriptionUrl;
      private String userName;

      public SubscriptionInfo.Builder setAuthenticationMethod(SubscriptionInfo.AuthenticationMethod authenticationMethod) {
         this.authenticationMethod = authenticationMethod;
         return this;
      }

      public SubscriptionInfo.Builder setAutomaticSyncEnabled(Boolean automaticSyncEnabled) {
         this.automaticSyncEnabled = automaticSyncEnabled;
         return this;
      }

      public SubscriptionInfo.Builder setOnDemand(Boolean onDemand) {
         this.onDemand = onDemand;
         return this;
      }

      public SubscriptionInfo.Builder setPassword(char[] password) {
         this.password = password;
         return this;
      }

      public SubscriptionInfo.Builder setSslThumbprint(String sslThumbprint) {
         this.sslThumbprint = sslThumbprint;
         return this;
      }

      public SubscriptionInfo.Builder setSubscriptionUrl(URI subscriptionUrl) {
         this.subscriptionUrl = subscriptionUrl;
         return this;
      }

      public SubscriptionInfo.Builder setUserName(String userName) {
         this.userName = userName;
         return this;
      }

      public SubscriptionInfo build() {
         SubscriptionInfo result = new SubscriptionInfo();
         result.setAuthenticationMethod(this.authenticationMethod);
         result.setAutomaticSyncEnabled(this.automaticSyncEnabled);
         result.setOnDemand(this.onDemand);
         result.setPassword(this.password);
         result.setSslThumbprint(this.sslThumbprint);
         result.setSubscriptionUrl(this.subscriptionUrl);
         result.setUserName(this.userName);
         return result;
      }
   }

   public static final class AuthenticationMethod extends ApiEnumeration<SubscriptionInfo.AuthenticationMethod> {
      public static final SubscriptionInfo.AuthenticationMethod BASIC = new SubscriptionInfo.AuthenticationMethod("BASIC");
      public static final SubscriptionInfo.AuthenticationMethod NONE = new SubscriptionInfo.AuthenticationMethod("NONE");
      private static final long serialVersionUID = 1L;
      private static final SubscriptionInfo.AuthenticationMethod[] $VALUES;
      private static final Map<String, SubscriptionInfo.AuthenticationMethod> $NAME_TO_VALUE_MAP;

      private AuthenticationMethod() {
         super(SubscriptionInfo.AuthenticationMethod.Values._UNKNOWN.name());
      }

      private AuthenticationMethod(String name) {
         super(name);
      }

      public static SubscriptionInfo.AuthenticationMethod[] values() {
         return (SubscriptionInfo.AuthenticationMethod[])$VALUES.clone();
      }

      public static SubscriptionInfo.AuthenticationMethod valueOf(String name) {
         if (name == null) {
            throw new NullPointerException();
         } else {
            SubscriptionInfo.AuthenticationMethod predefined = (SubscriptionInfo.AuthenticationMethod)$NAME_TO_VALUE_MAP.get(name);
            return predefined != null ? predefined : new SubscriptionInfo.AuthenticationMethod(name);
         }
      }

      public boolean isUnknown() {
         return this.getEnumValue() == SubscriptionInfo.AuthenticationMethod.Values._UNKNOWN;
      }

      public SubscriptionInfo.AuthenticationMethod.Values getEnumValue() {
         try {
            return SubscriptionInfo.AuthenticationMethod.Values.valueOf(this.name());
         } catch (IllegalArgumentException var2) {
            return SubscriptionInfo.AuthenticationMethod.Values._UNKNOWN;
         }
      }

      private Object readResolve() {
         return valueOf(this.name());
      }

      static {
         $VALUES = new SubscriptionInfo.AuthenticationMethod[]{BASIC, NONE};
         $NAME_TO_VALUE_MAP = ApiEnumeration.buildNameMap($VALUES);
      }

      public static enum Values {
         BASIC,
         NONE,
         _UNKNOWN;
      }
   }
}
