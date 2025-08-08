package com.vmware.vcenter.vm.storage.policy;

import com.vmware.vapi.bindings.ApiEnumeration;
import com.vmware.vapi.bindings.StaticStructure;
import com.vmware.vapi.bindings.Structure;
import com.vmware.vapi.bindings.type.StructType;
import com.vmware.vapi.client.exception.BindingsException;
import com.vmware.vapi.data.DataValue;
import com.vmware.vapi.data.StructValue;
import com.vmware.vapi.internal.bindings.BindingsUtil;
import com.vmware.vapi.std.LocalizableMessage;
import java.io.Serializable;
import java.util.Calendar;
import java.util.List;
import java.util.Map;
import java.util.Set;
import org.apache.commons.lang.Validate;

public interface ComplianceTypes {
   public static final class CheckSpec implements Serializable, StaticStructure {
      private static final long serialVersionUID = 1L;
      private boolean vmHome;
      private Set<String> disks;
      protected final StructValue __dynamicStructureFields;

      public CheckSpec() {
         this(createEmptyStructValue());
      }

      protected CheckSpec(StructValue __dynamicStructureFields) {
         Validate.notNull(__dynamicStructureFields);
         this.__dynamicStructureFields = __dynamicStructureFields;
      }

      public boolean getVmHome() {
         return this.vmHome;
      }

      public void setVmHome(boolean vmHome) {
         this.vmHome = vmHome;
      }

      public Set<String> getDisks() {
         return this.disks;
      }

      public void setDisks(Set<String> disks) {
         this.disks = disks;
      }

      public StructType _getType() {
         return ComplianceDefinitions.checkSpec;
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
         return ComplianceDefinitions.checkSpec;
      }

      public String _getCanonicalName() {
         return this.__dynamicStructureFields.getName();
      }

      public static String _getCanonicalTypeName() {
         return _getClassType().getName();
      }

      public static ComplianceTypes.CheckSpec _newInstance(StructValue structValue) {
         return new ComplianceTypes.CheckSpec(structValue);
      }

      private static StructValue createEmptyStructValue() {
         return new StructValue(ComplianceDefinitions.checkSpec.getName());
      }

      public static final class Builder {
         private boolean vmHome;
         private Set<String> disks;

         public Builder(boolean vmHome) {
            this.vmHome = vmHome;
         }

         public ComplianceTypes.CheckSpec.Builder setDisks(Set<String> disks) {
            this.disks = disks;
            return this;
         }

         public ComplianceTypes.CheckSpec build() {
            ComplianceTypes.CheckSpec result = new ComplianceTypes.CheckSpec();
            result.setVmHome(this.vmHome);
            result.setDisks(this.disks);
            return result;
         }
      }
   }

   public static final class Info implements Serializable, StaticStructure {
      private static final long serialVersionUID = 1L;
      private ComplianceTypes.Status overallCompliance;
      private ComplianceTypes.VmComplianceInfo vmHome;
      private Map<String, ComplianceTypes.VmComplianceInfo> disks;
      protected final StructValue __dynamicStructureFields;

      public Info() {
         this(createEmptyStructValue());
      }

      protected Info(StructValue __dynamicStructureFields) {
         Validate.notNull(__dynamicStructureFields);
         this.__dynamicStructureFields = __dynamicStructureFields;
      }

      public ComplianceTypes.Status getOverallCompliance() {
         return this.overallCompliance;
      }

      public void setOverallCompliance(ComplianceTypes.Status overallCompliance) {
         this.overallCompliance = overallCompliance;
      }

      public ComplianceTypes.VmComplianceInfo getVmHome() {
         return this.vmHome;
      }

      public void setVmHome(ComplianceTypes.VmComplianceInfo vmHome) {
         this.vmHome = vmHome;
      }

      public Map<String, ComplianceTypes.VmComplianceInfo> getDisks() {
         return this.disks;
      }

      public void setDisks(Map<String, ComplianceTypes.VmComplianceInfo> disks) {
         this.disks = disks;
      }

      public StructType _getType() {
         return ComplianceDefinitions.info;
      }

      public StructValue _getDataValue() {
         StructValue dataValue = this.__dynamicStructureFields.copy();
         this._updateDataValue(dataValue);
         return dataValue;
      }

      protected void _updateDataValue(StructValue structValue) {
         structValue.setField("overall_compliance", BindingsUtil.toDataValue(this.overallCompliance, this._getType().getField("overall_compliance")));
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
         return ComplianceDefinitions.info;
      }

      public String _getCanonicalName() {
         return this.__dynamicStructureFields.getName();
      }

      public static String _getCanonicalTypeName() {
         return _getClassType().getName();
      }

      public static ComplianceTypes.Info _newInstance(StructValue structValue) {
         return new ComplianceTypes.Info(structValue);
      }

      private static StructValue createEmptyStructValue() {
         return new StructValue(ComplianceDefinitions.info.getName());
      }

