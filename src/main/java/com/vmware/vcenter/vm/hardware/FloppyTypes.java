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

public interface FloppyTypes {
   String RESOURCE_TYPE = "com.vmware.vcenter.vm.hardware.Floppy";

   public static final class Summary implements Serializable, StaticStructure {
      private static final long serialVersionUID = 1L;
      private String floppy;
      protected final StructValue __dynamicStructureFields;

      public Summary() {
         this(createEmptyStructValue());
      }

      protected Summary(StructValue __dynamicStructureFields) {
         Validate.notNull(__dynamicStructureFields);
         this.__dynamicStructureFields = __dynamicStructureFields;
      }

      public String getFloppy() {
         return this.floppy;
      }

      public void setFloppy(String floppy) {
         this.floppy = floppy;
      }

      public StructType _getType() {
         return FloppyDefinitions.summary;
      }

      public StructValue _getDataValue() {
         StructValue dataValue = this.__dynamicStructureFields.copy();
         this._updateDataValue(dataValue);
         return dataValue;
      }

      protected void _updateDataValue(StructValue structValue) {
         structValue.setField("floppy", BindingsUtil.toDataValue(this.floppy, this._getType().getField("floppy")));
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
         return FloppyDefinitions.summary;
      }

      public String _getCanonicalName() {
         return this.__dynamicStructureFields.getName();
      }

      public static String _getCanonicalTypeName() {
         return _getClassType().getName();
      }

      public static FloppyTypes.Summary _newInstance(StructValue structValue) {
         return new FloppyTypes.Summary(structValue);
      }

      private static StructValue createEmptyStructValue() {
         return new StructValue(FloppyDefinitions.summary.getName());
      }

      public static final class Builder {
         private String floppy;

         public Builder(String floppy) {
            this.floppy = floppy;
         }

         public FloppyTypes.Summary build() {
            FloppyTypes.Summary result = new FloppyTypes.Summary();
            result.setFloppy(this.floppy);
            return result;
         }
      }
   }

   public static final class UpdateSpec implements Serializable, StaticStructure {
      private static final long serialVersionUID = 1L;
      private FloppyTypes.BackingSpec backing;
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

      public FloppyTypes.BackingSpec getBacking() {
         return this.backing;
      }

      public void setBacking(FloppyTypes.BackingSpec backing) {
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
         return FloppyDefinitions.updateSpec;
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
         return FloppyDefinitions.updateSpec;
      }

      public String _getCanonicalName() {
         return this.__dynamicStructureFields.getName();
      }

      public static String _getCanonicalTypeName() {
         return _getClassType().getName();
      }

      public static FloppyTypes.UpdateSpec _newInstance(StructValue structValue) {
         return new FloppyTypes.UpdateSpec(structValue);
      }

      private static StructValue createEmptyStructValue() {
         return new StructValue(FloppyDefinitions.updateSpec.getName());
      }

      public static final class Builder {
         private FloppyTypes.BackingSpec backing;
         private Boolean startConnected;
         private Boolean allowGuestControl;

         public FloppyTypes.UpdateSpec.Builder setBacking(FloppyTypes.BackingSpec backing) {
            this.backing = backing;
            return this;
         }

         public FloppyTypes.UpdateSpec.Builder setStartConnected(Boolean startConnected) {
            this.startConnected = startConnected;
            return this;
         }

         public FloppyTypes.UpdateSpec.Builder setAllowGuestControl(Boolean allowGuestControl) {
            this.allowGuestControl = allowGuestControl;
            return this;
         }

         public FloppyTypes.UpdateSpec build() {
            FloppyTypes.UpdateSpec result = new FloppyTypes.UpdateSpec();
            result.setBacking(this.backing);
            result.setStartConnected(this.startConnected);
            result.setAllowGuestControl(this.allowGuestControl);
            return result;
         }
      }
   }

   public static final class CreateSpec implements Serializable, StaticStructure {
      private static final long serialVersionUID = 1L;
      private FloppyTypes.BackingSpec backing;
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

      public FloppyTypes.BackingSpec getBacking() {
         return this.backing;
      }

      public void setBacking(FloppyTypes.BackingSpec backing) {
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
         return FloppyDefinitions.createSpec;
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
         return FloppyDefinitions.createSpec;
      }

      public String _getCanonicalName() {
         return this.__dynamicStructureFields.getName();
      }

      public static String _getCanonicalTypeName() {
         return _getClassType().getName();
      }

      public static FloppyTypes.CreateSpec _newInstance(StructValue structValue) {
         return new FloppyTypes.CreateSpec(structValue);
      }

      private static StructValue createEmptyStructValue() {
         return new StructValue(FloppyDefinitions.createSpec.getName());
      }

      public static final class Builder {
         private FloppyTypes.BackingSpec backing;
         private Boolean startConnected;
         private Boolean allowGuestControl;

         public FloppyTypes.CreateSpec.Builder setBacking(FloppyTypes.BackingSpec backing) {
            this.backing = backing;
            return this;
         }

         public FloppyTypes.CreateSpec.Builder setStartConnected(Boolean startConnected) {
            this.startConnected = startConnected;
            return this;
         }

