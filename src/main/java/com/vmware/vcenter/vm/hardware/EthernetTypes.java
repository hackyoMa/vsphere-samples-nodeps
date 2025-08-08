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

public interface EthernetTypes {
   String RESOURCE_TYPE = "com.vmware.vcenter.vm.hardware.Ethernet";

   public static final class Summary implements Serializable, StaticStructure {
      private static final long serialVersionUID = 1L;
      private String nic;
      protected final StructValue __dynamicStructureFields;

      public Summary() {
         this(createEmptyStructValue());
      }

      protected Summary(StructValue __dynamicStructureFields) {
         Validate.notNull(__dynamicStructureFields);
         this.__dynamicStructureFields = __dynamicStructureFields;
      }

      public String getNic() {
         return this.nic;
      }

      public void setNic(String nic) {
         this.nic = nic;
      }

      public StructType _getType() {
         return EthernetDefinitions.summary;
      }

      public StructValue _getDataValue() {
         StructValue dataValue = this.__dynamicStructureFields.copy();
         this._updateDataValue(dataValue);
         return dataValue;
      }

      protected void _updateDataValue(StructValue structValue) {
         structValue.setField("nic", BindingsUtil.toDataValue(this.nic, this._getType().getField("nic")));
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
         return EthernetDefinitions.summary;
      }

      public String _getCanonicalName() {
         return this.__dynamicStructureFields.getName();
      }

      public static String _getCanonicalTypeName() {
         return _getClassType().getName();
      }

      public static EthernetTypes.Summary _newInstance(StructValue structValue) {
         return new EthernetTypes.Summary(structValue);
      }

      private static StructValue createEmptyStructValue() {
         return new StructValue(EthernetDefinitions.summary.getName());
      }

      public static final class Builder {
         private String nic;

         public Builder(String nic) {
            this.nic = nic;
         }

         public EthernetTypes.Summary build() {
            EthernetTypes.Summary result = new EthernetTypes.Summary();
            result.setNic(this.nic);
            return result;
         }
      }
   }

   public static final class UpdateSpec implements Serializable, StaticStructure {
      private static final long serialVersionUID = 1L;
      private Boolean uptCompatibilityEnabled;
      private EthernetTypes.MacAddressType macType;
      private String macAddress;
      private Boolean wakeOnLanEnabled;
      private EthernetTypes.BackingSpec backing;
      private Boolean startConnected;
      private Boolean allowGuestControl;
      protected final StructValue __dynamicStructureFields;

      public UpdateSpec() {
         this(createEmptyStructValue());
      }

      protected UpdateSpec(StructValue __dynamicStructureFields) {
         Validate.notNull(__dynamicStructureFields);
         this.__dynamicStructureFields = __dynamicStructureFields;
      }

      public Boolean getUptCompatibilityEnabled() {
         return this.uptCompatibilityEnabled;
      }

      public void setUptCompatibilityEnabled(Boolean uptCompatibilityEnabled) {
         this.uptCompatibilityEnabled = uptCompatibilityEnabled;
      }

      public EthernetTypes.MacAddressType getMacType() {
         return this.macType;
      }

      public void setMacType(EthernetTypes.MacAddressType macType) {
         this.macType = macType;
      }

      public String getMacAddress() {
         return this.macAddress;
      }

      public void setMacAddress(String macAddress) {
         this.macAddress = macAddress;
      }

      public Boolean getWakeOnLanEnabled() {
         return this.wakeOnLanEnabled;
      }

      public void setWakeOnLanEnabled(Boolean wakeOnLanEnabled) {
         this.wakeOnLanEnabled = wakeOnLanEnabled;
      }

      public EthernetTypes.BackingSpec getBacking() {
         return this.backing;
      }

      public void setBacking(EthernetTypes.BackingSpec backing) {
         this.backing = backing;
      }

      public Boolean getStartConnected() {
         return this.startConnected;
      }

      public void setStartConnected(Boolean startConnected) {
         this.startConnected = startConnected;
      }

      public Boolean getAllowGuestControl() {
         return this.allowGuestControl;
      }

      public void setAllowGuestControl(Boolean allowGuestControl) {
         this.allowGuestControl = allowGuestControl;
      }

      public StructType _getType() {
         return EthernetDefinitions.updateSpec;
      }

      public StructValue _getDataValue() {
         StructValue dataValue = this.__dynamicStructureFields.copy();
         this._updateDataValue(dataValue);
         return dataValue;
      }

