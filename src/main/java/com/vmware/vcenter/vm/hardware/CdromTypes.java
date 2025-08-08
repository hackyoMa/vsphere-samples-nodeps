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

public interface CdromTypes {
   String RESOURCE_TYPE = "com.vmware.vcenter.vm.hardware.Cdrom";

   public static final class Summary implements Serializable, StaticStructure {
      private static final long serialVersionUID = 1L;
      private String cdrom;
      protected final StructValue __dynamicStructureFields;

      public Summary() {
         this(createEmptyStructValue());
      }

      protected Summary(StructValue __dynamicStructureFields) {
         Validate.notNull(__dynamicStructureFields);
         this.__dynamicStructureFields = __dynamicStructureFields;
      }

      public String getCdrom() {
         return this.cdrom;
      }

      public void setCdrom(String cdrom) {
         this.cdrom = cdrom;
      }

      public StructType _getType() {
         return CdromDefinitions.summary;
      }

      public StructValue _getDataValue() {
         StructValue dataValue = this.__dynamicStructureFields.copy();
         this._updateDataValue(dataValue);
         return dataValue;
      }

      protected void _updateDataValue(StructValue structValue) {
         structValue.setField("cdrom", BindingsUtil.toDataValue(this.cdrom, this._getType().getField("cdrom")));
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
         return CdromDefinitions.summary;
      }

      public String _getCanonicalName() {
         return this.__dynamicStructureFields.getName();
      }

      public static String _getCanonicalTypeName() {
         return _getClassType().getName();
      }

      public static CdromTypes.Summary _newInstance(StructValue structValue) {
         return new CdromTypes.Summary(structValue);
      }

      private static StructValue createEmptyStructValue() {
         return new StructValue(CdromDefinitions.summary.getName());
      }

      public static final class Builder {
         private String cdrom;

         public Builder(String cdrom) {
            this.cdrom = cdrom;
         }

         public CdromTypes.Summary build() {
            CdromTypes.Summary result = new CdromTypes.Summary();
            result.setCdrom(this.cdrom);
            return result;
         }
      }
   }

   public static final class UpdateSpec implements Serializable, StaticStructure {
      private static final long serialVersionUID = 1L;
      private CdromTypes.BackingSpec backing;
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

      public CdromTypes.BackingSpec getBacking() {
         return this.backing;
      }

      public void setBacking(CdromTypes.BackingSpec backing) {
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
         return CdromDefinitions.updateSpec;
      }

      public StructValue _getDataValue() {
         StructValue dataValue = this.__dynamicStructureFields.copy();
         this._updateDataValue(dataValue);
         return dataValue;
      }

      protected void _updateDataValue(StructValue structValue) {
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
         return CdromDefinitions.updateSpec;
      }

      public String _getCanonicalName() {
         return this.__dynamicStructureFields.getName();
      }

      public static String _getCanonicalTypeName() {
         return _getClassType().getName();
      }

      public static CdromTypes.UpdateSpec _newInstance(StructValue structValue) {
         return new CdromTypes.UpdateSpec(structValue);
      }

      private static StructValue createEmptyStructValue() {
         return new StructValue(CdromDefinitions.updateSpec.getName());
      }

      public static final class Builder {
         private CdromTypes.BackingSpec backing;
         private Boolean startConnected;
         private Boolean allowGuestControl;

         public CdromTypes.UpdateSpec.Builder setBacking(CdromTypes.BackingSpec backing) {
            this.backing = backing;
            return this;
         }

         public CdromTypes.UpdateSpec.Builder setStartConnected(Boolean startConnected) {
            this.startConnected = startConnected;
            return this;
         }

         public CdromTypes.UpdateSpec.Builder setAllowGuestControl(Boolean allowGuestControl) {
            this.allowGuestControl = allowGuestControl;
            return this;
         }

         public CdromTypes.UpdateSpec build() {
            CdromTypes.UpdateSpec result = new CdromTypes.UpdateSpec();
            result.setBacking(this.backing);
            result.setStartConnected(this.startConnected);
            result.setAllowGuestControl(this.allowGuestControl);
            return result;
         }
      }
   }

   public static final class CreateSpec implements Serializable, StaticStructure {
      private static final long serialVersionUID = 1L;
      private CdromTypes.HostBusAdapterType type;
      private IdeAddressSpec ide;
      private SataAddressSpec sata;
      private CdromTypes.BackingSpec backing;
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

