package com.vmware.vcenter.deployment;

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

public final class StandalonePscSpec implements Serializable, StaticStructure {
   private static final long serialVersionUID = 1L;
   private String ssoSiteName;
   private String ssoAdminPassword;
   private String ssoDomainName;
   protected final StructValue __dynamicStructureFields;

   public StandalonePscSpec() {
      this(createEmptyStructValue());
   }

   protected StandalonePscSpec(StructValue __dynamicStructureFields) {
      Validate.notNull(__dynamicStructureFields);
      this.__dynamicStructureFields = __dynamicStructureFields;
   }

   public String getSsoSiteName() {
      return this.ssoSiteName;
   }

   public void setSsoSiteName(String ssoSiteName) {
      this.ssoSiteName = ssoSiteName;
   }

   public String getSsoAdminPassword() {
      return this.ssoAdminPassword;
   }

   public void setSsoAdminPassword(String ssoAdminPassword) {
      this.ssoAdminPassword = ssoAdminPassword;
   }

   public String getSsoDomainName() {
      return this.ssoDomainName;
   }

   public void setSsoDomainName(String ssoDomainName) {
      this.ssoDomainName = ssoDomainName;
   }

   public StructType _getType() {
      return StructDefinitions.standalonePscSpec;
   }

   public StructValue _getDataValue() {
      StructValue dataValue = this.__dynamicStructureFields.copy();
      this._updateDataValue(dataValue);
      return dataValue;
   }

   protected void _updateDataValue(StructValue structValue) {
      structValue.setField("sso_site_name", BindingsUtil.toDataValue(this.ssoSiteName, this._getType().getField("sso_site_name")));
      structValue.setField("sso_admin_password", BindingsUtil.toDataValue(this.ssoAdminPassword, this._getType().getField("sso_admin_password")));
      structValue.setField("sso_domain_name", BindingsUtil.toDataValue(this.ssoDomainName, this._getType().getField("sso_domain_name")));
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
      return StructDefinitions.standalonePscSpec;
   }

   public String _getCanonicalName() {
      return this.__dynamicStructureFields.getName();
   }

   public static String _getCanonicalTypeName() {
      return _getClassType().getName();
   }

   public static StandalonePscSpec _newInstance(StructValue structValue) {
      return new StandalonePscSpec(structValue);
   }

   private static StructValue createEmptyStructValue() {
      return new StructValue(StructDefinitions.standalonePscSpec.getName());
   }

   public static final class Builder {
      private String ssoSiteName;
      private String ssoAdminPassword;
      private String ssoDomainName;

      public Builder(String ssoAdminPassword) {
         this.ssoAdminPassword = ssoAdminPassword;
      }

      public StandalonePscSpec.Builder setSsoSiteName(String ssoSiteName) {
         this.ssoSiteName = ssoSiteName;
         return this;
      }

      public StandalonePscSpec.Builder setSsoDomainName(String ssoDomainName) {
         this.ssoDomainName = ssoDomainName;
         return this;
      }

      public StandalonePscSpec build() {
         StandalonePscSpec result = new StandalonePscSpec();
         result.setSsoSiteName(this.ssoSiteName);
         result.setSsoAdminPassword(this.ssoAdminPassword);
         result.setSsoDomainName(this.ssoDomainName);
         return result;
      }
   }
}
