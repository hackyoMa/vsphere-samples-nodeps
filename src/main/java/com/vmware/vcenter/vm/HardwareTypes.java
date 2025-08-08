package com.vmware.vcenter.vm;

import com.vmware.vapi.bindings.ApiEnumeration;
import com.vmware.vapi.bindings.ApiError;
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

public interface HardwareTypes {
   public static final class UpdateSpec implements Serializable, StaticStructure {
      private static final long serialVersionUID = 1L;
      private HardwareTypes.UpgradePolicy upgradePolicy;
      private HardwareTypes.Version upgradeVersion;
      protected final StructValue __dynamicStructureFields;

      public UpdateSpec() {
         this(createEmptyStructValue());
      }

      protected UpdateSpec(StructValue __dynamicStructureFields) {
         Validate.notNull(__dynamicStructureFields);
         this.__dynamicStructureFields = __dynamicStructureFields;
      }

      public HardwareTypes.UpgradePolicy getUpgradePolicy() {
         return this.upgradePolicy;
      }

      public void setUpgradePolicy(HardwareTypes.UpgradePolicy upgradePolicy) {
         this.upgradePolicy = upgradePolicy;
      }

      public HardwareTypes.Version getUpgradeVersion() {
         return this.upgradeVersion;
      }

      public void setUpgradeVersion(HardwareTypes.Version upgradeVersion) {
         this.upgradeVersion = upgradeVersion;
      }

      public StructType _getType() {
         return HardwareDefinitions.updateSpec;
      }

      public StructValue _getDataValue() {
         StructValue dataValue = this.__dynamicStructureFields.copy();
         this._updateDataValue(dataValue);
         return dataValue;
      }

      protected void _updateDataValue(StructValue structValue) {
         structValue.setField("upgrade_policy", BindingsUtil.toDataValue(this.upgradePolicy, this._getType().getField("upgrade_policy")));
         structValue.setField("upgrade_version", BindingsUtil.toDataValue(this.upgradeVersion, this._getType().getField("upgrade_version")));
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
         return HardwareDefinitions.updateSpec;
      }

      public String _getCanonicalName() {
         return this.__dynamicStructureFields.getName();
      }

      public static String _getCanonicalTypeName() {
         return _getClassType().getName();
      }

      public static HardwareTypes.UpdateSpec _newInstance(StructValue structValue) {
         return new HardwareTypes.UpdateSpec(structValue);
      }

      private static StructValue createEmptyStructValue() {
         return new StructValue(HardwareDefinitions.updateSpec.getName());
      }

      public static final class Builder {
         private HardwareTypes.UpgradePolicy upgradePolicy;
         private HardwareTypes.Version upgradeVersion;

         public HardwareTypes.UpdateSpec.Builder setUpgradePolicy(HardwareTypes.UpgradePolicy upgradePolicy) {
            this.upgradePolicy = upgradePolicy;
            return this;
         }

         public HardwareTypes.UpdateSpec.Builder setUpgradeVersion(HardwareTypes.Version upgradeVersion) {
            this.upgradeVersion = upgradeVersion;
            return this;
         }

         public HardwareTypes.UpdateSpec build() {
            HardwareTypes.UpdateSpec result = new HardwareTypes.UpdateSpec();
            result.setUpgradePolicy(this.upgradePolicy);
            result.setUpgradeVersion(this.upgradeVersion);
            return result;
         }
      }
   }

   public static final class Info implements Serializable, StaticStructure {
      private static final long serialVersionUID = 1L;
      private HardwareTypes.Version version;
      private HardwareTypes.UpgradePolicy upgradePolicy;
      private HardwareTypes.Version upgradeVersion;
      private HardwareTypes.UpgradeStatus upgradeStatus;
      private ApiError upgradeError;
      protected final StructValue __dynamicStructureFields;

      public Info() {
         this(createEmptyStructValue());
      }

      protected Info(StructValue __dynamicStructureFields) {
         Validate.notNull(__dynamicStructureFields);
         this.__dynamicStructureFields = __dynamicStructureFields;
      }