      public CdromTypes.HostBusAdapterType getType() {
         return this.type;
      }

      public void setType(CdromTypes.HostBusAdapterType type) {
         this.type = type;
      }

      public IdeAddressSpec getIde() {
         return this.ide;
      }

      public void setIde(IdeAddressSpec ide) {
         this.ide = ide;
      }

      public SataAddressSpec getSata() {
         return this.sata;
      }

      public void setSata(SataAddressSpec sata) {
         this.sata = sata;
      }

      public CdromTypes.BackingSpec getBacking() {
         return this.backing;
      }

      public void setBacking(CdromTypes.BackingSpec backing) {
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
         return CdromDefinitions.createSpec;
      }

      public StructValue _getDataValue() {
         StructValue dataValue = this.__dynamicStructureFields.copy();
         this._updateDataValue(dataValue);
         return dataValue;
      }

      protected void _updateDataValue(StructValue structValue) {
         structValue.setField("type", BindingsUtil.toDataValue(this.type, this._getType().getField("type")));
         structValue.setField("ide", BindingsUtil.toDataValue(this.ide, this._getType().getField("ide")));
         structValue.setField("sata", BindingsUtil.toDataValue(this.sata, this._getType().getField("sata")));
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
         return CdromDefinitions.createSpec;
      }

      public String _getCanonicalName() {
         return this.__dynamicStructureFields.getName();
      }

      public static String _getCanonicalTypeName() {
         return _getClassType().getName();
      }

      public static CdromTypes.CreateSpec _newInstance(StructValue structValue) {
         return new CdromTypes.CreateSpec(structValue);
      }

      private static StructValue createEmptyStructValue() {
         return new StructValue(CdromDefinitions.createSpec.getName());
      }

      public static final class Builder {
         private CdromTypes.HostBusAdapterType type;
         private IdeAddressSpec ide;
         private SataAddressSpec sata;
         private CdromTypes.BackingSpec backing;
         private Boolean startConnected;
         private Boolean allowGuestControl;

         public CdromTypes.CreateSpec.Builder setType(CdromTypes.HostBusAdapterType type) {
            this.type = type;
            return this;
         }

         public CdromTypes.CreateSpec.Builder setIde(IdeAddressSpec ide) {
            this.ide = ide;
            return this;
         }

         public CdromTypes.CreateSpec.Builder setSata(SataAddressSpec sata) {
            this.sata = sata;
            return this;
         }

         public CdromTypes.CreateSpec.Builder setBacking(CdromTypes.BackingSpec backing) {
            this.backing = backing;
            return this;
         }

         public CdromTypes.CreateSpec.Builder setStartConnected(Boolean startConnected) {
            this.startConnected = startConnected;
            return this;
         }

         public CdromTypes.CreateSpec.Builder setAllowGuestControl(Boolean allowGuestControl) {
            this.allowGuestControl = allowGuestControl;
            return this;
         }

         public CdromTypes.CreateSpec build() {
            CdromTypes.CreateSpec result = new CdromTypes.CreateSpec();
            result.setType(this.type);
            result.setIde(this.ide);
            result.setSata(this.sata);
            result.setBacking(this.backing);
            result.setStartConnected(this.startConnected);
            result.setAllowGuestControl(this.allowGuestControl);
            return result;
         }
      }
   }

   public static final class Info implements Serializable, StaticStructure {
      private static final long serialVersionUID = 1L;
      private CdromTypes.HostBusAdapterType type;
      private String label;
      private IdeAddressInfo ide;
      private SataAddressInfo sata;
      private CdromTypes.BackingInfo backing;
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

      public CdromTypes.HostBusAdapterType getType() {
         return this.type;
      }

      public void setType(CdromTypes.HostBusAdapterType type) {
         this.type = type;
      }

      public String getLabel() {
         return this.label;
      }

      public void setLabel(String label) {
         this.label = label;
      }

      public IdeAddressInfo getIde() {
         return this.ide;
      }

      public void setIde(IdeAddressInfo ide) {
         this.ide = ide;
      }

      public SataAddressInfo getSata() {
         return this.sata;
      }

