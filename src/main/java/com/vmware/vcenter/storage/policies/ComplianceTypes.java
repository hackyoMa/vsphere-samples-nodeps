package com.vmware.vcenter.storage.policies;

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

public interface ComplianceTypes {
   public static final class FilterSpec implements Serializable, StaticStructure {
      private static final long serialVersionUID = 1L;
      private Set<ComplianceTypes.Status> status;
      protected final StructValue __dynamicStructureFields;

      public FilterSpec() {
         this(createEmptyStructValue());
      }

      protected FilterSpec(StructValue __dynamicStructureFields) {
         Validate.notNull(__dynamicStructureFields);
         this.__dynamicStructureFields = __dynamicStructureFields;
      }

      public Set<ComplianceTypes.Status> getStatus() {
         return this.status;
      }

      public void setStatus(Set<ComplianceTypes.Status> status) {
         this.status = status;
      }

      public StructType _getType() {
         return ComplianceDefinitions.filterSpec;
      }

      public StructValue _getDataValue() {
         StructValue dataValue = this.__dynamicStructureFields.copy();
         this._updateDataValue(dataValue);
         return dataValue;
      }

      protected void _updateDataValue(StructValue structValue) {
         structValue.setField("status", BindingsUtil.toDataValue(this.status, this._getType().getField("status")));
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
         return ComplianceDefinitions.filterSpec;
      }

      public String _getCanonicalName() {
         return this.__dynamicStructureFields.getName();
      }

      public static String _getCanonicalTypeName() {
         return _getClassType().getName();
      }

      public static ComplianceTypes.FilterSpec _newInstance(StructValue structValue) {
         return new ComplianceTypes.FilterSpec(structValue);
      }

      private static StructValue createEmptyStructValue() {
         return new StructValue(ComplianceDefinitions.filterSpec.getName());
      }

      public static final class Builder {
         private Set<ComplianceTypes.Status> status;

         public Builder(Set<ComplianceTypes.Status> status) {
            this.status = status;
         }

         public ComplianceTypes.FilterSpec build() {
            ComplianceTypes.FilterSpec result = new ComplianceTypes.FilterSpec();
            result.setStatus(this.status);
            return result;
         }
      }
   }

   public static final class Summary implements Serializable, StaticStructure {
      private static final long serialVersionUID = 1L;
      private String vm;
      private ComplianceTypes.Status vmHome;
      private Map<String, ComplianceTypes.Status> disks;
      protected final StructValue __dynamicStructureFields;

      public Summary() {
         this(createEmptyStructValue());
      }

      protected Summary(StructValue __dynamicStructureFields) {
         Validate.notNull(__dynamicStructureFields);
         this.__dynamicStructureFields = __dynamicStructureFields;
      }

      public String getVm() {
         return this.vm;
      }

      public void setVm(String vm) {
         this.vm = vm;
      }

      public ComplianceTypes.Status getVmHome() {
         return this.vmHome;
      }

      public void setVmHome(ComplianceTypes.Status vmHome) {
         this.vmHome = vmHome;
      }

      public Map<String, ComplianceTypes.Status> getDisks() {
         return this.disks;
      }

      public void setDisks(Map<String, ComplianceTypes.Status> disks) {
         this.disks = disks;
      }

      public StructType _getType() {
         return ComplianceDefinitions.summary;
      }

      public StructValue _getDataValue() {
         StructValue dataValue = this.__dynamicStructureFields.copy();
         this._updateDataValue(dataValue);
         return dataValue;
      }

      protected void _updateDataValue(StructValue structValue) {
         structValue.setField("vm", BindingsUtil.toDataValue(this.vm, this._getType().getField("vm")));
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
         return ComplianceDefinitions.summary;
      }

      public String _getCanonicalName() {
         return this.__dynamicStructureFields.getName();
      }

      public static String _getCanonicalTypeName() {
         return _getClassType().getName();
      }

      public static ComplianceTypes.Summary _newInstance(StructValue structValue) {
         return new ComplianceTypes.Summary(structValue);
      }

      private static StructValue createEmptyStructValue() {
         return new StructValue(ComplianceDefinitions.summary.getName());
      }

      public static final class Builder {
         private String vm;
         private ComplianceTypes.Status vmHome;
         private Map<String, ComplianceTypes.Status> disks;

         public Builder(String vm) {
            this.vm = vm;
         }

         public ComplianceTypes.Summary.Builder setVmHome(ComplianceTypes.Status vmHome) {
            this.vmHome = vmHome;
            return this;
         }

         public ComplianceTypes.Summary.Builder setDisks(Map<String, ComplianceTypes.Status> disks) {
            this.disks = disks;
            return this;
         }

         public ComplianceTypes.Summary build() {
            ComplianceTypes.Summary result = new ComplianceTypes.Summary();
            result.setVm(this.vm);
            result.setVmHome(this.vmHome);
            result.setDisks(this.disks);
            return result;
         }
      }
   }

   public static final class Status extends ApiEnumeration<ComplianceTypes.Status> {
      public static final ComplianceTypes.Status COMPLIANT = new ComplianceTypes.Status("COMPLIANT");
      public static final ComplianceTypes.Status NON_COMPLIANT = new ComplianceTypes.Status("NON_COMPLIANT");
      public static final ComplianceTypes.Status UNKNOWN = new ComplianceTypes.Status("UNKNOWN");
      public static final ComplianceTypes.Status NOT_APPLICABLE = new ComplianceTypes.Status("NOT_APPLICABLE");
      public static final ComplianceTypes.Status OUT_OF_DATE = new ComplianceTypes.Status("OUT_OF_DATE");
      private static final long serialVersionUID = 1L;
      private static final ComplianceTypes.Status[] $VALUES;
      private static final Map<String, ComplianceTypes.Status> $NAME_TO_VALUE_MAP;

      private Status() {
         super(ComplianceTypes.Status.Values._UNKNOWN.name());
      }

      private Status(String name) {
         super(name);
      }

      public static ComplianceTypes.Status[] values() {
         return (ComplianceTypes.Status[])$VALUES.clone();
      }

      public static ComplianceTypes.Status valueOf(String name) {
         if (name == null) {
            throw new NullPointerException();
         } else {
            ComplianceTypes.Status predefined = (ComplianceTypes.Status)$NAME_TO_VALUE_MAP.get(name);
            return predefined != null ? predefined : new ComplianceTypes.Status(name);
         }
      }

      public boolean isUnknown() {
         return this.getEnumValue() == ComplianceTypes.Status.Values._UNKNOWN;
      }

      public ComplianceTypes.Status.Values getEnumValue() {
         try {
            return ComplianceTypes.Status.Values.valueOf(this.name());
         } catch (IllegalArgumentException var2) {
            return ComplianceTypes.Status.Values._UNKNOWN;
         }
      }

      private Object readResolve() {
         return valueOf(this.name());
      }

      static {
         $VALUES = new ComplianceTypes.Status[]{COMPLIANT, NON_COMPLIANT, UNKNOWN, NOT_APPLICABLE, OUT_OF_DATE};
         $NAME_TO_VALUE_MAP = ApiEnumeration.buildNameMap($VALUES);
      }

      public static enum Values {
         COMPLIANT,
         NON_COMPLIANT,
         UNKNOWN,
         NOT_APPLICABLE,
         OUT_OF_DATE,
         _UNKNOWN;
      }
   }
}