         public FloppyTypes.CreateSpec.Builder setAllowGuestControl(Boolean allowGuestControl) {
            this.allowGuestControl = allowGuestControl;
            return this;
         }

         public FloppyTypes.CreateSpec build() {
            FloppyTypes.CreateSpec result = new FloppyTypes.CreateSpec();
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
      private FloppyTypes.BackingInfo backing;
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

      public FloppyTypes.BackingInfo getBacking() {
         return this.backing;
      }

      public void setBacking(FloppyTypes.BackingInfo backing) {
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
         return FloppyDefinitions.info;
      }

      public StructValue _getDataValue() {
         StructValue dataValue = this.__dynamicStructureFields.copy();
         this._updateDataValue(dataValue);
         return dataValue;
      }

      protected void _updateDataValue(StructValue structValue) {
         structValue.setField("label", BindingsUtil.toDataValue(this.label, this._getType().getField("label")));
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
         return FloppyDefinitions.info;
      }

      public String _getCanonicalName() {
         return this.__dynamicStructureFields.getName();
      }

      public static String _getCanonicalTypeName() {
         return _getClassType().getName();
      }

      public static FloppyTypes.Info _newInstance(StructValue structValue) {
         return new FloppyTypes.Info(structValue);
      }

      private static StructValue createEmptyStructValue() {
         return new StructValue(FloppyDefinitions.info.getName());
      }

      public static final class Builder {
         private String label;
         private FloppyTypes.BackingInfo backing;
         private ConnectionState state;
         private boolean startConnected;
         private boolean allowGuestControl;

         public Builder(String label, FloppyTypes.BackingInfo backing, ConnectionState state, boolean startConnected, boolean allowGuestControl) {
            this.label = label;
            this.backing = backing;
            this.state = state;
            this.startConnected = startConnected;
            this.allowGuestControl = allowGuestControl;
         }

         public FloppyTypes.Info build() {
            FloppyTypes.Info result = new FloppyTypes.Info();
            result.setLabel(this.label);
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
      private FloppyTypes.BackingType type;
      private String imageFile;
      private String hostDevice;
      protected final StructValue __dynamicStructureFields;

      public BackingSpec() {
         this(createEmptyStructValue());
      }

      protected BackingSpec(StructValue __dynamicStructureFields) {
         Validate.notNull(__dynamicStructureFields);
         this.__dynamicStructureFields = __dynamicStructureFields;
      }

      public FloppyTypes.BackingType getType() {
         return this.type;
      }

      public void setType(FloppyTypes.BackingType type) {
         this.type = type;
      }

      public String getImageFile() {
         return this.imageFile;
      }

      public void setImageFile(String imageFile) {
         this.imageFile = imageFile;
      }

      public String getHostDevice() {
         return this.hostDevice;
      }

      public void setHostDevice(String hostDevice) {
         this.hostDevice = hostDevice;
      }

      public StructType _getType() {
         return FloppyDefinitions.backingSpec;
      }

      public StructValue _getDataValue() {
         StructValue dataValue = this.__dynamicStructureFields.copy();
         this._updateDataValue(dataValue);
         return dataValue;
      }

      protected void _updateDataValue(StructValue structValue) {
         structValue.setField("type", BindingsUtil.toDataValue(this.type, this._getType().getField("type")));
         structValue.setField("image_file", BindingsUtil.toDataValue(this.imageFile, this._getType().getField("image_file")));
         structValue.setField("host_device", BindingsUtil.toDataValue(this.hostDevice, this._getType().getField("host_device")));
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
         return FloppyDefinitions.backingSpec;
      }

      public String _getCanonicalName() {
         return this.__dynamicStructureFields.getName();
      }

      public static String _getCanonicalTypeName() {
         return _getClassType().getName();
      }

      public static FloppyTypes.BackingSpec _newInstance(StructValue structValue) {
         return new FloppyTypes.BackingSpec(structValue);
      }

      private static StructValue createEmptyStructValue() {
         return new StructValue(FloppyDefinitions.backingSpec.getName());
      }

      public static final class Builder {
         private FloppyTypes.BackingType type;
         private String imageFile;
         private String hostDevice;

         public Builder(FloppyTypes.BackingType type) {
            this.type = type;
         }

         public FloppyTypes.BackingSpec.Builder setImageFile(String imageFile) {
            this.imageFile = imageFile;
            return this;
         }

         public FloppyTypes.BackingSpec.Builder setHostDevice(String hostDevice) {
            this.hostDevice = hostDevice;
            return this;
         }

         public FloppyTypes.BackingSpec build() {
            FloppyTypes.BackingSpec result = new FloppyTypes.BackingSpec();
            result.setType(this.type);
            result.setImageFile(this.imageFile);
            result.setHostDevice(this.hostDevice);
            return result;
         }
      }
   }

   public static final class BackingInfo implements Serializable, StaticStructure {
      private static final long serialVersionUID = 1L;
      private FloppyTypes.BackingType type;
      private String imageFile;
      private String hostDevice;
      private Boolean autoDetect;
      protected final StructValue __dynamicStructureFields;

      public BackingInfo() {
         this(createEmptyStructValue());
      }

      protected BackingInfo(StructValue __dynamicStructureFields) {
         Validate.notNull(__dynamicStructureFields);
         this.__dynamicStructureFields = __dynamicStructureFields;
      }

      public FloppyTypes.BackingType getType() {
         return this.type;
      }

      public void setType(FloppyTypes.BackingType type) {
         this.type = type;
      }

      public String getImageFile() {
         return this.imageFile;
      }

      public void setImageFile(String imageFile) {
         this.imageFile = imageFile;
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

      public StructType _getType() {
         return FloppyDefinitions.backingInfo;
      }

      public StructValue _getDataValue() {
         StructValue dataValue = this.__dynamicStructureFields.copy();
         this._updateDataValue(dataValue);
         return dataValue;
      }

      protected void _updateDataValue(StructValue structValue) {
         structValue.setField("type", BindingsUtil.toDataValue(this.type, this._getType().getField("type")));
         structValue.setField("image_file", BindingsUtil.toDataValue(this.imageFile, this._getType().getField("image_file")));
         structValue.setField("host_device", BindingsUtil.toDataValue(this.hostDevice, this._getType().getField("host_device")));
         structValue.setField("auto_detect", BindingsUtil.toDataValue(this.autoDetect, this._getType().getField("auto_detect")));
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
         return FloppyDefinitions.backingInfo;
      }

      public String _getCanonicalName() {
         return this.__dynamicStructureFields.getName();
      }

      public static String _getCanonicalTypeName() {
         return _getClassType().getName();
      }

      public static FloppyTypes.BackingInfo _newInstance(StructValue structValue) {
         return new FloppyTypes.BackingInfo(structValue);
      }

      private static StructValue createEmptyStructValue() {
         return new StructValue(FloppyDefinitions.backingInfo.getName());
      }

      public static final class Builder {
         private FloppyTypes.BackingType type;
         private String imageFile;
         private String hostDevice;
         private Boolean autoDetect;

         public Builder(FloppyTypes.BackingType type) {
            this.type = type;
         }

         public FloppyTypes.BackingInfo.Builder setImageFile(String imageFile) {
            this.imageFile = imageFile;
            return this;
         }

         public FloppyTypes.BackingInfo.Builder setHostDevice(String hostDevice) {
            this.hostDevice = hostDevice;
            return this;
         }

         public FloppyTypes.BackingInfo.Builder setAutoDetect(Boolean autoDetect) {
            this.autoDetect = autoDetect;
            return this;
         }

         public FloppyTypes.BackingInfo build() {
            FloppyTypes.BackingInfo result = new FloppyTypes.BackingInfo();
            result.setType(this.type);
            result.setImageFile(this.imageFile);
            result.setHostDevice(this.hostDevice);
            result.setAutoDetect(this.autoDetect);
            return result;
         }
      }
   }

   public static final class BackingType extends ApiEnumeration<FloppyTypes.BackingType> {
      public static final FloppyTypes.BackingType IMAGE_FILE = new FloppyTypes.BackingType("IMAGE_FILE");
      public static final FloppyTypes.BackingType HOST_DEVICE = new FloppyTypes.BackingType("HOST_DEVICE");
      public static final FloppyTypes.BackingType CLIENT_DEVICE = new FloppyTypes.BackingType("CLIENT_DEVICE");
      private static final long serialVersionUID = 1L;
      private static final FloppyTypes.BackingType[] $VALUES;
      private static final Map<String, FloppyTypes.BackingType> $NAME_TO_VALUE_MAP;

      private BackingType() {
         super(FloppyTypes.BackingType.Values._UNKNOWN.name());
      }

      private BackingType(String name) {
         super(name);
      }

      public static FloppyTypes.BackingType[] values() {
         return (FloppyTypes.BackingType[])$VALUES.clone();
      }

      public static FloppyTypes.BackingType valueOf(String name) {
         if (name == null) {
            throw new NullPointerException();
         } else {
            FloppyTypes.BackingType predefined = (FloppyTypes.BackingType)$NAME_TO_VALUE_MAP.get(name);
            return predefined != null ? predefined : new FloppyTypes.BackingType(name);
         }
      }

      public boolean isUnknown() {
         return this.getEnumValue() == FloppyTypes.BackingType.Values._UNKNOWN;
      }

      public FloppyTypes.BackingType.Values getEnumValue() {
         try {
            return FloppyTypes.BackingType.Values.valueOf(this.name());
         } catch (IllegalArgumentException var2) {
            return FloppyTypes.BackingType.Values._UNKNOWN;
         }
      }

      private Object readResolve() {
         return valueOf(this.name());
      }

      static {
         $VALUES = new FloppyTypes.BackingType[]{IMAGE_FILE, HOST_DEVICE, CLIENT_DEVICE};
         $NAME_TO_VALUE_MAP = ApiEnumeration.buildNameMap($VALUES);
      }

      public static enum Values {
         IMAGE_FILE,
         HOST_DEVICE,
         CLIENT_DEVICE,
         _UNKNOWN;
      }
   }
}