      protected void _updateDataValue(StructValue structValue) {
         structValue.setField("upt_compatibility_enabled", BindingsUtil.toDataValue(this.uptCompatibilityEnabled, this._getType().getField("upt_compatibility_enabled")));
         structValue.setField("mac_type", BindingsUtil.toDataValue(this.macType, this._getType().getField("mac_type")));
         structValue.setField("mac_address", BindingsUtil.toDataValue(this.macAddress, this._getType().getField("mac_address")));
         structValue.setField("wake_on_lan_enabled", BindingsUtil.toDataValue(this.wakeOnLanEnabled, this._getType().getField("wake_on_lan_enabled")));
         structValue.setField("backing", BindingsUtil.toDataValue(this.backing, this._getType().getField("backing")));
         structValue.setField("start_connected", BindingsUtil.toDataValue(this.startConnected, this._getType().getField("start_connected")));
         structValue.setField("allow_guest_control", BindingsUtil.toDataValue(this.allowGuestControl, this._getType().getField("allow_guest_control")));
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
         return EthernetDefinitions.updateSpec;
      }

      public String _getCanonicalName() {
         return this.__dynamicStructureFields.getName();
      }

      public static String _getCanonicalTypeName() {
         return _getClassType().getName();
      }

      public static EthernetTypes.UpdateSpec _newInstance(StructValue structValue) {
         return new EthernetTypes.UpdateSpec(structValue);
      }

      private static StructValue createEmptyStructValue() {
         return new StructValue(EthernetDefinitions.updateSpec.getName());
      }

      public static final class Builder {
         private Boolean uptCompatibilityEnabled;
         private EthernetTypes.MacAddressType macType;
         private String macAddress;
         private Boolean wakeOnLanEnabled;
         private EthernetTypes.BackingSpec backing;
         private Boolean startConnected;
         private Boolean allowGuestControl;

         public EthernetTypes.UpdateSpec.Builder setUptCompatibilityEnabled(Boolean uptCompatibilityEnabled) {
            this.uptCompatibilityEnabled = uptCompatibilityEnabled;
            return this;
         }

         public EthernetTypes.UpdateSpec.Builder setMacType(EthernetTypes.MacAddressType macType) {
            this.macType = macType;
            return this;
         }

         public EthernetTypes.UpdateSpec.Builder setMacAddress(String macAddress) {
            this.macAddress = macAddress;
            return this;
         }

         public EthernetTypes.UpdateSpec.Builder setWakeOnLanEnabled(Boolean wakeOnLanEnabled) {
            this.wakeOnLanEnabled = wakeOnLanEnabled;
            return this;
         }

         public EthernetTypes.UpdateSpec.Builder setBacking(EthernetTypes.BackingSpec backing) {
            this.backing = backing;
            return this;
         }

         public EthernetTypes.UpdateSpec.Builder setStartConnected(Boolean startConnected) {
            this.startConnected = startConnected;
            return this;
         }

         public EthernetTypes.UpdateSpec.Builder setAllowGuestControl(Boolean allowGuestControl) {
            this.allowGuestControl = allowGuestControl;
            return this;
         }

         public EthernetTypes.UpdateSpec build() {
            EthernetTypes.UpdateSpec result = new EthernetTypes.UpdateSpec();
            result.setUptCompatibilityEnabled(this.uptCompatibilityEnabled);
            result.setMacType(this.macType);
            result.setMacAddress(this.macAddress);
            result.setWakeOnLanEnabled(this.wakeOnLanEnabled);
            result.setBacking(this.backing);
            result.setStartConnected(this.startConnected);
            result.setAllowGuestControl(this.allowGuestControl);
            return result;
         }
      }
   }

   public static final class CreateSpec implements Serializable, StaticStructure {
      private static final long serialVersionUID = 1L;
      private EthernetTypes.EmulationType type;
      private Boolean uptCompatibilityEnabled;
      private EthernetTypes.MacAddressType macType;
      private String macAddress;
      private Long pciSlotNumber;
      private Boolean wakeOnLanEnabled;
      private EthernetTypes.BackingSpec backing;
      private Boolean startConnected;
      private Boolean allowGuestControl;
      protected final StructValue __dynamicStructureFields;

      public CreateSpec() {
         this(createEmptyStructValue());
      }

      protected CreateSpec(StructValue __dynamicStructureFields) {
         Validate.notNull(__dynamicStructureFields);
         this.__dynamicStructureFields = __dynamicStructureFields;
      }

      public EthernetTypes.EmulationType getType() {
         return this.type;
      }

      public void setType(EthernetTypes.EmulationType type) {
         this.type = type;
      }

      public Boolean getUptCompatibilityEnabled() {
         return this.uptCompatibilityEnabled;
      }

      public void setUptCompatibilityEnabled(Boolean uptCompatibilityEnabled) {
         this.uptCompatibilityEnabled = uptCompatibilityEnabled;
      }

      public EthernetTypes.MacAddressType getMacType() {
         return this.macType;
      }

      public void setMacType(EthernetTypes.MacAddressType macType) {
         this.macType = macType;
      }

      public String getMacAddress() {
         return this.macAddress;
      }

      public void setMacAddress(String macAddress) {
         this.macAddress = macAddress;
      }

      public Long getPciSlotNumber() {
         return this.pciSlotNumber;
      }

      public void setPciSlotNumber(Long pciSlotNumber) {
         this.pciSlotNumber = pciSlotNumber;
      }

