package com.vmware.vcenter.vm.storage;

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

public interface PolicyTypes {
   public static final class Info implements Serializable, StaticStructure {
      private static final long serialVersionUID = 1L;
      private String vmHome;
      private Map<String, String> disks;
      protected final StructValue __dynamicStructureFields;

      public Info() {
         this(createEmptyStructValue());
      }

      protected Info(StructValue __dynamicStructureFields) {
         Validate.notNull(__dynamicStructureFields);
         this.__dynamicStructureFields = __dynamicStructureFields;
      }

      public String getVmHome() {
         return this.vmHome;
      }

      public void setVmHome(String vmHome) {
         this.vmHome = vmHome;
      }

      public Map<String, String> getDisks() {
         return this.disks;
      }

      public void setDisks(Map<String, String> disks) {
         this.disks = disks;
      }

      public StructType _getType() {
         return PolicyDefinitions.info;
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
         return PolicyDefinitions.info;
      }

      public String _getCanonicalName() {
         return this.__dynamicStructureFields.getName();
      }

      public static String _getCanonicalTypeName() {
         return _getClassType().getName();
      }

      public static PolicyTypes.Info _newInstance(StructValue structValue) {
         return new PolicyTypes.Info(structValue);
      }

      private static StructValue createEmptyStructValue() {
         return new StructValue(PolicyDefinitions.info.getName());
      }

      public static final class Builder {
         private String vmHome;
         private Map<String, String> disks;

         public Builder(Map<String, String> disks) {
            this.disks = disks;
         }

         public PolicyTypes.Info.Builder setVmHome(String vmHome) {
            this.vmHome = vmHome;
            return this;
         }

         public PolicyTypes.Info build() {
            PolicyTypes.Info result = new PolicyTypes.Info();
            result.setVmHome(this.vmHome);
            result.setDisks(this.disks);
            return result;
         }
      }
   }

   public static final class UpdateSpec implements Serializable, StaticStructure {
      private static final long serialVersionUID = 1L;
      private PolicyTypes.VmHomePolicySpec vmHome;
      private Map<String, PolicyTypes.DiskPolicySpec> disks;
      protected final StructValue __dynamicStructureFields;

      public UpdateSpec() {
         this(createEmptyStructValue());
      }

      protected UpdateSpec(StructValue __dynamicStructureFields) {
         Validate.notNull(__dynamicStructureFields);
         this.__dynamicStructureFields = __dynamicStructureFields;
      }

      public PolicyTypes.VmHomePolicySpec getVmHome() {
         return this.vmHome;
      }

      public void setVmHome(PolicyTypes.VmHomePolicySpec vmHome) {
         this.vmHome = vmHome;
      }

      public Map<String, PolicyTypes.DiskPolicySpec> getDisks() {
         return this.disks;
      }

      public void setDisks(Map<String, PolicyTypes.DiskPolicySpec> disks) {
         this.disks = disks;
      }

      public StructType _getType() {
         return PolicyDefinitions.updateSpec;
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
         return PolicyDefinitions.updateSpec;
      }

      public String _getCanonicalName() {
         return this.__dynamicStructureFields.getName();
      }

      public static String _getCanonicalTypeName() {
         return _getClassType().getName();
      }

      public static PolicyTypes.UpdateSpec _newInstance(StructValue structValue) {
         return new PolicyTypes.UpdateSpec(structValue);
      }

      private static StructValue createEmptyStructValue() {
         return new StructValue(PolicyDefinitions.updateSpec.getName());
      }

      public static final class Builder {
         private PolicyTypes.VmHomePolicySpec vmHome;
         private Map<String, PolicyTypes.DiskPolicySpec> disks;

         public PolicyTypes.UpdateSpec.Builder setVmHome(PolicyTypes.VmHomePolicySpec vmHome) {
            this.vmHome = vmHome;
            return this;
         }

         public PolicyTypes.UpdateSpec.Builder setDisks(Map<String, PolicyTypes.DiskPolicySpec> disks) {
            this.disks = disks;
            return this;
         }

         public PolicyTypes.UpdateSpec build() {
            PolicyTypes.UpdateSpec result = new PolicyTypes.UpdateSpec();
            result.setVmHome(this.vmHome);
            result.setDisks(this.disks);
            return result;
         }
      }
   }

   public static final class DiskPolicySpec implements Serializable, StaticStructure {
      private static final long serialVersionUID = 1L;
      private PolicyTypes.DiskPolicySpec.PolicyType type;
      private String policy;
      protected final StructValue __dynamicStructureFields;

      public DiskPolicySpec() {
         this(createEmptyStructValue());
      }

      protected DiskPolicySpec(StructValue __dynamicStructureFields) {
         Validate.notNull(__dynamicStructureFields);
         this.__dynamicStructureFields = __dynamicStructureFields;
      }

      public PolicyTypes.DiskPolicySpec.PolicyType getType() {
         return this.type;
      }