      public void setSata(SataAddressInfo sata) {
         this.sata = sata;
      }

      public CdromTypes.BackingInfo getBacking() {
         return this.backing;
      }

      public void setBacking(CdromTypes.BackingInfo backing) {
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
         return CdromDefinitions.info;
      }

      public StructValue _getDataValue() {
         StructValue dataValue = this.__dynamicStructureFields.copy();
         this._updateDataValue(dataValue);
         return dataValue;
      }

      protected void _updateDataValue(StructValue structValue) {
         structValue.setField("type", BindingsUtil.toDataValue(this.type, this._getType().getField("type")));
         structValue.setField("label", BindingsUtil.toDataValue(this.label, this._getType().getField("label")));
         structValue.setField("ide", BindingsUtil.toDataValue(this.ide, this._getType().getField("ide")));
         structValue.setField("sata", BindingsUtil.toDataValue(this.sata, this._getType().getField("sata")));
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
         return CdromDefinitions.info;
      }

      public String _getCanonicalName() {
         return this.__dynamicStructureFields.getName();
      }

      public static String _getCanonicalTypeName() {
         return _getClassType().getName();
      }

      public static CdromTypes.Info _newInstance(StructValue structValue) {
         return new CdromTypes.Info(structValue);
      }

      private static StructValue createEmptyStructValue() {
         return new StructValue(CdromDefinitions.info.getName());
      }

      public static final class Builder {
         private CdromTypes.HostBusAdapterType type;
         private String label;
         private IdeAddressInfo ide;
         private SataAddressInfo sata;
         private CdromTypes.BackingInfo backing;
         private ConnectionState state;
         private boolean startConnected;
         private boolean allowGuestControl;

         public Builder(CdromTypes.HostBusAdapterType type, String label, CdromTypes.BackingInfo backing, ConnectionState state, boolean startConnected, boolean allowGuestControl) {
            this.type = type;
            this.label = label;
            this.backing = backing;
            this.state = state;
            this.startConnected = startConnected;
            this.allowGuestControl = allowGuestControl;
         }

         public CdromTypes.Info.Builder setIde(IdeAddressInfo ide) {
            this.ide = ide;
            return this;
         }

         public CdromTypes.Info.Builder setSata(SataAddressInfo sata) {
            this.sata = sata;
            return this;
         }

         public CdromTypes.Info build() {
            CdromTypes.Info result = new CdromTypes.Info();
            result.setType(this.type);
            result.setLabel(this.label);
            result.setIde(this.ide);
            result.setSata(this.sata);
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
      private CdromTypes.BackingType type;
      private String isoFile;
      private String hostDevice;
      private CdromTypes.DeviceAccessType deviceAccessType;
      protected final StructValue __dynamicStructureFields;

      public BackingSpec() {
         this(createEmptyStructValue());
      }

      protected BackingSpec(StructValue __dynamicStructureFields) {
         Validate.notNull(__dynamicStructureFields);
         this.__dynamicStructureFields = __dynamicStructureFields;
      }

      public CdromTypes.BackingType getType() {
         return this.type;
      }

      public void setType(CdromTypes.BackingType type) {
         this.type = type;
      }

      public String getIsoFile() {
         return this.isoFile;
      }

      public void setIsoFile(String isoFile) {
         this.isoFile = isoFile;
      }

      public String getHostDevice() {
         return this.hostDevice;
      }

      public void setHostDevice(String hostDevice) {
         this.hostDevice = hostDevice;
      }

      public CdromTypes.DeviceAccessType getDeviceAccessType() {
         return this.deviceAccessType;
      }

      public void setDeviceAccessType(CdromTypes.DeviceAccessType deviceAccessType) {
         this.deviceAccessType = deviceAccessType;
      }

      public StructType _getType() {
         return CdromDefinitions.backingSpec;
      }

      public StructValue _getDataValue() {
         StructValue dataValue = this.__dynamicStructureFields.copy();
         this._updateDataValue(dataValue);
         return dataValue;
      }

      protected void _updateDataValue(StructValue structValue) {
         structValue.setField("type", BindingsUtil.toDataValue(this.type, this._getType().getField("type")));
         structValue.setField("iso_file", BindingsUtil.toDataValue(this.isoFile, this._getType().getField("iso_file")));
         structValue.setField("host_device", BindingsUtil.toDataValue(this.hostDevice, this._getType().getField("host_device")));
         structValue.setField("device_access_type", BindingsUtil.toDataValue(this.deviceAccessType, this._getType().getField("device_access_type")));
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
         return CdromDefinitions.backingSpec;
      }

      public String _getCanonicalName() {
         return this.__dynamicStructureFields.getName();
      }

      public static String _getCanonicalTypeName() {
         return _getClassType().getName();
      }

      public static CdromTypes.BackingSpec _newInstance(StructValue structValue) {
         return new CdromTypes.BackingSpec(structValue);
      }

      private static StructValue createEmptyStructValue() {
         return new StructValue(CdromDefinitions.backingSpec.getName());
      }

      public static final class Builder {
         private CdromTypes.BackingType type;
         private String isoFile;
         private String hostDevice;
         private CdromTypes.DeviceAccessType deviceAccessType;

         public Builder(CdromTypes.BackingType type) {
            this.type = type;
         }

         public CdromTypes.BackingSpec.Builder setIsoFile(String isoFile) {
            this.isoFile = isoFile;
            return this;
         }

         public CdromTypes.BackingSpec.Builder setHostDevice(String hostDevice) {
            this.hostDevice = hostDevice;
            return this;
         }

         public CdromTypes.BackingSpec.Builder setDeviceAccessType(CdromTypes.DeviceAccessType deviceAccessType) {
            this.deviceAccessType = deviceAccessType;
            return this;
         }

         public CdromTypes.BackingSpec build() {
            CdromTypes.BackingSpec result = new CdromTypes.BackingSpec();
            result.setType(this.type);
            result.setIsoFile(this.isoFile);
            result.setHostDevice(this.hostDevice);
            result.setDeviceAccessType(this.deviceAccessType);
            return result;
         }
      }
   }