      public Boolean getWakeOnLanEnabled() {
         return this.wakeOnLanEnabled;
      }

      public void setWakeOnLanEnabled(Boolean wakeOnLanEnabled) {
         this.wakeOnLanEnabled = wakeOnLanEnabled;
      }

      public EthernetTypes.BackingSpec getBacking() {
         return this.backing;
      }

      public void setBacking(EthernetTypes.BackingSpec backing) {
         this.backing = backing;
      }

      public Boolean getStartConnected() {
         return this.startConnected;
      }

      public void setStartConnected(Boolean startConnected) {
         this.startConnected = startConnected;
      }

      public Boolean getAllowGuestControl() {
         return this.allowGuestControl;
      }

      public void setAllowGuestControl(Boolean allowGuestControl) {
         this.allowGuestControl = allowGuestControl;
      }

      public StructType _getType() {
         return EthernetDefinitions.createSpec;
      }

      public StructValue _getDataValue() {
         StructValue dataValue = this.__dynamicStructureFields.copy();
         this._updateDataValue(dataValue);
         return dataValue;
      }

      protected void _updateDataValue(StructValue structValue) {
         structValue.setField("type", BindingsUtil.toDataValue(this.type, this._getType().getField("type")));
         structValue.setField("upt_compatibility_enabled", BindingsUtil.toDataValue(this.uptCompatibilityEnabled, this._getType().getField("upt_compatibility_enabled")));
         structValue.setField("mac_type", BindingsUtil.toDataValue(this.macType, this._getType().getField("mac_type")));
         structValue.setField("mac_address", BindingsUtil.toDataValue(this.macAddress, this._getType().getField("mac_address")));
         structValue.setField("pci_slot_number", BindingsUtil.toDataValue(this.pciSlotNumber, this._getType().getField("pci_slot_number")));
         structValue.setField("wake_on_lan_enabled", BindingsUtil.toDataValue(this.wakeOnLanEnabled, this._getType().getField("wake_on_lan_enabled")));
         structValue.setField("backing", BindingsUtil.toDataValue(this.backing, this._getType().getField("backing")));
         structValue.setField("start_connected", BindingsUtil.toDataValue(this.startConnected, this._getType().getField("start_connected")));
         structValue.setField("allow_guest_control", BindingsUtil.toDataValue(this.allowGuestControl, this._getType().getField("allow_guest_control")));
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
         return EthernetDefinitions.createSpec;
      }

      public String _getCanonicalName() {
         return this.__dynamicStructureFields.getName();
      }

      public static String _getCanonicalTypeName() {
         return _getClassType().getName();
      }

      public static EthernetTypes.CreateSpec _newInstance(StructValue structValue) {
         return new EthernetTypes.CreateSpec(structValue);
      }

      private static StructValue createEmptyStructValue() {
         return new StructValue(EthernetDefinitions.createSpec.getName());
      }

      public static final class Builder {
         private EthernetTypes.EmulationType type;
         private Boolean uptCompatibilityEnabled;
         private EthernetTypes.MacAddressType macType;
         private String macAddress;
         private Long pciSlotNumber;
         private Boolean wakeOnLanEnabled;
         private EthernetTypes.BackingSpec backing;
         private Boolean startConnected;
         private Boolean allowGuestControl;

         public EthernetTypes.CreateSpec.Builder setType(EthernetTypes.EmulationType type) {
            this.type = type;
            return this;
         }

         public EthernetTypes.CreateSpec.Builder setUptCompatibilityEnabled(Boolean uptCompatibilityEnabled) {
            this.uptCompatibilityEnabled = uptCompatibilityEnabled;
            return this;
         }

         public EthernetTypes.CreateSpec.Builder setMacType(EthernetTypes.MacAddressType macType) {
            this.macType = macType;
            return this;
         }

         public EthernetTypes.CreateSpec.Builder setMacAddress(String macAddress) {
            this.macAddress = macAddress;
            return this;
         }

         public EthernetTypes.CreateSpec.Builder setPciSlotNumber(Long pciSlotNumber) {
            this.pciSlotNumber = pciSlotNumber;
            return this;
         }

         public EthernetTypes.CreateSpec.Builder setWakeOnLanEnabled(Boolean wakeOnLanEnabled) {
            this.wakeOnLanEnabled = wakeOnLanEnabled;
            return this;
         }

         public EthernetTypes.CreateSpec.Builder setBacking(EthernetTypes.BackingSpec backing) {
            this.backing = backing;
            return this;
         }

         public EthernetTypes.CreateSpec.Builder setStartConnected(Boolean startConnected) {
            this.startConnected = startConnected;
            return this;
         }

         public EthernetTypes.CreateSpec.Builder setAllowGuestControl(Boolean allowGuestControl) {
            this.allowGuestControl = allowGuestControl;
            return this;
         }