      public void setType(PolicyTypes.DiskPolicySpec.PolicyType type) {
         this.type = type;
      }

      public String getPolicy() {
         return this.policy;
      }

      public void setPolicy(String policy) {
         this.policy = policy;
      }

      public StructType _getType() {
         return PolicyDefinitions.diskPolicySpec;
      }

      public StructValue _getDataValue() {
         StructValue dataValue = this.__dynamicStructureFields.copy();
         this._updateDataValue(dataValue);
         return dataValue;
      }

      protected void _updateDataValue(StructValue structValue) {
         structValue.setField("type", BindingsUtil.toDataValue(this.type, this._getType().getField("type")));
         structValue.setField("policy", BindingsUtil.toDataValue(this.policy, this._getType().getField("policy")));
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
         return PolicyDefinitions.diskPolicySpec;
      }

      public String _getCanonicalName() {
         return this.__dynamicStructureFields.getName();
      }

      public static String _getCanonicalTypeName() {
         return _getClassType().getName();
      }

      public static PolicyTypes.DiskPolicySpec _newInstance(StructValue structValue) {
         return new PolicyTypes.DiskPolicySpec(structValue);
      }

      private static StructValue createEmptyStructValue() {
         return new StructValue(PolicyDefinitions.diskPolicySpec.getName());
      }

      public static final class Builder {
         private PolicyTypes.DiskPolicySpec.PolicyType type;
         private String policy;

         public Builder(PolicyTypes.DiskPolicySpec.PolicyType type) {
            this.type = type;
         }

         public PolicyTypes.DiskPolicySpec.Builder setPolicy(String policy) {
            this.policy = policy;
            return this;
         }

         public PolicyTypes.DiskPolicySpec build() {
            PolicyTypes.DiskPolicySpec result = new PolicyTypes.DiskPolicySpec();
            result.setType(this.type);
            result.setPolicy(this.policy);
            return result;
         }
      }

      public static final class PolicyType extends ApiEnumeration<PolicyTypes.DiskPolicySpec.PolicyType> {
         public static final PolicyTypes.DiskPolicySpec.PolicyType USE_SPECIFIED_POLICY = new PolicyTypes.DiskPolicySpec.PolicyType("USE_SPECIFIED_POLICY");
         public static final PolicyTypes.DiskPolicySpec.PolicyType USE_DEFAULT_POLICY = new PolicyTypes.DiskPolicySpec.PolicyType("USE_DEFAULT_POLICY");
         private static final long serialVersionUID = 1L;
         private static final PolicyTypes.DiskPolicySpec.PolicyType[] $VALUES;
         private static final Map<String, PolicyTypes.DiskPolicySpec.PolicyType> $NAME_TO_VALUE_MAP;

         private PolicyType() {
            super(PolicyTypes.DiskPolicySpec.PolicyType.Values._UNKNOWN.name());
         }

         private PolicyType(String name) {
            super(name);
         }

         public static PolicyTypes.DiskPolicySpec.PolicyType[] values() {
            return (PolicyTypes.DiskPolicySpec.PolicyType[])$VALUES.clone();
         }

         public static PolicyTypes.DiskPolicySpec.PolicyType valueOf(String name) {
            if (name == null) {
               throw new NullPointerException();
            } else {
               PolicyTypes.DiskPolicySpec.PolicyType predefined = (PolicyTypes.DiskPolicySpec.PolicyType)$NAME_TO_VALUE_MAP.get(name);
               return predefined != null ? predefined : new PolicyTypes.DiskPolicySpec.PolicyType(name);
            }
         }

         public boolean isUnknown() {
            return this.getEnumValue() == PolicyTypes.DiskPolicySpec.PolicyType.Values._UNKNOWN;
         }

         public PolicyTypes.DiskPolicySpec.PolicyType.Values getEnumValue() {
            try {
               return PolicyTypes.DiskPolicySpec.PolicyType.Values.valueOf(this.name());
            } catch (IllegalArgumentException var2) {
               return PolicyTypes.DiskPolicySpec.PolicyType.Values._UNKNOWN;
            }
         }

         private Object readResolve() {
            return valueOf(this.name());
         }

         static {
            $VALUES = new PolicyTypes.DiskPolicySpec.PolicyType[]{USE_SPECIFIED_POLICY, USE_DEFAULT_POLICY};
            $NAME_TO_VALUE_MAP = ApiEnumeration.buildNameMap($VALUES);
         }

         public static enum Values {
            USE_SPECIFIED_POLICY,
            USE_DEFAULT_POLICY,
            _UNKNOWN;
         }
      }
   }

   public static final class VmHomePolicySpec implements Serializable, StaticStructure {
      private static final long serialVersionUID = 1L;
      private PolicyTypes.VmHomePolicySpec.PolicyType type;
      private String policy;
      protected final StructValue __dynamicStructureFields;

      public VmHomePolicySpec() {
         this(createEmptyStructValue());
      }

