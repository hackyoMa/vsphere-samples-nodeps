package com.vmware.vapi.metadata.privilege;

import com.vmware.vapi.bindings.StaticStructure;
import com.vmware.vapi.bindings.Structure;
import com.vmware.vapi.bindings.type.StructType;
import com.vmware.vapi.client.exception.BindingsException;
import com.vmware.vapi.data.DataValue;
import com.vmware.vapi.data.StructValue;
import com.vmware.vapi.internal.bindings.BindingsUtil;
import java.io.Serializable;
import java.util.List;
import java.util.Map;
import java.util.Set;
import org.apache.commons.lang.Validate;

public final class PackageInfo implements Serializable, StaticStructure {
   private static final long serialVersionUID = 1L;
   private List<String> privileges;
   private Map<String, ServiceInfo> services;
   protected final StructValue __dynamicStructureFields;

   public PackageInfo() {
      this(createEmptyStructValue());
   }

   protected PackageInfo(StructValue __dynamicStructureFields) {
      Validate.notNull(__dynamicStructureFields);
      this.__dynamicStructureFields = __dynamicStructureFields;
   }

   public List<String> getPrivileges() {
      return this.privileges;
   }

   public void setPrivileges(List<String> privileges) {
      this.privileges = privileges;
   }

   public Map<String, ServiceInfo> getServices() {
      return this.services;
   }

   public void setServices(Map<String, ServiceInfo> services) {
      this.services = services;
   }

   public StructType _getType() {
      return StructDefinitions.packageInfo;
   }

   public StructValue _getDataValue() {
      StructValue dataValue = this.__dynamicStructureFields.copy();
      this._updateDataValue(dataValue);
      return dataValue;
   }

   protected void _updateDataValue(StructValue structValue) {
      structValue.setField("privileges", BindingsUtil.toDataValue(this.privileges, this._getType().getField("privileges")));
      structValue.setField("services", BindingsUtil.toDataValue(this.services, this._getType().getField("services")));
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
      return StructDefinitions.packageInfo;
   }

   public String _getCanonicalName() {
      return this.__dynamicStructureFields.getName();
   }

   public static String _getCanonicalTypeName() {
      return _getClassType().getName();
   }

   public static PackageInfo _newInstance(StructValue structValue) {
      return new PackageInfo(structValue);
   }

   private static StructValue createEmptyStructValue() {
      return new StructValue(StructDefinitions.packageInfo.getName());
   }

   public static final class Builder {
      private List<String> privileges;
      private Map<String, ServiceInfo> services;

      public Builder(List<String> privileges, Map<String, ServiceInfo> services) {
         this.privileges = privileges;
         this.services = services;
      }

      public PackageInfo build() {
         PackageInfo result = new PackageInfo();
         result.setPrivileges(this.privileges);
         result.setServices(this.services);
         return result;
      }
   }
}