      public HardwareTypes.Version getVersion() {
         return this.version;
      }

      public void setVersion(HardwareTypes.Version version) {
         this.version = version;
      }

      public HardwareTypes.UpgradePolicy getUpgradePolicy() {
         return this.upgradePolicy;
      }

      public void setUpgradePolicy(HardwareTypes.UpgradePolicy upgradePolicy) {
         this.upgradePolicy = upgradePolicy;
      }

      public HardwareTypes.Version getUpgradeVersion() {
         return this.upgradeVersion;
      }

      public void setUpgradeVersion(HardwareTypes.Version upgradeVersion) {
         this.upgradeVersion = upgradeVersion;
      }

      public HardwareTypes.UpgradeStatus getUpgradeStatus() {
         return this.upgradeStatus;
      }

      public void setUpgradeStatus(HardwareTypes.UpgradeStatus upgradeStatus) {
         this.upgradeStatus = upgradeStatus;
      }

      public ApiError getUpgradeError() {
         return this.upgradeError;
      }

      public void setUpgradeError(ApiError upgradeError) {
         this.upgradeError = upgradeError;
      }

      public StructType _getType() {
         return HardwareDefinitions.info;
      }

      public StructValue _getDataValue() {
         StructValue dataValue = this.__dynamicStructureFields.copy();
         this._updateDataValue(dataValue);
         return dataValue;
      }

      protected void _updateDataValue(StructValue structValue) {
         structValue.setField("version", BindingsUtil.toDataValue(this.version, this._getType().getField("version")));
         structValue.setField("upgrade_policy", BindingsUtil.toDataValue(this.upgradePolicy, this._getType().getField("upgrade_policy")));
         structValue.setField("upgrade_version", BindingsUtil.toDataValue(this.upgradeVersion, this._getType().getField("upgrade_version")));
         structValue.setField("upgrade_status", BindingsUtil.toDataValue(this.upgradeStatus, this._getType().getField("upgrade_status")));
         structValue.setField("upgrade_error", BindingsUtil.toDataValue(this.upgradeError, this._getType().getField("upgrade_error")));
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
         return HardwareDefinitions.info;
      }

      public String _getCanonicalName() {
         return this.__dynamicStructureFields.getName();
      }

      public static String _getCanonicalTypeName() {
         return _getClassType().getName();
      }

      public static HardwareTypes.Info _newInstance(StructValue structValue) {
         return new HardwareTypes.Info(structValue);
      }

      private static StructValue createEmptyStructValue() {
         return new StructValue(HardwareDefinitions.info.getName());
      }

      public static final class Builder {
         private HardwareTypes.Version version;
         private HardwareTypes.UpgradePolicy upgradePolicy;
         private HardwareTypes.Version upgradeVersion;
         private HardwareTypes.UpgradeStatus upgradeStatus;
         private ApiError upgradeError;

         public Builder(HardwareTypes.Version version, HardwareTypes.UpgradePolicy upgradePolicy, HardwareTypes.UpgradeStatus upgradeStatus) {
            this.version = version;
            this.upgradePolicy = upgradePolicy;
            this.upgradeStatus = upgradeStatus;
         }

         public HardwareTypes.Info.Builder setUpgradeVersion(HardwareTypes.Version upgradeVersion) {
            this.upgradeVersion = upgradeVersion;
            return this;
         }

         public HardwareTypes.Info.Builder setUpgradeError(ApiError upgradeError) {
            this.upgradeError = upgradeError;
            return this;
         }

         public HardwareTypes.Info build() {
            HardwareTypes.Info result = new HardwareTypes.Info();
            result.setVersion(this.version);
            result.setUpgradePolicy(this.upgradePolicy);
            result.setUpgradeVersion(this.upgradeVersion);
            result.setUpgradeStatus(this.upgradeStatus);
            result.setUpgradeError(this.upgradeError);
            return result;
         }
      }
   }

