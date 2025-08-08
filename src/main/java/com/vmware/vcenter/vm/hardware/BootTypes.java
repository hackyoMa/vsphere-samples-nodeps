package com.vmware.vcenter.vm.hardware;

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

public interface BootTypes {
   public static final class UpdateSpec implements Serializable, StaticStructure {
      private static final long serialVersionUID = 1L;
      private BootTypes.Type type;
      private Boolean efiLegacyBoot;
      private BootTypes.NetworkProtocol networkProtocol;
      private Long delay;
      private Boolean retry;
      private Long retryDelay;
      private Boolean enterSetupMode;
      protected final StructValue __dynamicStructureFields;

      public UpdateSpec() {
         this(createEmptyStructValue());
      }

      protected UpdateSpec(StructValue __dynamicStructureFields) {
         Validate.notNull(__dynamicStructureFields);
         this.__dynamicStructureFields = __dynamicStructureFields;
      }

      public BootTypes.Type getType() {
         return this.type;
      }

      public void setType(BootTypes.Type type) {
         this.type = type;
      }

      public Boolean getEfiLegacyBoot() {
         return this.efiLegacyBoot;
      }

      public void setEfiLegacyBoot(Boolean efiLegacyBoot) {
         this.efiLegacyBoot = efiLegacyBoot;
      }

      public BootTypes.NetworkProtocol getNetworkProtocol() {
         return this.networkProtocol;
      }

      public void setNetworkProtocol(BootTypes.NetworkProtocol networkProtocol) {
         this.networkProtocol = networkProtocol;
      }

      public Long getDelay() {
         return this.delay;
      }

      public void setDelay(Long delay) {
         this.delay = delay;
      }

      public Boolean getRetry() {
         return this.retry;
      }

      public void setRetry(Boolean retry) {
         this.retry = retry;
      }

      public Long getRetryDelay() {
         return this.retryDelay;
      }

      public void setRetryDelay(Long retryDelay) {
         this.retryDelay = retryDelay;
      }

      public Boolean getEnterSetupMode() {
         return this.enterSetupMode;
      }

      public void setEnterSetupMode(Boolean enterSetupMode) {
         this.enterSetupMode = enterSetupMode;
      }

      public StructType _getType() {
         return BootDefinitions.updateSpec;
      }

      public StructValue _getDataValue() {
         StructValue dataValue = this.__dynamicStructureFields.copy();
         this._updateDataValue(dataValue);
         return dataValue;
      }

      protected void _updateDataValue(StructValue structValue) {
         structValue.setField("type", BindingsUtil.toDataValue(this.type, this._getType().getField("type")));
         structValue.setField("efi_legacy_boot", BindingsUtil.toDataValue(this.efiLegacyBoot, this._getType().getField("efi_legacy_boot")));
         structValue.setField("network_protocol", BindingsUtil.toDataValue(this.networkProtocol, this._getType().getField("network_protocol")));
         structValue.setField("delay", BindingsUtil.toDataValue(this.delay, this._getType().getField("delay")));
         structValue.setField("retry", BindingsUtil.toDataValue(this.retry, this._getType().getField("retry")));
         structValue.setField("retry_delay", BindingsUtil.toDataValue(this.retryDelay, this._getType().getField("retry_delay")));
         structValue.setField("enter_setup_mode", BindingsUtil.toDataValue(this.enterSetupMode, this._getType().getField("enter_setup_mode")));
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
         return BootDefinitions.updateSpec;
      }

      public String _getCanonicalName() {
         return this.__dynamicStructureFields.getName();
      }

      public static String _getCanonicalTypeName() {
         return _getClassType().getName();
      }

      public static BootTypes.UpdateSpec _newInstance(StructValue structValue) {
         return new BootTypes.UpdateSpec(structValue);
      }

      private static StructValue createEmptyStructValue() {
         return new StructValue(BootDefinitions.updateSpec.getName());
      }