         public EthernetTypes.CreateSpec build() {
            EthernetTypes.CreateSpec result = new EthernetTypes.CreateSpec();
            result.setType(this.type);
            result.setUptCompatibilityEnabled(this.uptCompatibilityEnabled);
            result.setMacType(this.macType);
            result.setMacAddress(this.macAddress);
            result.setPciSlotNumber(this.pciSlotNumber);
            result.setWakeOnLanEnabled(this.wakeOnLanEnabled);
            result.setBacking(this.backing);
            result.setStartConnected(this.startConnected);
            result.setAllowGuestControl(this.allowGuestControl);
            return result;
         }
      }
   }

   public static final class Info implements Serializable, StaticStructure {
      private static final long serialVersionUID = 1L;
      private String label;
      private EthernetTypes.EmulationType type;
      private Boolean uptCompatibilityEnabled;
      private EthernetTypes.MacAddressType macType;
      private String macAddress;
      private Long pciSlotNumber;
      private boolean wakeOnLanEnabled;
      private EthernetTypes.BackingInfo backing;
      private ConnectionState state;
      private boolean startConnected;
      private boolean allowGuestControl;
      protected final StructValue __dynamicStructureFields;

      public Info() {
         this(createEmptyStructValue());
      }

      protected Info(StructValue __dynamicStructureFields) {
         Validate.notNull(__dynamicStructureFields);
         this.__dynamicStructureFields = __dynamicStructureFields;
      }

      public String getLabel() {
         return this.label;
      }

      public void setLabel(String label) {
         this.label = label;
      }

      public EthernetTypes.EmulationType getType() {
         return this.type;
      }

      public void setType(EthernetTypes.EmulationType type) {
         this.type = type;
      }

      public Boolean getUptCompatibilityEnabled() {
         return this.uptCompatibilityEnabled;
      }

      public void setUptCompatibilityEnabled(Boolean uptCompatibilityEnabled) {
         this.uptCompatibilityEnabled = uptCompatibilityEnabled;
      }

      public EthernetTypes.MacAddressType getMacType() {
         return this.macType;
      }

      public void setMacType(EthernetTypes.MacAddressType macType) {
         this.macType = macType;
      }

      public String getMacAddress() {
         return this.macAddress;
      }

      public void setMacAddress(String macAddress) {
         this.macAddress = macAddress;
      }

      public Long getPciSlotNumber() {
         return this.pciSlotNumber;
      }

      public void setPciSlotNumber(Long pciSlotNumber) {
         this.pciSlotNumber = pciSlotNumber;
      }

      public boolean getWakeOnLanEnabled() {
         return this.wakeOnLanEnabled;
      }

      public void setWakeOnLanEnabled(boolean wakeOnLanEnabled) {
         this.wakeOnLanEnabled = wakeOnLanEnabled;
      }

      public EthernetTypes.BackingInfo getBacking() {
         return this.backing;
      }

      public void setBacking(EthernetTypes.BackingInfo backing) {
         this.backing = backing;
      }

      public ConnectionState getState() {
         return this.state;
      }

      public void setState(ConnectionState state) {
         this.state = state;
      }

      public boolean getStartConnected() {
         return this.startConnected;
      }

      public void setStartConnected(boolean startConnected) {
         this.startConnected = startConnected;
      }

      public boolean getAllowGuestControl() {
         return this.allowGuestControl;
      }

      public void setAllowGuestControl(boolean allowGuestControl) {
         this.allowGuestControl = allowGuestControl;
      }

      public StructType _getType() {
         return EthernetDefinitions.info;
      }

      public StructValue _getDataValue() {
         StructValue dataValue = this.__dynamicStructureFields.copy();
         this._updateDataValue(dataValue);
         return dataValue;
      }

      protected void _updateDataValue(StructValue structValue) {
         structValue.setField("label", BindingsUtil.toDataValue(this.label, this._getType().getField("label")));
         structValue.setField("type", BindingsUtil.toDataValue(this.type, this._getType().getField("type")));
         structValue.setField("upt_compatibility_enabled", BindingsUtil.toDataValue(this.uptCompatibilityEnabled, this._getType().getField("upt_compatibility_enabled")));
         structValue.setField("mac_type", BindingsUtil.toDataValue(this.macType, this._getType().getField("mac_type")));
         structValue.setField("mac_address", BindingsUtil.toDataValue(this.macAddress, this._getType().getField("mac_address")));
         structValue.setField("pci_slot_number", BindingsUtil.toDataValue(this.pciSlotNumber, this._getType().getField("pci_slot_number")));
         structValue.setField("wake_on_lan_enabled", BindingsUtil.toDataValue(this.wakeOnLanEnabled, this._getType().getField("wake_on_lan_enabled")));
         structValue.setField("backing", BindingsUtil.toDataValue(this.backing, this._getType().getField("backing")));
         structValue.setField("state", BindingsUtil.toDataValue(this.state, this._getType().getField("state")));
         structValue.setField("start_connected", BindingsUtil.toDataValue(this.startConnected, this._getType().getField("start_connected")));
         structValue.setField("allow_guest_control", BindingsUtil.toDataValue(this.allowGuestControl, this._getType().getField("allow_guest_control")));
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
         return EthernetDefinitions.info;
      }