   public static final class UpgradeStatus extends ApiEnumeration<HardwareTypes.UpgradeStatus> {
      public static final HardwareTypes.UpgradeStatus NONE = new HardwareTypes.UpgradeStatus("NONE");
      public static final HardwareTypes.UpgradeStatus PENDING = new HardwareTypes.UpgradeStatus("PENDING");
      public static final HardwareTypes.UpgradeStatus SUCCESS = new HardwareTypes.UpgradeStatus("SUCCESS");
      public static final HardwareTypes.UpgradeStatus FAILED = new HardwareTypes.UpgradeStatus("FAILED");
      private static final long serialVersionUID = 1L;
      private static final HardwareTypes.UpgradeStatus[] $VALUES;
      private static final Map<String, HardwareTypes.UpgradeStatus> $NAME_TO_VALUE_MAP;

      private UpgradeStatus() {
         super(HardwareTypes.UpgradeStatus.Values._UNKNOWN.name());
      }

      private UpgradeStatus(String name) {
         super(name);
      }

      public static HardwareTypes.UpgradeStatus[] values() {
         return (HardwareTypes.UpgradeStatus[])$VALUES.clone();
      }

      public static HardwareTypes.UpgradeStatus valueOf(String name) {
         if (name == null) {
            throw new NullPointerException();
         } else {
            HardwareTypes.UpgradeStatus predefined = (HardwareTypes.UpgradeStatus)$NAME_TO_VALUE_MAP.get(name);
            return predefined != null ? predefined : new HardwareTypes.UpgradeStatus(name);
         }
      }

      public boolean isUnknown() {
         return this.getEnumValue() == HardwareTypes.UpgradeStatus.Values._UNKNOWN;
      }

      public HardwareTypes.UpgradeStatus.Values getEnumValue() {
         try {
            return HardwareTypes.UpgradeStatus.Values.valueOf(this.name());
         } catch (IllegalArgumentException var2) {
            return HardwareTypes.UpgradeStatus.Values._UNKNOWN;
         }
      }

      private Object readResolve() {
         return valueOf(this.name());
      }

      static {
         $VALUES = new HardwareTypes.UpgradeStatus[]{NONE, PENDING, SUCCESS, FAILED};
         $NAME_TO_VALUE_MAP = ApiEnumeration.buildNameMap($VALUES);
      }

      public static enum Values {
         NONE,
         PENDING,
         SUCCESS,
         FAILED,
         _UNKNOWN;
      }
   }

   public static final class UpgradePolicy extends ApiEnumeration<HardwareTypes.UpgradePolicy> {
      public static final HardwareTypes.UpgradePolicy NEVER = new HardwareTypes.UpgradePolicy("NEVER");
      public static final HardwareTypes.UpgradePolicy AFTER_CLEAN_SHUTDOWN = new HardwareTypes.UpgradePolicy("AFTER_CLEAN_SHUTDOWN");
      public static final HardwareTypes.UpgradePolicy ALWAYS = new HardwareTypes.UpgradePolicy("ALWAYS");
      private static final long serialVersionUID = 1L;
      private static final HardwareTypes.UpgradePolicy[] $VALUES;
      private static final Map<String, HardwareTypes.UpgradePolicy> $NAME_TO_VALUE_MAP;

      private UpgradePolicy() {
         super(HardwareTypes.UpgradePolicy.Values._UNKNOWN.name());
      }

      private UpgradePolicy(String name) {
         super(name);
      }

      public static HardwareTypes.UpgradePolicy[] values() {
         return (HardwareTypes.UpgradePolicy[])$VALUES.clone();
      }

      public static HardwareTypes.UpgradePolicy valueOf(String name) {
         if (name == null) {
            throw new NullPointerException();
         } else {
            HardwareTypes.UpgradePolicy predefined = (HardwareTypes.UpgradePolicy)$NAME_TO_VALUE_MAP.get(name);
            return predefined != null ? predefined : new HardwareTypes.UpgradePolicy(name);
         }
      }