      protected VmHomePolicySpec(StructValue __dynamicStructureFields) {
         Validate.notNull(__dynamicStructureFields);
         this.__dynamicStructureFields = __dynamicStructureFields;
      }

      public PolicyTypes.VmHomePolicySpec.PolicyType getType() {
         return this.type;
      }

      public void setType(PolicyTypes.VmHomePolicySpec.PolicyType type) {
         this.type = type;
      }

      public String getPolicy() {
         return this.policy;
      }

      public void setPolicy(String policy) {
         this.policy = policy;
      }

      public StructType _getType() {
         return PolicyDefinitions.vmHomePolicySpec;
      }

      public StructValue _getDataValue() {
         StructValue dataValue = this.__dynamicStructureFields.copy();
         this._updateDataValue(dataValue);
         return dataValue;
      }

      protected void _updateDataValue(StructValue structValue) {
         structValue.setField("type", BindingsUtil.toDataValue(this.type, this._getType().getField("type")));
         structValue.setField("policy", BindingsUtil.toDataValue(this.policy, this._getType().getField("policy")));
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
         return PolicyDefinitions.vmHomePolicySpec;
      }

      public String _getCanonicalName() {
         return this.__dynamicStructureFields.getName();
      }

      public static String _getCanonicalTypeName() {
         return _getClassType().getName();
      }

      public static PolicyTypes.VmHomePolicySpec _newInstance(StructValue structValue) {
         return new PolicyTypes.VmHomePolicySpec(structValue);
      }

      private static StructValue createEmptyStructValue() {
         return new StructValue(PolicyDefinitions.vmHomePolicySpec.getName());
      }

      public static final class Builder {
         private PolicyTypes.VmHomePolicySpec.PolicyType type;
         private String policy;

         public Builder(PolicyTypes.VmHomePolicySpec.PolicyType type) {
            this.type = type;
         }

         public PolicyTypes.VmHomePolicySpec.Builder setPolicy(String policy) {
            this.policy = policy;
            return this;
         }

         public PolicyTypes.VmHomePolicySpec build() {
            PolicyTypes.VmHomePolicySpec result = new PolicyTypes.VmHomePolicySpec();
            result.setType(this.type);
            result.setPolicy(this.policy);
            return result;
         }
      }

      public static final class PolicyType extends ApiEnumeration<PolicyTypes.VmHomePolicySpec.PolicyType> {
         public static final PolicyTypes.VmHomePolicySpec.PolicyType USE_SPECIFIED_POLICY = new PolicyTypes.VmHomePolicySpec.PolicyType("USE_SPECIFIED_POLICY");
         public static final PolicyTypes.VmHomePolicySpec.PolicyType USE_DEFAULT_POLICY = new PolicyTypes.VmHomePolicySpec.PolicyType("USE_DEFAULT_POLICY");
         private static final long serialVersionUID = 1L;
         private static final PolicyTypes.VmHomePolicySpec.PolicyType[] $VALUES;
         private static final Map<String, PolicyTypes.VmHomePolicySpec.PolicyType> $NAME_TO_VALUE_MAP;

         private PolicyType() {
            super(PolicyTypes.VmHomePolicySpec.PolicyType.Values._UNKNOWN.name());
         }

         private PolicyType(String name) {
            super(name);
         }

         public static PolicyTypes.VmHomePolicySpec.PolicyType[] values() {
            return (PolicyTypes.VmHomePolicySpec.PolicyType[])$VALUES.clone();
         }

         public static PolicyTypes.VmHomePolicySpec.PolicyType valueOf(String name) {
            if (name == null) {
               throw new NullPointerException();
            } else {
               PolicyTypes.VmHomePolicySpec.PolicyType predefined = (PolicyTypes.VmHomePolicySpec.PolicyType)$NAME_TO_VALUE_MAP.get(name);
               return predefined != null ? predefined : new PolicyTypes.VmHomePolicySpec.PolicyType(name);
            }
         }

         public boolean isUnknown() {
            return this.getEnumValue() == PolicyTypes.VmHomePolicySpec.PolicyType.Values._UNKNOWN;
         }

         public PolicyTypes.VmHomePolicySpec.PolicyType.Values getEnumValue() {
            try {
               return PolicyTypes.VmHomePolicySpec.PolicyType.Values.valueOf(this.name());
            } catch (IllegalArgumentException var2) {
               return PolicyTypes.VmHomePolicySpec.PolicyType.Values._UNKNOWN;
            }
         }

         private Object readResolve() {
            return valueOf(this.name());
         }

         static {
            $VALUES = new PolicyTypes.VmHomePolicySpec.PolicyType[]{USE_SPECIFIED_POLICY, USE_DEFAULT_POLICY};
            $NAME_TO_VALUE_MAP = ApiEnumeration.buildNameMap($VALUES);
         }

         public static enum Values {
            USE_SPECIFIED_POLICY,
            USE_DEFAULT_POLICY,
            _UNKNOWN;
         }
      }
   }
}