      public String _getCanonicalName() {
         return this.__dynamicStructureFields.getName();
      }

      public static String _getCanonicalTypeName() {
         return _getClassType().getName();
      }

      public static EthernetTypes.Info _newInstance(StructValue structValue) {
         return new EthernetTypes.Info(structValue);
      }

      private static StructValue createEmptyStructValue() {
         return new StructValue(EthernetDefinitions.info.getName());
      }

      public static final class Builder {
         private String label;
         private EthernetTypes.EmulationType type;
         private Boolean uptCompatibilityEnabled;
         private EthernetTypes.MacAddressType macType;
         private String macAddress;
         private Long pciSlotNumber;
         private boolean wakeOnLanEnabled;
         private EthernetTypes.BackingInfo backing;
         private ConnectionState state;
         private boolean startConnected;
         private boolean allowGuestControl;

         public Builder(String label, EthernetTypes.EmulationType type, EthernetTypes.MacAddressType macType, boolean wakeOnLanEnabled, EthernetTypes.BackingInfo backing, ConnectionState state, boolean startConnected, boolean allowGuestControl) {
            this.label = label;
            this.type = type;
            this.macType = macType;
            this.wakeOnLanEnabled = wakeOnLanEnabled;
            this.backing = backing;
            this.state = state;
            this.startConnected = startConnected;
            this.allowGuestControl = allowGuestControl;
         }

         public EthernetTypes.Info.Builder setUptCompatibilityEnabled(Boolean uptCompatibilityEnabled) {
            this.uptCompatibilityEnabled = uptCompatibilityEnabled;
            return this;
         }

         public EthernetTypes.Info.Builder setMacAddress(String macAddress) {
            this.macAddress = macAddress;
            return this;
         }

         public EthernetTypes.Info.Builder setPciSlotNumber(Long pciSlotNumber) {
            this.pciSlotNumber = pciSlotNumber;
            return this;
         }

         public EthernetTypes.Info build() {
            EthernetTypes.Info result = new EthernetTypes.Info();
            result.setLabel(this.label);
            result.setType(this.type);
            result.setUptCompatibilityEnabled(this.uptCompatibilityEnabled);
            result.setMacType(this.macType);
            result.setMacAddress(this.macAddress);
            result.setPciSlotNumber(this.pciSlotNumber);
            result.setWakeOnLanEnabled(this.wakeOnLanEnabled);
            result.setBacking(this.backing);
            result.setState(this.state);
            result.setStartConnected(this.startConnected);
            result.setAllowGuestControl(this.allowGuestControl);
            return result;
         }
      }
   }

   public static final class BackingSpec implements Serializable, StaticStructure {
      private static final long serialVersionUID = 1L;
      private EthernetTypes.BackingType type;
      private String network;
      private String distributedPort;
      protected final StructValue __dynamicStructureFields;

      public BackingSpec() {
         this(createEmptyStructValue());
      }

      protected BackingSpec(StructValue __dynamicStructureFields) {
         Validate.notNull(__dynamicStructureFields);
         this.__dynamicStructureFields = __dynamicStructureFields;
      }

      public EthernetTypes.BackingType getType() {
         return this.type;
      }

      public void setType(EthernetTypes.BackingType type) {
         this.type = type;
      }

      public String getNetwork() {
         return this.network;
      }

      public void setNetwork(String network) {
         this.network = network;
      }

      public String getDistributedPort() {
         return this.distributedPort;
      }

      public void setDistributedPort(String distributedPort) {
         this.distributedPort = distributedPort;
      }

      public StructType _getType() {
         return EthernetDefinitions.backingSpec;
      }

      public StructValue _getDataValue() {
         StructValue dataValue = this.__dynamicStructureFields.copy();
         this._updateDataValue(dataValue);
         return dataValue;
      }

      protected void _updateDataValue(StructValue structValue) {
         structValue.setField("type", BindingsUtil.toDataValue(this.type, this._getType().getField("type")));
         structValue.setField("network", BindingsUtil.toDataValue(this.network, this._getType().getField("network")));
         structValue.setField("distributed_port", BindingsUtil.toDataValue(this.distributedPort, this._getType().getField("distributed_port")));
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
         return EthernetDefinitions.backingSpec;
      }

      public String _getCanonicalName() {
         return this.__dynamicStructureFields.getName();
      }

      public static String _getCanonicalTypeName() {
         return _getClassType().getName();
      }

      public static EthernetTypes.BackingSpec _newInstance(StructValue structValue) {
         return new EthernetTypes.BackingSpec(structValue);
      }

      private static StructValue createEmptyStructValue() {
         return new StructValue(EthernetDefinitions.backingSpec.getName());
      }