      public static final class Builder {
         private ComplianceTypes.Status overallCompliance;
         private ComplianceTypes.VmComplianceInfo vmHome;
         private Map<String, ComplianceTypes.VmComplianceInfo> disks;

         public Builder(ComplianceTypes.Status overallCompliance, Map<String, ComplianceTypes.VmComplianceInfo> disks) {
            this.overallCompliance = overallCompliance;
            this.disks = disks;
         }

         public ComplianceTypes.Info.Builder setVmHome(ComplianceTypes.VmComplianceInfo vmHome) {
            this.vmHome = vmHome;
            return this;
         }

         public ComplianceTypes.Info build() {
            ComplianceTypes.Info result = new ComplianceTypes.Info();
            result.setOverallCompliance(this.overallCompliance);
            result.setVmHome(this.vmHome);
            result.setDisks(this.disks);
            return result;
         }
      }
   }

   public static final class VmComplianceInfo implements Serializable, StaticStructure {
      private static final long serialVersionUID = 1L;
      private ComplianceTypes.Status status;
      private Calendar checkTime;
      private String policy;
      private List<LocalizableMessage> failureCause;
      protected final StructValue __dynamicStructureFields;

      public VmComplianceInfo() {
         this(createEmptyStructValue());
      }

      protected VmComplianceInfo(StructValue __dynamicStructureFields) {
         Validate.notNull(__dynamicStructureFields);
         this.__dynamicStructureFields = __dynamicStructureFields;
      }

      public ComplianceTypes.Status getStatus() {
         return this.status;
      }

      public void setStatus(ComplianceTypes.Status status) {
         this.status = status;
      }

      public Calendar getCheckTime() {
         return this.checkTime;
      }

      public void setCheckTime(Calendar checkTime) {
         this.checkTime = checkTime;
      }

      public String getPolicy() {
         return this.policy;
      }

      public void setPolicy(String policy) {
         this.policy = policy;
      }

      public List<LocalizableMessage> getFailureCause() {
         return this.failureCause;
      }

      public void setFailureCause(List<LocalizableMessage> failureCause) {
         this.failureCause = failureCause;
      }

      public StructType _getType() {
         return ComplianceDefinitions.vmComplianceInfo;
      }

      public StructValue _getDataValue() {
         StructValue dataValue = this.__dynamicStructureFields.copy();
         this._updateDataValue(dataValue);
         return dataValue;
      }

      protected void _updateDataValue(StructValue structValue) {
         structValue.setField("status", BindingsUtil.toDataValue(this.status, this._getType().getField("status")));
         structValue.setField("check_time", BindingsUtil.toDataValue(this.checkTime, this._getType().getField("check_time")));
         structValue.setField("policy", BindingsUtil.toDataValue(this.policy, this._getType().getField("policy")));
         structValue.setField("failure_cause", BindingsUtil.toDataValue(this.failureCause, this._getType().getField("failure_cause")));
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
         return ComplianceDefinitions.vmComplianceInfo;
      }

      public String _getCanonicalName() {
         return this.__dynamicStructureFields.getName();
      }

      public static String _getCanonicalTypeName() {
         return _getClassType().getName();
      }

      public static ComplianceTypes.VmComplianceInfo _newInstance(StructValue structValue) {
         return new ComplianceTypes.VmComplianceInfo(structValue);
      }

      private static StructValue createEmptyStructValue() {
         return new StructValue(ComplianceDefinitions.vmComplianceInfo.getName());
      }

      public static final class Builder {
         private ComplianceTypes.Status status;
         private Calendar checkTime;
         private String policy;
         private List<LocalizableMessage> failureCause;

         public Builder(ComplianceTypes.Status status, Calendar checkTime, List<LocalizableMessage> failureCause) {
            this.status = status;
            this.checkTime = checkTime;
            this.failureCause = failureCause;
         }

         public ComplianceTypes.VmComplianceInfo.Builder setPolicy(String policy) {
            this.policy = policy;
            return this;
         }

         public ComplianceTypes.VmComplianceInfo build() {
            ComplianceTypes.VmComplianceInfo result = new ComplianceTypes.VmComplianceInfo();
            result.setStatus(this.status);
            result.setCheckTime(this.checkTime);
            result.setPolicy(this.policy);
            result.setFailureCause(this.failureCause);
            return result;
         }
      }
   }

   public static final class Status extends ApiEnumeration<ComplianceTypes.Status> {
      public static final ComplianceTypes.Status COMPLIANT = new ComplianceTypes.Status("COMPLIANT");
      public static final ComplianceTypes.Status NON_COMPLIANT = new ComplianceTypes.Status("NON_COMPLIANT");
      public static final ComplianceTypes.Status UNKNOWN_COMPLIANCE = new ComplianceTypes.Status("UNKNOWN_COMPLIANCE");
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
         $VALUES = new ComplianceTypes.Status[]{COMPLIANT, NON_COMPLIANT, UNKNOWN_COMPLIANCE, NOT_APPLICABLE, OUT_OF_DATE};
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