      public static final class Builder {
         private BootTypes.Type type;
         private Boolean efiLegacyBoot;
         private BootTypes.NetworkProtocol networkProtocol;
         private Long delay;
         private Boolean retry;
         private Long retryDelay;
         private Boolean enterSetupMode;

         public BootTypes.UpdateSpec.Builder setType(BootTypes.Type type) {
            this.type = type;
            return this;
         }

         public BootTypes.UpdateSpec.Builder setEfiLegacyBoot(Boolean efiLegacyBoot) {
            this.efiLegacyBoot = efiLegacyBoot;
            return this;
         }

         public BootTypes.UpdateSpec.Builder setNetworkProtocol(BootTypes.NetworkProtocol networkProtocol) {
            this.networkProtocol = networkProtocol;
            return this;
         }

         public BootTypes.UpdateSpec.Builder setDelay(Long delay) {
            this.delay = delay;
            return this;
         }

         public BootTypes.UpdateSpec.Builder setRetry(Boolean retry) {
            this.retry = retry;
            return this;
         }

         public BootTypes.UpdateSpec.Builder setRetryDelay(Long retryDelay) {
            this.retryDelay = retryDelay;
            return this;
         }

         public BootTypes.UpdateSpec.Builder setEnterSetupMode(Boolean enterSetupMode) {
            this.enterSetupMode = enterSetupMode;
            return this;
         }

         public BootTypes.UpdateSpec build() {
            BootTypes.UpdateSpec result = new BootTypes.UpdateSpec();
            result.setType(this.type);
            result.setEfiLegacyBoot(this.efiLegacyBoot);
            result.setNetworkProtocol(this.networkProtocol);
            result.setDelay(this.delay);
            result.setRetry(this.retry);
            result.setRetryDelay(this.retryDelay);
            result.setEnterSetupMode(this.enterSetupMode);
            return result;
         }
      }
   }

   public static final class CreateSpec implements Serializable, StaticStructure {
      private static final long serialVersionUID = 1L;
      private BootTypes.Type type;
      private Boolean efiLegacyBoot;
      private BootTypes.NetworkProtocol networkProtocol;
      private Long delay;
      private Boolean retry;
      private Long retryDelay;
      private Boolean enterSetupMode;
      protected final StructValue __dynamicStructureFields;

      public CreateSpec() {
         this(createEmptyStructValue());
      }

      protected CreateSpec(StructValue __dynamicStructureFields) {
         Validate.notNull(__dynamicStructureFields);
         this.__dynamicStructureFields = __dynamicStructureFields;
      }

      public BootTypes.Type getType() {
         return this.type;
      }

      public void setType(BootTypes.Type type) {
         this.type = type;
      }

      public Boolean getEfiLegacyBoot() {
         return this.efiLegacyBoot;
      }

      public void setEfiLegacyBoot(Boolean efiLegacyBoot) {
         this.efiLegacyBoot = efiLegacyBoot;
      }

      public BootTypes.NetworkProtocol getNetworkProtocol() {
         return this.networkProtocol;
      }

      public void setNetworkProtocol(BootTypes.NetworkProtocol networkProtocol) {
         this.networkProtocol = networkProtocol;
      }

      public Long getDelay() {
         return this.delay;
      }

      public void setDelay(Long delay) {
         this.delay = delay;
      }

      public Boolean getRetry() {
         return this.retry;
      }

      public void setRetry(Boolean retry) {
         this.retry = retry;
      }

      public Long getRetryDelay() {
         return this.retryDelay;
      }

      public void setRetryDelay(Long retryDelay) {
         this.retryDelay = retryDelay;
      }

      public Boolean getEnterSetupMode() {
         return this.enterSetupMode;
      }

      public void setEnterSetupMode(Boolean enterSetupMode) {
         this.enterSetupMode = enterSetupMode;
      }

      public StructType _getType() {
         return BootDefinitions.createSpec;
      }

      public StructValue _getDataValue() {
         StructValue dataValue = this.__dynamicStructureFields.copy();
         this._updateDataValue(dataValue);
         return dataValue;
      }