      public static final class Builder {
         private EthernetTypes.BackingType type;
         private String network;
         private String distributedPort;

         public Builder(EthernetTypes.BackingType type) {
            this.type = type;
         }

         public EthernetTypes.BackingSpec.Builder setNetwork(String network) {
            this.network = network;
            return this;
         }

         public EthernetTypes.BackingSpec.Builder setDistributedPort(String distributedPort) {
            this.distributedPort = distributedPort;
            return this;
         }

         public EthernetTypes.BackingSpec build() {
            EthernetTypes.BackingSpec result = new EthernetTypes.BackingSpec();
            result.setType(this.type);
            result.setNetwork(this.network);
            result.setDistributedPort(this.distributedPort);
            return result;
         }
      }
   }

   public static final class BackingInfo implements Serializable, StaticStructure {
      private static final long serialVersionUID = 1L;
      private EthernetTypes.BackingType type;
      private String network;
      private String networkName;
      private String hostDevice;
      private String distributedSwitchUuid;
      private String distributedPort;
      private Long connectionCookie;
      private String opaqueNetworkType;
      private String opaqueNetworkId;
      protected final StructValue __dynamicStructureFields;

      public BackingInfo() {
         this(createEmptyStructValue());
      }

      protected BackingInfo(StructValue __dynamicStructureFields) {
         Validate.notNull(__dynamicStructureFields);
         this.__dynamicStructureFields = __dynamicStructureFields;
      }

      public EthernetTypes.BackingType getType() {
         return this.type;
      }

      public void setType(EthernetTypes.BackingType type) {
         this.type = type;
      }

      public String getNetwork() {
         return this.network;
      }

      public void setNetwork(String network) {
         this.network = network;
      }

      public String getNetworkName() {
         return this.networkName;
      }

      public void setNetworkName(String networkName) {
         this.networkName = networkName;
      }

      public String getHostDevice() {
         return this.hostDevice;
      }

      public void setHostDevice(String hostDevice) {
         this.hostDevice = hostDevice;
      }

      public String getDistributedSwitchUuid() {
         return this.distributedSwitchUuid;
      }

      public void setDistributedSwitchUuid(String distributedSwitchUuid) {
         this.distributedSwitchUuid = distributedSwitchUuid;
      }

      public String getDistributedPort() {
         return this.distributedPort;
      }

      public void setDistributedPort(String distributedPort) {
         this.distributedPort = distributedPort;
      }

      public Long getConnectionCookie() {
         return this.connectionCookie;
      }

      public void setConnectionCookie(Long connectionCookie) {
         this.connectionCookie = connectionCookie;
      }

      public String getOpaqueNetworkType() {
         return this.opaqueNetworkType;
      }

      public void setOpaqueNetworkType(String opaqueNetworkType) {
         this.opaqueNetworkType = opaqueNetworkType;
      }

      public String getOpaqueNetworkId() {
         return this.opaqueNetworkId;
      }

      public void setOpaqueNetworkId(String opaqueNetworkId) {
         this.opaqueNetworkId = opaqueNetworkId;
      }

      public StructType _getType() {
         return EthernetDefinitions.backingInfo;
      }

      public StructValue _getDataValue() {
         StructValue dataValue = this.__dynamicStructureFields.copy();
         this._updateDataValue(dataValue);
         return dataValue;
      }

      protected void _updateDataValue(StructValue structValue) {
         structValue.setField("type", BindingsUtil.toDataValue(this.type, this._getType().getField("type")));
         structValue.setField("network", BindingsUtil.toDataValue(this.network, this._getType().getField("network")));
         structValue.setField("network_name", BindingsUtil.toDataValue(this.networkName, this._getType().getField("network_name")));
         structValue.setField("host_device", BindingsUtil.toDataValue(this.hostDevice, this._getType().getField("host_device")));
         structValue.setField("distributed_switch_uuid", BindingsUtil.toDataValue(this.distributedSwitchUuid, this._getType().getField("distributed_switch_uuid")));
         structValue.setField("distributed_port", BindingsUtil.toDataValue(this.distributedPort, this._getType().getField("distributed_port")));
         structValue.setField("connection_cookie", BindingsUtil.toDataValue(this.connectionCookie, this._getType().getField("connection_cookie")));
         structValue.setField("opaque_network_type", BindingsUtil.toDataValue(this.opaqueNetworkType, this._getType().getField("opaque_network_type")));
         structValue.setField("opaque_network_id", BindingsUtil.toDataValue(this.opaqueNetworkId, this._getType().getField("opaque_network_id")));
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
         return EthernetDefinitions.backingInfo;
      }

      public String _getCanonicalName() {
         return this.__dynamicStructureFields.getName();
      }

      public static String _getCanonicalTypeName() {
         return _getClassType().getName();
      }

      public static EthernetTypes.BackingInfo _newInstance(StructValue structValue) {
         return new EthernetTypes.BackingInfo(structValue);
      }

