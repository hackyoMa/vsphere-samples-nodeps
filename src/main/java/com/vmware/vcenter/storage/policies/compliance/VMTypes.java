package com.vmware.vcenter.storage.policies.compliance;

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

public interface VMTypes {
   public static final class FilterSpec implements Serializable, StaticStructure {
      private static final long serialVersionUID = 1L;
      private Set<VMTypes.Status> status;
      private Set<String> vms;
      protected final StructValue __dynamicStructureFields;

      public FilterSpec() {
         this(createEmptyStructValue());
      }

      protected FilterSpec(StructValue __dynamicStructureFields) {
         Validate.notNull(__dynamicStructureFields);
         this.__dynamicStructureFields = __dynamicStructureFields;
      }

      public Set<VMTypes.Status> getStatus() {
         return this.status;
      }

      public void setStatus(Set<VMTypes.Status> status) {
         this.status = status;
      }

      public Set<String> getVms() {
         return this.vms;
      }

      public void setVms(Set<String> vms) {
         this.vms = vms;
      }

      public StructType _getType() {
         return VMDefinitions.filterSpec;
      }

      public StructValue _getDataValue() {
         StructValue dataValue = this.__dynamicStructureFields.copy();
         this._updateDataValue(dataValue);
         return dataValue;
      }

      protected void _updateDataValue(StructValue structValue) {
         structValue.setField("status", BindingsUtil.toDataValue(this.status, this._getType().getField("status")));
         structValue.setField("vms", BindingsUtil.toDataValue(this.vms, this._getType().getField("vms")));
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
         return VMDefinitions.filterSpec;
      }

      public String _getCanonicalName() {
         return this.__dynamicStructureFields.getName();
      }

      public static String _getCanonicalTypeName() {
         return _getClassType().getName();
      }

      public static VMTypes.FilterSpec _newInstance(StructValue structValue) {
         return new VMTypes.FilterSpec(structValue);
      }

      private static StructValue createEmptyStructValue() {
         return new StructValue(VMDefinitions.filterSpec.getName());
      }

      public static final class Builder {
         private Set<VMTypes.Status> status;
         private Set<String> vms;

         public Builder(Set<VMTypes.Status> status) {
            this.status = status;
         }

         public VMTypes.FilterSpec.Builder setVms(Set<String> vms) {
            this.vms = vms;
            return this;
         }

         public VMTypes.FilterSpec build() {
            VMTypes.FilterSpec result = new VMTypes.FilterSpec();
            result.setStatus(this.status);
            result.setVms(this.vms);
            return result;
         }
      }
   }

   public static final class Info implements Serializable, StaticStructure {
      private static final long serialVersionUID = 1L;
      private VMTypes.Status vmHome;
      private Map<String, VMTypes.Status> disks;
      protected final StructValue __dynamicStructureFields;

      public Info() {
         this(createEmptyStructValue());
      }

      protected Info(StructValue __dynamicStructureFields) {
         Validate.notNull(__dynamicStructureFields);
         this.__dynamicStructureFields = __dynamicStructureFields;
      }

      public VMTypes.Status getVmHome() {
         return this.vmHome;
      }

      public void setVmHome(VMTypes.Status vmHome) {
         this.vmHome = vmHome;
      }

      public Map<String, VMTypes.Status> getDisks() {
         return this.disks;
      }

      public void setDisks(Map<String, VMTypes.Status> disks) {
         this.disks = disks;
      }

      public StructType _getType() {
         return VMDefinitions.info;
      }

      public StructValue _getDataValue() {
         StructValue dataValue = this.__dynamicStructureFields.copy();
         this._updateDataValue(dataValue);
         return dataValue;
      }

      protected void _updateDataValue(StructValue structValue) {
         structValue.setField("vm_home", BindingsUtil.toDataValue(this.vmHome, this._getType().getField("vm_home")));
         structValue.setField("disks", BindingsUtil.toDataValue(this.disks, this._getType().getField("disks")));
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
         return VMDefinitions.info;
      }

      public String _getCanonicalName() {
         return this.__dynamicStructureFields.getName();
      }

      public static String _getCanonicalTypeName() {
         return _getClassType().getName();
      }

      public static VMTypes.Info _newInstance(StructValue structValue) {
         return new VMTypes.Info(structValue);
      }

      private static StructValue createEmptyStructValue() {
         return new StructValue(VMDefinitions.info.getName());
      }

      public static final class Builder {
         private VMTypes.Status vmHome;
         private Map<String, VMTypes.Status> disks;

         public Builder(Map<String, VMTypes.Status> disks) {
            this.disks = disks;
         }

         public VMTypes.Info.Builder setVmHome(VMTypes.Status vmHome) {
            this.vmHome = vmHome;
            return this;
         }

         public VMTypes.Info build() {
            VMTypes.Info result = new VMTypes.Info();
            result.setVmHome(this.vmHome);
            result.setDisks(this.disks);
            return result;
         }
      }
   }

   public static final class Status extends ApiEnumeration<VMTypes.Status> {
      public static final VMTypes.Status COMPLIANT = new VMTypes.Status("COMPLIANT");
      public static final VMTypes.Status NON_COMPLIANT = new VMTypes.Status("NON_COMPLIANT");
      public static final VMTypes.Status UNKNOWN_COMPLIANCE = new VMTypes.Status("UNKNOWN_COMPLIANCE");
      public static final VMTypes.Status NOT_APPLICABLE = new VMTypes.Status("NOT_APPLICABLE");
      public static final VMTypes.Status OUT_OF_DATE = new VMTypes.Status("OUT_OF_DATE");
      private static final long serialVersionUID = 1L;
      private static final VMTypes.Status[] $VALUES;
      private static final Map<String, VMTypes.Status> $NAME_TO_VALUE_MAP;

      private Status() {
         super(VMTypes.Status.Values._UNKNOWN.name());
      }

      private Status(String name) {
         super(name);
      }

      public static VMTypes.Status[] values() {
         return (VMTypes.Status[])$VALUES.clone();
      }

      public static VMTypes.Status valueOf(String name) {
         if (name == null) {
            throw new NullPointerException();
         } else {
            VMTypes.Status predefined = (VMTypes.Status)$NAME_TO_VALUE_MAP.get(name);
            return predefined != null ? predefined : new VMTypes.Status(name);
         }
      }

      public boolean isUnknown() {
         return this.getEnumValue() == VMTypes.Status.Values._UNKNOWN;
      }

      public VMTypes.Status.Values getEnumValue() {
         try {
            return VMTypes.Status.Values.valueOf(this.name());
         } catch (IllegalArgumentException var2) {
            return VMTypes.Status.Values._UNKNOWN;
         }
      }

      private Object readResolve() {
         return valueOf(this.name());
      }

      static {
         $VALUES = new VMTypes.Status[]{COMPLIANT, NON_COMPLIANT, UNKNOWN_COMPLIANCE, NOT_APPLICABLE, OUT_OF_DATE};
         $NAME_TO_VALUE_MAP = ApiEnumeration.buildNameMap($VALUES);
      }

      public static enum Values {
         COMPLIANT,
         NON_COMPLIANT,
         UNKNOWN_COMPLIANCE,
         NOT_APPLICABLE,
         OUT_OF_DATE,
         _UNKNOWN;
      }
   }
}
