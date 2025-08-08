package com.vmware.vmc.model;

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

public final class Nsxsite implements Serializable, StaticStructure {
   private static final long serialVersionUID = 1L;
   private Boolean secureTraffic;
   private String siteId;
   private String name;
   private String password;
   private String userId;
   private String description;
   protected final StructValue __dynamicStructureFields;

   public Nsxsite() {
      this(createEmptyStructValue());
   }

   protected Nsxsite(StructValue __dynamicStructureFields) {
      Validate.notNull(__dynamicStructureFields);
      this.__dynamicStructureFields = __dynamicStructureFields;
   }

   public Boolean getSecureTraffic() {
      return this.secureTraffic;
   }

   public void setSecureTraffic(Boolean secureTraffic) {
      this.secureTraffic = secureTraffic;
   }

   public String getSiteId() {
      return this.siteId;
   }

   public void setSiteId(String siteId) {
      this.siteId = siteId;
   }

   public String getName() {
      return this.name;
   }

   public void setName(String name) {
      this.name = name;
   }

   public String getPassword() {
      return this.password;
   }

   public void setPassword(String password) {
      this.password = password;
   }

   public String getUserId() {
      return this.userId;
   }

   public void setUserId(String userId) {
      this.userId = userId;
   }

   public String getDescription() {
      return this.description;
   }

   public void setDescription(String description) {
      this.description = description;
   }

   public StructType _getType() {
      return StructDefinitions.nsxsite;
   }

   public StructValue _getDataValue() {
      StructValue dataValue = this.__dynamicStructureFields.copy();
      this._updateDataValue(dataValue);
      return dataValue;
   }

   protected void _updateDataValue(StructValue structValue) {
      structValue.setField("secureTraffic", BindingsUtil.toDataValue(this.secureTraffic, this._getType().getField("secureTraffic")));
      structValue.setField("siteId", BindingsUtil.toDataValue(this.siteId, this._getType().getField("siteId")));
      structValue.setField("name", BindingsUtil.toDataValue(this.name, this._getType().getField("name")));
      structValue.setField("password", BindingsUtil.toDataValue(this.password, this._getType().getField("password")));
      structValue.setField("userId", BindingsUtil.toDataValue(this.userId, this._getType().getField("userId")));
      structValue.setField("description", BindingsUtil.toDataValue(this.description, this._getType().getField("description")));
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
      return StructDefinitions.nsxsite;
   }

   public String _getCanonicalName() {
      return this.__dynamicStructureFields.getName();
   }

   public static String _getCanonicalTypeName() {
      return _getClassType().getName();
   }

   public static Nsxsite _newInstance(StructValue structValue) {
      return new Nsxsite(structValue);
   }

   private static StructValue createEmptyStructValue() {
      return new StructValue(StructDefinitions.nsxsite.getName());
   }

   public static final class Builder {
      private Boolean secureTraffic;
      private String siteId;
      private String name;
      private String password;
      private String userId;
      private String description;

      public Nsxsite.Builder setSecureTraffic(Boolean secureTraffic) {
         this.secureTraffic = secureTraffic;
         return this;
      }

      public Nsxsite.Builder setSiteId(String siteId) {
         this.siteId = siteId;
         return this;
      }

      public Nsxsite.Builder setName(String name) {
         this.name = name;
         return this;
      }

      public Nsxsite.Builder setPassword(String password) {
         this.password = password;
         return this;
      }

      public Nsxsite.Builder setUserId(String userId) {
         this.userId = userId;
         return this;
      }

      public Nsxsite.Builder setDescription(String description) {
         this.description = description;
         return this;
      }

      public Nsxsite build() {
         Nsxsite result = new Nsxsite();
         result.setSecureTraffic(this.secureTraffic);
         result.setSiteId(this.siteId);
         result.setName(this.name);
         result.setPassword(this.password);
         result.setUserId(this.userId);
         result.setDescription(this.description);
         return result;
      }
   }
}
