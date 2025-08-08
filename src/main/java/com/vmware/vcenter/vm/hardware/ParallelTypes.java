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

public interface ParallelTypes {
   String RESOURCE_TYPE = "com.vmware.vcenter.vm.hardware.ParallelPort";

   public static final class Summary implements Serializable, StaticStructure {
      private static final long serialVersionUID = 1L;
      private String port;
      protected final StructValue __dynamicStructureFields;

      public Summary() {
         this(createEmptyStructValue());
      }

      protected Summary(StructValue __dynamicStructureFields) {
         Validate.notNull(__dynamicStructureFields);
         this.__dynamicStructureFields = __dynamicStructureFields;
      }

      public String getPort() {
         return this.port;
      }

      public void setPort(String port) {
         this.port = port;
      }

      public StructType _getType() {
         return ParallelDefinitions.summary;
      }

      public StructValue _getDataValue() {
         StructValue dataValue = this.__dynamicStructureFields.copy();
         this._updateDataValue(dataValue);
         return dataValue;
      }

      protected void _updateDataValue(StructValue structValue) {
         structValue.setField("port", BindingsUtil.toDataValue(this.port, this._getType().getField("port")));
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
         return ParallelDefinitions.summary;
      }

      public String _getCanonicalName() {
         return this.__dynamicStructureFields.getName();
      }

      public static String _getCanonicalTypeName() {
         return _getClassType().getName();
      }

      public static ParallelTypes.Summary _newInstance(StructValue structValue) {
         return new ParallelTypes.Summary(structValue);
      }

      private static StructValue createEmptyStructValue() {
         return new StructValue(ParallelDefinitions.summary.getName());
      }

      public static final class Builder {
         private String port;

         public Builder(String port) {
            this.port = port;
         }

         public ParallelTypes.Summary build() {
            ParallelTypes.Summary result = new ParallelTypes.Summary();
            result.setPort(this.port);
            return result;
         }
      }
   }

   public static final class UpdateSpec implements Serializable, StaticStructure {
      private static final long serialVersionUID = 1L;
      private ParallelTypes.BackingSpec backing;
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

      public ParallelTypes.BackingSpec getBacking() {
         return this.backing;
      }

      public void setBacking(ParallelTypes.BackingSpec backing) {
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
         return ParallelDefinitions.updateSpec;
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
         return ParallelDefinitions.updateSpec;
      }

      public String _getCanonicalName() {
         return this.__dynamicStructureFields.getName();
      }

      public static String _getCanonicalTypeName() {
         return _getClassType().getName();
      }

      public static ParallelTypes.UpdateSpec _newInstance(StructValue structValue) {
         return new ParallelTypes.UpdateSpec(structValue);
      }

      private static StructValue createEmptyStructValue() {
         return new StructValue(ParallelDefinitions.updateSpec.getName());
      }

      public static final class Builder {
         private ParallelTypes.BackingSpec backing;
         private Boolean startConnected;
         private Boolean allowGuestControl;

         public ParallelTypes.UpdateSpec.Builder setBacking(ParallelTypes.BackingSpec backing) {
            this.backing = backing;
            return this;
         }

         public ParallelTypes.UpdateSpec.Builder setStartConnected(Boolean startConnected) {
            this.startConnected = startConnected;
            return this;
         }

         public ParallelTypes.UpdateSpec.Builder setAllowGuestControl(Boolean allowGuestControl) {
            this.allowGuestControl = allowGuestControl;
            return this;
         }

         public ParallelTypes.UpdateSpec build() {
            ParallelTypes.UpdateSpec result = new ParallelTypes.UpdateSpec();
            result.setBacking(this.backing);
            result.setStartConnected(this.startConnected);
            result.setAllowGuestControl(this.allowGuestControl);
            return result;
         }
      }
   }

   public static final class CreateSpec implements Serializable, StaticStructure {
      private static final long serialVersionUID = 1L;
      private ParallelTypes.BackingSpec backing;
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

      public ParallelTypes.BackingSpec getBacking() {
         return this.backing;
      }

      public void setBacking(ParallelTypes.BackingSpec backing) {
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
         return ParallelDefinitions.createSpec;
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
         return ParallelDefinitions.createSpec;
      }

      public String _getCanonicalName() {
         return this.__dynamicStructureFields.getName();
      }

      public static String _getCanonicalTypeName() {
         return _getClassType().getName();
      }

      public static ParallelTypes.CreateSpec _newInstance(StructValue structValue) {
         return new ParallelTypes.CreateSpec(structValue);
      }