      private static StructValue createEmptyStructValue() {
         return new StructValue(EthernetDefinitions.backingInfo.getName());
      }

      public static final class Builder {
         private EthernetTypes.BackingType type;
         private String network;
         private String networkName;
         private String hostDevice;
         private String distributedSwitchUuid;
         private String distributedPort;
         private Long connectionCookie;
         private String opaqueNetworkType;
         private String opaqueNetworkId;

         public Builder(EthernetTypes.BackingType type) {
            this.type = type;
         }

         public EthernetTypes.BackingInfo.Builder setNetwork(String network) {
            this.network = network;
            return this;
         }

         public EthernetTypes.BackingInfo.Builder setNetworkName(String networkName) {
            this.networkName = networkName;
            return this;
         }

         public EthernetTypes.BackingInfo.Builder setHostDevice(String hostDevice) {
            this.hostDevice = hostDevice;
            return this;
         }

         public EthernetTypes.BackingInfo.Builder setDistributedSwitchUuid(String distributedSwitchUuid) {
            this.distributedSwitchUuid = distributedSwitchUuid;
            return this;
         }

         public EthernetTypes.BackingInfo.Builder setDistributedPort(String distributedPort) {
            this.distributedPort = distributedPort;
            return this;
         }

         public EthernetTypes.BackingInfo.Builder setConnectionCookie(Long connectionCookie) {
            this.connectionCookie = connectionCookie;
            return this;
         }

         public EthernetTypes.BackingInfo.Builder setOpaqueNetworkType(String opaqueNetworkType) {
            this.opaqueNetworkType = opaqueNetworkType;
            return this;
         }

         public EthernetTypes.BackingInfo.Builder setOpaqueNetworkId(String opaqueNetworkId) {
            this.opaqueNetworkId = opaqueNetworkId;
            return this;
         }

         public EthernetTypes.BackingInfo build() {
            EthernetTypes.BackingInfo result = new EthernetTypes.BackingInfo();
            result.setType(this.type);
            result.setNetwork(this.network);
            result.setNetworkName(this.networkName);
            result.setHostDevice(this.hostDevice);
            result.setDistributedSwitchUuid(this.distributedSwitchUuid);
            result.setDistributedPort(this.distributedPort);
            result.setConnectionCookie(this.connectionCookie);
            result.setOpaqueNetworkType(this.opaqueNetworkType);
            result.setOpaqueNetworkId(this.opaqueNetworkId);
            return result;
         }
      }
   }

   public static final class BackingType extends ApiEnumeration<EthernetTypes.BackingType> {
      public static final EthernetTypes.BackingType STANDARD_PORTGROUP = new EthernetTypes.BackingType("STANDARD_PORTGROUP");
      public static final EthernetTypes.BackingType HOST_DEVICE = new EthernetTypes.BackingType("HOST_DEVICE");
      public static final EthernetTypes.BackingType DISTRIBUTED_PORTGROUP = new EthernetTypes.BackingType("DISTRIBUTED_PORTGROUP");
      public static final EthernetTypes.BackingType OPAQUE_NETWORK = new EthernetTypes.BackingType("OPAQUE_NETWORK");
      private static final long serialVersionUID = 1L;
      private static final EthernetTypes.BackingType[] $VALUES;
      private static final Map<String, EthernetTypes.BackingType> $NAME_TO_VALUE_MAP;

      private BackingType() {
         super(EthernetTypes.BackingType.Values._UNKNOWN.name());
      }

      private BackingType(String name) {
         super(name);
      }

      public static EthernetTypes.BackingType[] values() {
         return (EthernetTypes.BackingType[])$VALUES.clone();
      }

      public static EthernetTypes.BackingType valueOf(String name) {
         if (name == null) {
            throw new NullPointerException();
         } else {
            EthernetTypes.BackingType predefined = (EthernetTypes.BackingType)$NAME_TO_VALUE_MAP.get(name);
            return predefined != null ? predefined : new EthernetTypes.BackingType(name);
         }
      }

      public boolean isUnknown() {
         return this.getEnumValue() == EthernetTypes.BackingType.Values._UNKNOWN;
      }

      public EthernetTypes.BackingType.Values getEnumValue() {
         try {
            return EthernetTypes.BackingType.Values.valueOf(this.name());
         } catch (IllegalArgumentException var2) {
            return EthernetTypes.BackingType.Values._UNKNOWN;
         }
      }

      private Object readResolve() {
         return valueOf(this.name());
      }

      static {
         $VALUES = new EthernetTypes.BackingType[]{STANDARD_PORTGROUP, HOST_DEVICE, DISTRIBUTED_PORTGROUP, OPAQUE_NETWORK};
         $NAME_TO_VALUE_MAP = ApiEnumeration.buildNameMap($VALUES);
      }

      public static enum Values {
         STANDARD_PORTGROUP,
         HOST_DEVICE,
         DISTRIBUTED_PORTGROUP,
         OPAQUE_NETWORK,
         _UNKNOWN;
      }
   }