   public static final class BackingInfo implements Serializable, StaticStructure {
      private static final long serialVersionUID = 1L;
      private CdromTypes.BackingType type;
      private String isoFile;
      private String hostDevice;
      private Boolean autoDetect;
      private CdromTypes.DeviceAccessType deviceAccessType;
      protected final StructValue __dynamicStructureFields;

      public BackingInfo() {
         this(createEmptyStructValue());
      }

      protected BackingInfo(StructValue __dynamicStructureFields) {
         Validate.notNull(__dynamicStructureFields);
         this.__dynamicStructureFields = __dynamicStructureFields;
      }

      public CdromTypes.BackingType getType() {
         return this.type;
      }

      public void setType(CdromTypes.BackingType type) {
         this.type = type;
      }

      public String getIsoFile() {
         return this.isoFile;
      }

      public void setIsoFile(String isoFile) {
         this.isoFile = isoFile;
      }

      public String getHostDevice() {
         return this.hostDevice;
      }

      public void setHostDevice(String hostDevice) {
         this.hostDevice = hostDevice;
      }

      public Boolean getAutoDetect() {
         return this.autoDetect;
      }

      public void setAutoDetect(Boolean autoDetect) {
         this.autoDetect = autoDetect;
      }

      public CdromTypes.DeviceAccessType getDeviceAccessType() {
         return this.deviceAccessType;
      }

      public void setDeviceAccessType(CdromTypes.DeviceAccessType deviceAccessType) {
         this.deviceAccessType = deviceAccessType;
      }

      public StructType _getType() {
         return CdromDefinitions.backingInfo;
      }

      public StructValue _getDataValue() {
         StructValue dataValue = this.__dynamicStructureFields.copy();
         this._updateDataValue(dataValue);
         return dataValue;
      }

      protected void _updateDataValue(StructValue structValue) {
         structValue.setField("type", BindingsUtil.toDataValue(this.type, this._getType().getField("type")));
         structValue.setField("iso_file", BindingsUtil.toDataValue(this.isoFile, this._getType().getField("iso_file")));
         structValue.setField("host_device", BindingsUtil.toDataValue(this.hostDevice, this._getType().getField("host_device")));
         structValue.setField("auto_detect", BindingsUtil.toDataValue(this.autoDetect, this._getType().getField("auto_detect")));
         structValue.setField("device_access_type", BindingsUtil.toDataValue(this.deviceAccessType, this._getType().getField("device_access_type")));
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
         return CdromDefinitions.backingInfo;
      }