      public boolean isUnknown() {
         return this.getEnumValue() == HardwareTypes.UpgradePolicy.Values._UNKNOWN;
      }

      public HardwareTypes.UpgradePolicy.Values getEnumValue() {
         try {
            return HardwareTypes.UpgradePolicy.Values.valueOf(this.name());
         } catch (IllegalArgumentException var2) {
            return HardwareTypes.UpgradePolicy.Values._UNKNOWN;
         }
      }

      private Object readResolve() {
         return valueOf(this.name());
      }

      static {
         $VALUES = new HardwareTypes.UpgradePolicy[]{NEVER, AFTER_CLEAN_SHUTDOWN, ALWAYS};
         $NAME_TO_VALUE_MAP = ApiEnumeration.buildNameMap($VALUES);
      }

      public static enum Values {
         NEVER,
         AFTER_CLEAN_SHUTDOWN,
         ALWAYS,
         _UNKNOWN;
      }
   }

   public static final class Version extends ApiEnumeration<HardwareTypes.Version> {
      public static final HardwareTypes.Version VMX_03 = new HardwareTypes.Version("VMX_03");
      public static final HardwareTypes.Version VMX_04 = new HardwareTypes.Version("VMX_04");
      public static final HardwareTypes.Version VMX_06 = new HardwareTypes.Version("VMX_06");
      public static final HardwareTypes.Version VMX_07 = new HardwareTypes.Version("VMX_07");
      public static final HardwareTypes.Version VMX_08 = new HardwareTypes.Version("VMX_08");
      public static final HardwareTypes.Version VMX_09 = new HardwareTypes.Version("VMX_09");
      public static final HardwareTypes.Version VMX_10 = new HardwareTypes.Version("VMX_10");
      public static final HardwareTypes.Version VMX_11 = new HardwareTypes.Version("VMX_11");
      public static final HardwareTypes.Version VMX_12 = new HardwareTypes.Version("VMX_12");
      public static final HardwareTypes.Version VMX_13 = new HardwareTypes.Version("VMX_13");
      public static final HardwareTypes.Version VMX_14 = new HardwareTypes.Version("VMX_14");
      private static final long serialVersionUID = 1L;
      private static final HardwareTypes.Version[] $VALUES;
      private static final Map<String, HardwareTypes.Version> $NAME_TO_VALUE_MAP;

      private Version() {
         super(HardwareTypes.Version.Values._UNKNOWN.name());
      }

      private Version(String name) {
         super(name);
      }

      public static HardwareTypes.Version[] values() {
         return (HardwareTypes.Version[])$VALUES.clone();
      }

      public static HardwareTypes.Version valueOf(String name) {
         if (name == null) {
            throw new NullPointerException();
         } else {
            HardwareTypes.Version predefined = (HardwareTypes.Version)$NAME_TO_VALUE_MAP.get(name);
            return predefined != null ? predefined : new HardwareTypes.Version(name);
         }
      }

      public boolean isUnknown() {
         return this.getEnumValue() == HardwareTypes.Version.Values._UNKNOWN;
      }

      public HardwareTypes.Version.Values getEnumValue() {
         try {
            return HardwareTypes.Version.Values.valueOf(this.name());
         } catch (IllegalArgumentException var2) {
            return HardwareTypes.Version.Values._UNKNOWN;
         }
      }

      private Object readResolve() {
         return valueOf(this.name());
      }

      static {
         $VALUES = new HardwareTypes.Version[]{VMX_03, VMX_04, VMX_06, VMX_07, VMX_08, VMX_09, VMX_10, VMX_11, VMX_12, VMX_13, VMX_14};
         $NAME_TO_VALUE_MAP = ApiEnumeration.buildNameMap($VALUES);
      }

      public static enum Values {
         VMX_03,
         VMX_04,
         VMX_06,
         VMX_07,
         VMX_08,
         VMX_09,
         VMX_10,
         VMX_11,
         VMX_12,
         VMX_13,
         VMX_14,
         _UNKNOWN;
      }
   }
}