   public static final class MacAddressType extends ApiEnumeration<EthernetTypes.MacAddressType> {
      public static final EthernetTypes.MacAddressType MANUAL = new EthernetTypes.MacAddressType("MANUAL");
      public static final EthernetTypes.MacAddressType GENERATED = new EthernetTypes.MacAddressType("GENERATED");
      public static final EthernetTypes.MacAddressType ASSIGNED = new EthernetTypes.MacAddressType("ASSIGNED");
      private static final long serialVersionUID = 1L;
      private static final EthernetTypes.MacAddressType[] $VALUES;
      private static final Map<String, EthernetTypes.MacAddressType> $NAME_TO_VALUE_MAP;

      private MacAddressType() {
         super(EthernetTypes.MacAddressType.Values._UNKNOWN.name());
      }

      private MacAddressType(String name) {
         super(name);
      }

      public static EthernetTypes.MacAddressType[] values() {
         return (EthernetTypes.MacAddressType[])$VALUES.clone();
      }

      public static EthernetTypes.MacAddressType valueOf(String name) {
         if (name == null) {
            throw new NullPointerException();
         } else {
            EthernetTypes.MacAddressType predefined = (EthernetTypes.MacAddressType)$NAME_TO_VALUE_MAP.get(name);
            return predefined != null ? predefined : new EthernetTypes.MacAddressType(name);
         }
      }

      public boolean isUnknown() {
         return this.getEnumValue() == EthernetTypes.MacAddressType.Values._UNKNOWN;
      }

      public EthernetTypes.MacAddressType.Values getEnumValue() {
         try {
            return EthernetTypes.MacAddressType.Values.valueOf(this.name());
         } catch (IllegalArgumentException var2) {
            return EthernetTypes.MacAddressType.Values._UNKNOWN;
         }
      }

      private Object readResolve() {
         return valueOf(this.name());
      }

      static {
         $VALUES = new EthernetTypes.MacAddressType[]{MANUAL, GENERATED, ASSIGNED};
         $NAME_TO_VALUE_MAP = ApiEnumeration.buildNameMap($VALUES);
      }

      public static enum Values {
         MANUAL,
         GENERATED,
         ASSIGNED,
         _UNKNOWN;
      }
   }

   public static final class EmulationType extends ApiEnumeration<EthernetTypes.EmulationType> {
      public static final EthernetTypes.EmulationType E1000 = new EthernetTypes.EmulationType("E1000");
      public static final EthernetTypes.EmulationType E1000E = new EthernetTypes.EmulationType("E1000E");
      public static final EthernetTypes.EmulationType PCNET32 = new EthernetTypes.EmulationType("PCNET32");
      public static final EthernetTypes.EmulationType VMXNET = new EthernetTypes.EmulationType("VMXNET");
      public static final EthernetTypes.EmulationType VMXNET2 = new EthernetTypes.EmulationType("VMXNET2");
      public static final EthernetTypes.EmulationType VMXNET3 = new EthernetTypes.EmulationType("VMXNET3");
      private static final long serialVersionUID = 1L;
      private static final EthernetTypes.EmulationType[] $VALUES;
      private static final Map<String, EthernetTypes.EmulationType> $NAME_TO_VALUE_MAP;

      private EmulationType() {
         super(EthernetTypes.EmulationType.Values._UNKNOWN.name());
      }

      private EmulationType(String name) {
         super(name);
      }

      public static EthernetTypes.EmulationType[] values() {
         return (EthernetTypes.EmulationType[])$VALUES.clone();
      }

      public static EthernetTypes.EmulationType valueOf(String name) {
         if (name == null) {
            throw new NullPointerException();
         } else {
            EthernetTypes.EmulationType predefined = (EthernetTypes.EmulationType)$NAME_TO_VALUE_MAP.get(name);
            return predefined != null ? predefined : new EthernetTypes.EmulationType(name);
         }
      }

      public boolean isUnknown() {
         return this.getEnumValue() == EthernetTypes.EmulationType.Values._UNKNOWN;
      }

      public EthernetTypes.EmulationType.Values getEnumValue() {
         try {
            return EthernetTypes.EmulationType.Values.valueOf(this.name());
         } catch (IllegalArgumentException var2) {
            return EthernetTypes.EmulationType.Values._UNKNOWN;
         }
      }

      private Object readResolve() {
         return valueOf(this.name());
      }

      static {
         $VALUES = new EthernetTypes.EmulationType[]{E1000, E1000E, PCNET32, VMXNET, VMXNET2, VMXNET3};
         $NAME_TO_VALUE_MAP = ApiEnumeration.buildNameMap($VALUES);
      }

      public static enum Values {
         E1000,
         E1000E,
         PCNET32,
         VMXNET,
         VMXNET2,
         VMXNET3,
         _UNKNOWN;
      }
   }
}