      public String _getCanonicalName() {
         return this.__dynamicStructureFields.getName();
      }

      public static String _getCanonicalTypeName() {
         return _getClassType().getName();
      }

      public static CdromTypes.BackingInfo _newInstance(StructValue structValue) {
         return new CdromTypes.BackingInfo(structValue);
      }

      private static StructValue createEmptyStructValue() {
         return new StructValue(CdromDefinitions.backingInfo.getName());
      }

      public static final class Builder {
         private CdromTypes.BackingType type;
         private String isoFile;
         private String hostDevice;
         private Boolean autoDetect;
         private CdromTypes.DeviceAccessType deviceAccessType;

         public Builder(CdromTypes.BackingType type) {
            this.type = type;
         }

         public CdromTypes.BackingInfo.Builder setIsoFile(String isoFile) {
            this.isoFile = isoFile;
            return this;
         }

         public CdromTypes.BackingInfo.Builder setHostDevice(String hostDevice) {
            this.hostDevice = hostDevice;
            return this;
         }

         public CdromTypes.BackingInfo.Builder setAutoDetect(Boolean autoDetect) {
            this.autoDetect = autoDetect;
            return this;
         }

         public CdromTypes.BackingInfo.Builder setDeviceAccessType(CdromTypes.DeviceAccessType deviceAccessType) {
            this.deviceAccessType = deviceAccessType;
            return this;
         }

         public CdromTypes.BackingInfo build() {
            CdromTypes.BackingInfo result = new CdromTypes.BackingInfo();
            result.setType(this.type);
            result.setIsoFile(this.isoFile);
            result.setHostDevice(this.hostDevice);
            result.setAutoDetect(this.autoDetect);
            result.setDeviceAccessType(this.deviceAccessType);
            return result;
         }
      }
   }

   public static final class DeviceAccessType extends ApiEnumeration<CdromTypes.DeviceAccessType> {
      public static final CdromTypes.DeviceAccessType EMULATION = new CdromTypes.DeviceAccessType("EMULATION");
      public static final CdromTypes.DeviceAccessType PASSTHRU = new CdromTypes.DeviceAccessType("PASSTHRU");
      public static final CdromTypes.DeviceAccessType PASSTHRU_EXCLUSIVE = new CdromTypes.DeviceAccessType("PASSTHRU_EXCLUSIVE");
      private static final long serialVersionUID = 1L;
      private static final CdromTypes.DeviceAccessType[] $VALUES;
      private static final Map<String, CdromTypes.DeviceAccessType> $NAME_TO_VALUE_MAP;

      private DeviceAccessType() {
         super(CdromTypes.DeviceAccessType.Values._UNKNOWN.name());
      }

      private DeviceAccessType(String name) {
         super(name);
      }

      public static CdromTypes.DeviceAccessType[] values() {
         return (CdromTypes.DeviceAccessType[])$VALUES.clone();
      }

      public static CdromTypes.DeviceAccessType valueOf(String name) {
         if (name == null) {
            throw new NullPointerException();
         } else {
            CdromTypes.DeviceAccessType predefined = (CdromTypes.DeviceAccessType)$NAME_TO_VALUE_MAP.get(name);
            return predefined != null ? predefined : new CdromTypes.DeviceAccessType(name);
         }
      }

      public boolean isUnknown() {
         return this.getEnumValue() == CdromTypes.DeviceAccessType.Values._UNKNOWN;
      }

      public CdromTypes.DeviceAccessType.Values getEnumValue() {
         try {
            return CdromTypes.DeviceAccessType.Values.valueOf(this.name());
         } catch (IllegalArgumentException var2) {
            return CdromTypes.DeviceAccessType.Values._UNKNOWN;
         }
      }

      private Object readResolve() {
         return valueOf(this.name());
      }

      static {
         $VALUES = new CdromTypes.DeviceAccessType[]{EMULATION, PASSTHRU, PASSTHRU_EXCLUSIVE};
         $NAME_TO_VALUE_MAP = ApiEnumeration.buildNameMap($VALUES);
      }

      public static enum Values {
         EMULATION,
         PASSTHRU,
         PASSTHRU_EXCLUSIVE,
         _UNKNOWN;
      }
   }