      protected void _updateDataValue(StructValue structValue) {
         structValue.setField("type", BindingsUtil.toDataValue(this.type, this._getType().getField("type")));
         structValue.setField("efi_legacy_boot", BindingsUtil.toDataValue(this.efiLegacyBoot, this._getType().getField("efi_legacy_boot")));
         structValue.setField("network_protocol", BindingsUtil.toDataValue(this.networkProtocol, this._getType().getField("network_protocol")));
         structValue.setField("delay", BindingsUtil.toDataValue(this.delay, this._getType().getField("delay")));
         structValue.setField("retry", BindingsUtil.toDataValue(this.retry, this._getType().getField("retry")));
         structValue.setField("retry_delay", BindingsUtil.toDataValue(this.retryDelay, this._getType().getField("retry_delay")));
         structValue.setField("enter_setup_mode", BindingsUtil.toDataValue(this.enterSetupMode, this._getType().getField("enter_setup_mode")));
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
         return BootDefinitions.createSpec;
      }

      public String _getCanonicalName() {
         return this.__dynamicStructureFields.getName();
      }

      public static String _getCanonicalTypeName() {
         return _getClassType().getName();
      }

      public static BootTypes.CreateSpec _newInstance(StructValue structValue) {
         return new BootTypes.CreateSpec(structValue);
      }

      private static StructValue createEmptyStructValue() {
         return new StructValue(BootDefinitions.createSpec.getName());
      }

      public static final class Builder {
         private BootTypes.Type type;
         private Boolean efiLegacyBoot;
         private BootTypes.NetworkProtocol networkProtocol;
         private Long delay;
         private Boolean retry;
         private Long retryDelay;
         private Boolean enterSetupMode;

         public BootTypes.CreateSpec.Builder setType(BootTypes.Type type) {
            this.type = type;
            return this;
         }

         public BootTypes.CreateSpec.Builder setEfiLegacyBoot(Boolean efiLegacyBoot) {
            this.efiLegacyBoot = efiLegacyBoot;
            return this;
         }

         public BootTypes.CreateSpec.Builder setNetworkProtocol(BootTypes.NetworkProtocol networkProtocol) {
            this.networkProtocol = networkProtocol;
            return this;
         }

         public BootTypes.CreateSpec.Builder setDelay(Long delay) {
            this.delay = delay;
            return this;
         }

         public BootTypes.CreateSpec.Builder setRetry(Boolean retry) {
            this.retry = retry;
            return this;
         }

         public BootTypes.CreateSpec.Builder setRetryDelay(Long retryDelay) {
            this.retryDelay = retryDelay;
            return this;
         }

         public BootTypes.CreateSpec.Builder setEnterSetupMode(Boolean enterSetupMode) {
            this.enterSetupMode = enterSetupMode;
            return this;
         }

         public BootTypes.CreateSpec build() {
            BootTypes.CreateSpec result = new BootTypes.CreateSpec();
            result.setType(this.type);
            result.setEfiLegacyBoot(this.efiLegacyBoot);
            result.setNetworkProtocol(this.networkProtocol);
            result.setDelay(this.delay);
            result.setRetry(this.retry);
            result.setRetryDelay(this.retryDelay);
            result.setEnterSetupMode(this.enterSetupMode);
            return result;
         }
      }
   }

   public static final class Info implements Serializable, StaticStructure {
      private static final long serialVersionUID = 1L;
      private BootTypes.Type type;
      private Boolean efiLegacyBoot;
      private BootTypes.NetworkProtocol networkProtocol;
      private long delay;
      private boolean retry;
      private long retryDelay;
      private boolean enterSetupMode;
      protected final StructValue __dynamicStructureFields;

      public Info() {
         this(createEmptyStructValue());
      }

      protected Info(StructValue __dynamicStructureFields) {
         Validate.notNull(__dynamicStructureFields);
         this.__dynamicStructureFields = __dynamicStructureFields;
      }

      public BootTypes.Type getType() {
         return this.type;
      }