      private static StructValue createEmptyStructValue() {
         return new StructValue(ParallelDefinitions.createSpec.getName());
      }

      public static final class Builder {
         private ParallelTypes.BackingSpec backing;
         private Boolean startConnected;
         private Boolean allowGuestControl;

         public ParallelTypes.CreateSpec.Builder setBacking(ParallelTypes.BackingSpec backing) {
            this.backing = backing;
            return this;
         }

         public ParallelTypes.CreateSpec.Builder setStartConnected(Boolean startConnected) {
            this.startConnected = startConnected;
            return this;
         }

         public ParallelTypes.CreateSpec.Builder setAllowGuestControl(Boolean allowGuestControl) {
            this.allowGuestControl = allowGuestControl;
            return this;
         }

         public ParallelTypes.CreateSpec build() {
            ParallelTypes.CreateSpec result = new ParallelTypes.CreateSpec();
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
      private ParallelTypes.BackingInfo backing;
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

      public ParallelTypes.BackingInfo getBacking() {
         return this.backing;
      }

      public void setBacking(ParallelTypes.BackingInfo backing) {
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
         return ParallelDefinitions.info;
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
         return ParallelDefinitions.info;
      }

      public String _getCanonicalName() {
         return this.__dynamicStructureFields.getName();
      }

      public static String _getCanonicalTypeName() {
         return _getClassType().getName();
      }

      public static ParallelTypes.Info _newInstance(StructValue structValue) {
         return new ParallelTypes.Info(structValue);
      }

      private static StructValue createEmptyStructValue() {
         return new StructValue(ParallelDefinitions.info.getName());
      }

      public static final class Builder {
         private String label;
         private ParallelTypes.BackingInfo backing;
         private ConnectionState state;
         private boolean startConnected;
         private boolean allowGuestControl;

         public Builder(String label, ParallelTypes.BackingInfo backing, ConnectionState state, boolean startConnected, boolean allowGuestControl) {
            this.label = label;
            this.backing = backing;
            this.state = state;
            this.startConnected = startConnected;
            this.allowGuestControl = allowGuestControl;
         }

         public ParallelTypes.Info build() {
            ParallelTypes.Info result = new ParallelTypes.Info();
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
      private ParallelTypes.BackingType type;
      private String file;
      private String hostDevice;
      protected final StructValue __dynamicStructureFields;

      public BackingSpec() {
         this(createEmptyStructValue());
      }

      protected BackingSpec(StructValue __dynamicStructureFields) {
         Validate.notNull(__dynamicStructureFields);
         this.__dynamicStructureFields = __dynamicStructureFields;
      }

      public ParallelTypes.BackingType getType() {
         return this.type;
      }

      public void setType(ParallelTypes.BackingType type) {
         this.type = type;
      }

      public String getFile() {
         return this.file;
      }

      public void setFile(String file) {
         this.file = file;
      }

      public String getHostDevice() {
         return this.hostDevice;
      }

      public void setHostDevice(String hostDevice) {
         this.hostDevice = hostDevice;
      }

      public StructType _getType() {
         return ParallelDefinitions.backingSpec;
      }

      public StructValue _getDataValue() {
         StructValue dataValue = this.__dynamicStructureFields.copy();
         this._updateDataValue(dataValue);
         return dataValue;
      }

      protected void _updateDataValue(StructValue structValue) {
         structValue.setField("type", BindingsUtil.toDataValue(this.type, this._getType().getField("type")));
         structValue.setField("file", BindingsUtil.toDataValue(this.file, this._getType().getField("file")));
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
         return ParallelDefinitions.backingSpec;
      }

      public String _getCanonicalName() {
         return this.__dynamicStructureFields.getName();
      }

      public static String _getCanonicalTypeName() {
         return _getClassType().getName();
      }

      public static ParallelTypes.BackingSpec _newInstance(StructValue structValue) {
         return new ParallelTypes.BackingSpec(structValue);
      }

      private static StructValue createEmptyStructValue() {
         return new StructValue(ParallelDefinitions.backingSpec.getName());
      }

      public static final class Builder {
         private ParallelTypes.BackingType type;
         private String file;
         private String hostDevice;

         public Builder(ParallelTypes.BackingType type) {
            this.type = type;
         }

         public ParallelTypes.BackingSpec.Builder setFile(String file) {
            this.file = file;
            return this;
         }

         public ParallelTypes.BackingSpec.Builder setHostDevice(String hostDevice) {
            this.hostDevice = hostDevice;
            return this;
         }

         public ParallelTypes.BackingSpec build() {
            ParallelTypes.BackingSpec result = new ParallelTypes.BackingSpec();
            result.setType(this.type);
            result.setFile(this.file);
            result.setHostDevice(this.hostDevice);
            return result;
         }
      }
   }

   public static final class BackingInfo implements Serializable, StaticStructure {
      private static final long serialVersionUID = 1L;
      private ParallelTypes.BackingType type;
      private String file;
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

      public ParallelTypes.BackingType getType() {
         return this.type;
      }

      public void setType(ParallelTypes.BackingType type) {
         this.type = type;
      }

      public String getFile() {
         return this.file;
      }

      public void setFile(String file) {
         this.file = file;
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
         return ParallelDefinitions.backingInfo;
      }

      public StructValue _getDataValue() {
         StructValue dataValue = this.__dynamicStructureFields.copy();
         this._updateDataValue(dataValue);
         return dataValue;
      }

      protected void _updateDataValue(StructValue structValue) {
         structValue.setField("type", BindingsUtil.toDataValue(this.type, this._getType().getField("type")));
         structValue.setField("file", BindingsUtil.toDataValue(this.file, this._getType().getField("file")));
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
         return ParallelDefinitions.backingInfo;
      }

      public String _getCanonicalName() {
         return this.__dynamicStructureFields.getName();
      }

      public static String _getCanonicalTypeName() {
         return _getClassType().getName();
      }

      public static ParallelTypes.BackingInfo _newInstance(StructValue structValue) {
         return new ParallelTypes.BackingInfo(structValue);
      }

      private static StructValue createEmptyStructValue() {
         return new StructValue(ParallelDefinitions.backingInfo.getName());
      }

      public static final class Builder {
         private ParallelTypes.BackingType type;
         private String file;
         private String hostDevice;
         private Boolean autoDetect;

         public Builder(ParallelTypes.BackingType type) {
            this.type = type;
         }

         public ParallelTypes.BackingInfo.Builder setFile(String file) {
            this.file = file;
            return this;
         }

         public ParallelTypes.BackingInfo.Builder setHostDevice(String hostDevice) {
            this.hostDevice = hostDevice;
            return this;
         }

         public ParallelTypes.BackingInfo.Builder setAutoDetect(Boolean autoDetect) {
            this.autoDetect = autoDetect;
            return this;
         }

         public ParallelTypes.BackingInfo build() {
            ParallelTypes.BackingInfo result = new ParallelTypes.BackingInfo();
            result.setType(this.type);
            result.setFile(this.file);
            result.setHostDevice(this.hostDevice);
            result.setAutoDetect(this.autoDetect);
            return result;
         }
      }
   }

   public static final class BackingType extends ApiEnumeration<ParallelTypes.BackingType> {
      public static final ParallelTypes.BackingType FILE = new ParallelTypes.BackingType("FILE");
      public static final ParallelTypes.BackingType HOST_DEVICE = new ParallelTypes.BackingType("HOST_DEVICE");
      private static final long serialVersionUID = 1L;
      private static final ParallelTypes.BackingType[] $VALUES;
      private static final Map<String, ParallelTypes.BackingType> $NAME_TO_VALUE_MAP;

      private BackingType() {
         super(ParallelTypes.BackingType.Values._UNKNOWN.name());
      }

      private BackingType(String name) {
         super(name);
      }

      public static ParallelTypes.BackingType[] values() {
         return (ParallelTypes.BackingType[])$VALUES.clone();
      }

      public static ParallelTypes.BackingType valueOf(String name) {
         if (name == null) {
            throw new NullPointerException();
         } else {
            ParallelTypes.BackingType predefined = (ParallelTypes.BackingType)$NAME_TO_VALUE_MAP.get(name);
            return predefined != null ? predefined : new ParallelTypes.BackingType(name);
         }
      }

      public boolean isUnknown() {
         return this.getEnumValue() == ParallelTypes.BackingType.Values._UNKNOWN;
      }

      public ParallelTypes.BackingType.Values getEnumValue() {
         try {
            return ParallelTypes.BackingType.Values.valueOf(this.name());
         } catch (IllegalArgumentException var2) {
            return ParallelTypes.BackingType.Values._UNKNOWN;
         }
      }

      private Object readResolve() {
         return valueOf(this.name());
      }

      static {
         $VALUES = new ParallelTypes.BackingType[]{FILE, HOST_DEVICE};
         $NAME_TO_VALUE_MAP = ApiEnumeration.buildNameMap($VALUES);
      }

      public static enum Values {
         FILE,
         HOST_DEVICE,
         _UNKNOWN;
      }
   }
}