   public static final class BackingType extends ApiEnumeration<CdromTypes.BackingType> {
      public static final CdromTypes.BackingType ISO_FILE = new CdromTypes.BackingType("ISO_FILE");
      public static final CdromTypes.BackingType HOST_DEVICE = new CdromTypes.BackingType("HOST_DEVICE");
      public static final CdromTypes.BackingType CLIENT_DEVICE = new CdromTypes.BackingType("CLIENT_DEVICE");
      private static final long serialVersionUID = 1L;
      private static final CdromTypes.BackingType[] $VALUES;
      private static final Map<String, CdromTypes.BackingType> $NAME_TO_VALUE_MAP;

      private BackingType() {
         super(CdromTypes.BackingType.Values._UNKNOWN.name());
      }

      private BackingType(String name) {
         super(name);
      }

      public static CdromTypes.BackingType[] values() {
         return (CdromTypes.BackingType[])$VALUES.clone();
      }

      public static CdromTypes.BackingType valueOf(String name) {
         if (name == null) {
            throw new NullPointerException();
         } else {
            CdromTypes.BackingType predefined = (CdromTypes.BackingType)$NAME_TO_VALUE_MAP.get(name);
            return predefined != null ? predefined : new CdromTypes.BackingType(name);
         }
      }

      public boolean isUnknown() {
         return this.getEnumValue() == CdromTypes.BackingType.Values._UNKNOWN;
      }

      public CdromTypes.BackingType.Values getEnumValue() {
         try {
            return CdromTypes.BackingType.Values.valueOf(this.name());
         } catch (IllegalArgumentException var2) {
            return CdromTypes.BackingType.Values._UNKNOWN;
         }
      }

      private Object readResolve() {
         return valueOf(this.name());
      }

      static {
         $VALUES = new CdromTypes.BackingType[]{ISO_FILE, HOST_DEVICE, CLIENT_DEVICE};
         $NAME_TO_VALUE_MAP = ApiEnumeration.buildNameMap($VALUES);
      }

      public static enum Values {
         ISO_FILE,
         HOST_DEVICE,
         CLIENT_DEVICE,
         _UNKNOWN;
      }
   }

   public static final class HostBusAdapterType extends ApiEnumeration<CdromTypes.HostBusAdapterType> {
      public static final CdromTypes.HostBusAdapterType IDE = new CdromTypes.HostBusAdapterType("IDE");
      public static final CdromTypes.HostBusAdapterType SATA = new CdromTypes.HostBusAdapterType("SATA");
      private static final long serialVersionUID = 1L;
      private static final CdromTypes.HostBusAdapterType[] $VALUES;
      private static final Map<String, CdromTypes.HostBusAdapterType> $NAME_TO_VALUE_MAP;

      private HostBusAdapterType() {
         super(CdromTypes.HostBusAdapterType.Values._UNKNOWN.name());
      }

      private HostBusAdapterType(String name) {
         super(name);
      }

      public static CdromTypes.HostBusAdapterType[] values() {
         return (CdromTypes.HostBusAdapterType[])$VALUES.clone();
      }

      public static CdromTypes.HostBusAdapterType valueOf(String name) {
         if (name == null) {
            throw new NullPointerException();
         } else {
            CdromTypes.HostBusAdapterType predefined = (CdromTypes.HostBusAdapterType)$NAME_TO_VALUE_MAP.get(name);
            return predefined != null ? predefined : new CdromTypes.HostBusAdapterType(name);
         }
      }

      public boolean isUnknown() {
         return this.getEnumValue() == CdromTypes.HostBusAdapterType.Values._UNKNOWN;
      }

      public CdromTypes.HostBusAdapterType.Values getEnumValue() {
         try {
            return CdromTypes.HostBusAdapterType.Values.valueOf(this.name());
         } catch (IllegalArgumentException var2) {
            return CdromTypes.HostBusAdapterType.Values._UNKNOWN;
         }
      }

      private Object readResolve() {
         return valueOf(this.name());
      }

      static {
         $VALUES = new CdromTypes.HostBusAdapterType[]{IDE, SATA};
         $NAME_TO_VALUE_MAP = ApiEnumeration.buildNameMap($VALUES);
      }

      public static enum Values {
         IDE,
         SATA,
         _UNKNOWN;
      }
   }
}