      public void setType(BootTypes.Type type) {
         this.type = type;
      }

      public Boolean getEfiLegacyBoot() {
         return this.efiLegacyBoot;
      }

      public void setEfiLegacyBoot(Boolean efiLegacyBoot) {
         this.efiLegacyBoot = efiLegacyBoot;
      }

      public BootTypes.NetworkProtocol getNetworkProtocol() {
         return this.networkProtocol;
      }

      public void setNetworkProtocol(BootTypes.NetworkProtocol networkProtocol) {
         this.networkProtocol = networkProtocol;
      }

      public long getDelay() {
         return this.delay;
      }

      public void setDelay(long delay) {
         this.delay = delay;
      }

      public boolean getRetry() {
         return this.retry;
      }

      public void setRetry(boolean retry) {
         this.retry = retry;
      }

      public long getRetryDelay() {
         return this.retryDelay;
      }

      public void setRetryDelay(long retryDelay) {
         this.retryDelay = retryDelay;
      }

      public boolean getEnterSetupMode() {
         return this.enterSetupMode;
      }

      public void setEnterSetupMode(boolean enterSetupMode) {
         this.enterSetupMode = enterSetupMode;
      }

      public StructType _getType() {
         return BootDefinitions.info;
      }

      public StructValue _getDataValue() {
         StructValue dataValue = this.__dynamicStructureFields.copy();
         this._updateDataValue(dataValue);
         return dataValue;
      }

      protected void _updateDataValue(StructValue structValue) {
         structValue.setField("type", BindingsUtil.toDataValue(this.type, this._getType().getField("type")));
         structValue.setField("efi_legacy_boot", BindingsUtil.toDataValue(this.efiLegacyBoot, this._getType().getField("efi_legacy_boot")));
         structValue.setField("network_protocol", BindingsUtil.toDataValue(this.networkProtocol, this._getType().getField("network_protocol")));
         structValue.setField("delay", BindingsUtil.toDataValue(this.delay, this._getType().getField("delay")));
         structValue.setField("retry", BindingsUtil.toDataValue(this.retry, this._getType().getField("retry")));
         structValue.setField("retry_delay", BindingsUtil.toDataValue(this.retryDelay, this._getType().getField("retry_delay")));
         structValue.setField("enter_setup_mode", BindingsUtil.toDataValue(this.enterSetupMode, this._getType().getField("enter_setup_mode")));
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
         return BootDefinitions.info;
      }

      public String _getCanonicalName() {
         return this.__dynamicStructureFields.getName();
      }

      public static String _getCanonicalTypeName() {
         return _getClassType().getName();
      }

      public static BootTypes.Info _newInstance(StructValue structValue) {
         return new BootTypes.Info(structValue);
      }

      private static StructValue createEmptyStructValue() {
         return new StructValue(BootDefinitions.info.getName());
      }

      public static final class Builder {
         private BootTypes.Type type;
         private Boolean efiLegacyBoot;
         private BootTypes.NetworkProtocol networkProtocol;
         private long delay;
         private boolean retry;
         private long retryDelay;
         private boolean enterSetupMode;

         public Builder(BootTypes.Type type, long delay, boolean retry, long retryDelay, boolean enterSetupMode) {
            this.type = type;
            this.delay = delay;
            this.retry = retry;
            this.retryDelay = retryDelay;
            this.enterSetupMode = enterSetupMode;
         }

         public BootTypes.Info.Builder setEfiLegacyBoot(Boolean efiLegacyBoot) {
            this.efiLegacyBoot = efiLegacyBoot;
            return this;
         }

         public BootTypes.Info.Builder setNetworkProtocol(BootTypes.NetworkProtocol networkProtocol) {
            this.networkProtocol = networkProtocol;
            return this;
         }

         public BootTypes.Info build() {
            BootTypes.Info result = new BootTypes.Info();
            result.setType(this.type);
            result.setEfiLegacyBoot(this.efiLegacyBoot);
            result.setNetworkProtocol(this.networkProtocol);
            result.setDelay(this.delay);
            result.setRetry(this.retry);
            result.setRetryDelay(this.retryDelay);
            result.setEnterSetupMode(this.enterSetupMode);
            return result;
         }
      }
   }

