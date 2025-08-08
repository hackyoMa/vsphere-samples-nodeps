package com.vmware.vmc.model;

import com.vmware.vapi.bindings.StaticStructure;
import com.vmware.vapi.bindings.Structure;
import com.vmware.vapi.bindings.type.StructType;
import com.vmware.vapi.client.exception.BindingsException;
import com.vmware.vapi.data.DataValue;
import com.vmware.vapi.data.StructValue;
import com.vmware.vapi.internal.bindings.BindingsUtil;
import java.io.Serializable;
import java.util.Calendar;
import java.util.Map;
import java.util.Set;
import org.apache.commons.lang.Validate;

public final class PopInfo implements Serializable, StaticStructure {
   private static final long serialVersionUID = 1L;
   private Map<String, PopAmiInfo> amiInfos;
   private Calendar createdAt;
   private String id;
   private Map<String, PopServiceInfo> serviceInfos;
   protected final StructValue __dynamicStructureFields;

   public PopInfo() {
      this(createEmptyStructValue());
   }

   protected PopInfo(StructValue __dynamicStructureFields) {
      Validate.notNull(__dynamicStructureFields);
      this.__dynamicStructureFields = __dynamicStructureFields;
   }

   public Map<String, PopAmiInfo> getAmiInfos() {
      return this.amiInfos;
   }

   public void setAmiInfos(Map<String, PopAmiInfo> amiInfos) {
      this.amiInfos = amiInfos;
   }

   public Calendar getCreatedAt() {
      return this.createdAt;
   }

   public void setCreatedAt(Calendar createdAt) {
      this.createdAt = createdAt;
   }

   public String getId() {
      return this.id;
   }

   public void setId(String id) {
      this.id = id;
   }

   public Map<String, PopServiceInfo> getServiceInfos() {
      return this.serviceInfos;
   }

   public void setServiceInfos(Map<String, PopServiceInfo> serviceInfos) {
      this.serviceInfos = serviceInfos;
   }

   public StructType _getType() {
      return StructDefinitions.popInfo;
   }

   public StructValue _getDataValue() {
      StructValue dataValue = this.__dynamicStructureFields.copy();
      this._updateDataValue(dataValue);
      return dataValue;
   }

   protected void _updateDataValue(StructValue structValue) {
      structValue.setField("ami_infos", BindingsUtil.toDataValue(this.amiInfos, this._getType().getField("ami_infos")));
      structValue.setField("created_at", BindingsUtil.toDataValue(this.createdAt, this._getType().getField("created_at")));
      structValue.setField("id", BindingsUtil.toDataValue(this.id, this._getType().getField("id")));
      structValue.setField("service_infos", BindingsUtil.toDataValue(this.serviceInfos, this._getType().getField("service_infos")));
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
      return StructDefinitions.popInfo;
   }

   public String _getCanonicalName() {
      return this.__dynamicStructureFields.getName();
   }

   public static String _getCanonicalTypeName() {
      return _getClassType().getName();
   }

   public static PopInfo _newInstance(StructValue structValue) {
      return new PopInfo(structValue);
   }

   private static StructValue createEmptyStructValue() {
      return new StructValue(StructDefinitions.popInfo.getName());
   }

   public static final class Builder {
      private Map<String, PopAmiInfo> amiInfos;
      private Calendar createdAt;
      private String id;
      private Map<String, PopServiceInfo> serviceInfos;

      public Builder(Map<String, PopAmiInfo> amiInfos) {
         this.amiInfos = amiInfos;
      }

      public PopInfo.Builder setCreatedAt(Calendar createdAt) {
         this.createdAt = createdAt;
         return this;
      }

      public PopInfo.Builder setId(String id) {
         this.id = id;
         return this;
      }

      public PopInfo.Builder setServiceInfos(Map<String, PopServiceInfo> serviceInfos) {
         this.serviceInfos = serviceInfos;
         return this;
      }

      public PopInfo build() {
         PopInfo result = new PopInfo();
         result.setAmiInfos(this.amiInfos);
         result.setCreatedAt(this.createdAt);
         result.setId(this.id);
         result.setServiceInfos(this.serviceInfos);
         return result;
      }
   }
}