   public static final class NetworkProtocol extends ApiEnumeration<BootTypes.NetworkProtocol> {
      public static final BootTypes.NetworkProtocol IPV4 = new BootTypes.NetworkProtocol("IPV4");
      public static final BootTypes.NetworkProtocol IPV6 = new BootTypes.NetworkProtocol("IPV6");
      private static final long serialVersionUID = 1L;
      private static final BootTypes.NetworkProtocol[] $VALUES;
      private static final Map<String, BootTypes.NetworkProtocol> $NAME_TO_VALUE_MAP;

      private NetworkProtocol() {
         super(BootTypes.NetworkProtocol.Values._UNKNOWN.name());
      }

      private NetworkProtocol(String name) {
         super(name);
      }

      public static BootTypes.NetworkProtocol[] values() {
         return (BootTypes.NetworkProtocol[])$VALUES.clone();
      }

      public static BootTypes.NetworkProtocol valueOf(String name) {
         if (name == null) {
            throw new NullPointerException();
         } else {
            BootTypes.NetworkProtocol predefined = (BootTypes.NetworkProtocol)$NAME_TO_VALUE_MAP.get(name);
            return predefined != null ? predefined : new BootTypes.NetworkProtocol(name);
         }
      }

      public boolean isUnknown() {
         return this.getEnumValue() == BootTypes.NetworkProtocol.Values._UNKNOWN;
      }

      public BootTypes.NetworkProtocol.Values getEnumValue() {
         try {
            return BootTypes.NetworkProtocol.Values.valueOf(this.name());
         } catch (IllegalArgumentException var2) {
            return BootTypes.NetworkProtocol.Values._UNKNOWN;
         }
      }

      private Object readResolve() {
         return valueOf(this.name());
      }

      static {
         $VALUES = new BootTypes.NetworkProtocol[]{IPV4, IPV6};
         $NAME_TO_VALUE_MAP = ApiEnumeration.buildNameMap($VALUES);
      }

      public static enum Values {
         IPV4,
         IPV6,
         _UNKNOWN;
      }
   }

   public static final class Type extends ApiEnumeration<BootTypes.Type> {
      public static final BootTypes.Type BIOS = new BootTypes.Type("BIOS");
      public static final BootTypes.Type EFI = new BootTypes.Type("EFI");
      private static final long serialVersionUID = 1L;
      private static final BootTypes.Type[] $VALUES;
      private static final Map<String, BootTypes.Type> $NAME_TO_VALUE_MAP;

      private Type() {
         super(BootTypes.Type.Values._UNKNOWN.name());
      }

      private Type(String name) {
         super(name);
      }

      public static BootTypes.Type[] values() {
         return (BootTypes.Type[])$VALUES.clone();
      }

      public static BootTypes.Type valueOf(String name) {
         if (name == null) {
            throw new NullPointerException();
         } else {
            BootTypes.Type predefined = (BootTypes.Type)$NAME_TO_VALUE_MAP.get(name);
            return predefined != null ? predefined : new BootTypes.Type(name);
         }
      }

      public boolean isUnknown() {
         return this.getEnumValue() == BootTypes.Type.Values._UNKNOWN;
      }

      public BootTypes.Type.Values getEnumValue() {
         try {
            return BootTypes.Type.Values.valueOf(this.name());
         } catch (IllegalArgumentException var2) {
            return BootTypes.Type.Values._UNKNOWN;
         }
      }

      private Object readResolve() {
         return valueOf(this.name());
      }

      static {
         $VALUES = new BootTypes.Type[]{BIOS, EFI};
         $NAME_TO_VALUE_MAP = ApiEnumeration.buildNameMap($VALUES);
      }

      public static enum Values {
         BIOS,
         EFI,
         _UNKNOWN;
      }
   }
}
