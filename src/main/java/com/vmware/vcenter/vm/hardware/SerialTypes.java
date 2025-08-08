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
import java.net.URI;
import java.util.Map;
import java.util.Set;
import org.apache.commons.lang.Validate;

public interface SerialTypes {
   String RESOURCE_TYPE = "com.vmware.vcenter.vm.hardware.SerialPort";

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
         return SerialDefinitions.summary;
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
         return SerialDefinitions.summary;
      }

      public String _getCanonicalName() {
         return this.__dynamicStructureFields.getName();
      }

      public static String _getCanonicalTypeName() {
         return _getClassType().getName();
      }

      public static SerialTypes.Summary _newInstance(StructValue structValue) {
         return new SerialTypes.Summary(structValue);
      }

      private static StructValue createEmptyStructValue() {
         return new StructValue(SerialDefinitions.summary.getName());
      }

      public static final class Builder {
         private String port;

         public Builder(String port) {
            this.port = port;
         }

         public SerialTypes.Summary build() {
            SerialTypes.Summary result = new SerialTypes.Summary();
            result.setPort(this.port);
            return result;
         }
      }
   }

   public static final class UpdateSpec implements Serializable, StaticStructure {
      private static final long serialVersionUID = 1L;
      private Boolean yieldOnPoll;
      private SerialTypes.BackingSpec backing;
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

      public Boolean getYieldOnPoll() {
         return this.yieldOnPoll;
      }

      public void setYieldOnPoll(Boolean yieldOnPoll) {
         this.yieldOnPoll = yieldOnPoll;
      }

      public SerialTypes.BackingSpec getBacking() {
         return this.backing;
      }

      public void setBacking(SerialTypes.BackingSpec backing) {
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
         return SerialDefinitions.updateSpec;
      }

      public StructValue _getDataValue() {
         StructValue dataValue = this.__dynamicStructureFields.copy();
         this._updateDataValue(dataValue);
         return dataValue;
      }

      protected void _updateDataValue(StructValue structValue) {
         structValue.setField("yield_on_poll", BindingsUtil.toDataValue(this.yieldOnPoll, this._getType().getField("yield_on_poll")));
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
         return SerialDefinitions.updateSpec;
      }

      public String _getCanonicalName() {
         return this.__dynamicStructureFields.getName();
      }

      public static String _getCanonicalTypeName() {
         return _getClassType().getName();
      }

      public static SerialTypes.UpdateSpec _newInstance(StructValue structValue) {
         return new SerialTypes.UpdateSpec(structValue);
      }

      private static StructValue createEmptyStructValue() {
         return new StructValue(SerialDefinitions.updateSpec.getName());
      }

      public static final class Builder {
         private Boolean yieldOnPoll;
         private SerialTypes.BackingSpec backing;
         private Boolean startConnected;
         private Boolean allowGuestControl;

         public SerialTypes.UpdateSpec.Builder setYieldOnPoll(Boolean yieldOnPoll) {
            this.yieldOnPoll = yieldOnPoll;
            return this;
         }

         public SerialTypes.UpdateSpec.Builder setBacking(SerialTypes.BackingSpec backing) {
            this.backing = backing;
            return this;
         }

         public SerialTypes.UpdateSpec.Builder setStartConnected(Boolean startConnected) {
            this.startConnected = startConnected;
            return this;
         }

         public SerialTypes.UpdateSpec.Builder setAllowGuestControl(Boolean allowGuestControl) {
            this.allowGuestControl = allowGuestControl;
            return this;
         }

         public SerialTypes.UpdateSpec build() {
            SerialTypes.UpdateSpec result = new SerialTypes.UpdateSpec();
            result.setYieldOnPoll(this.yieldOnPoll);
            result.setBacking(this.backing);
            result.setStartConnected(this.startConnected);
            result.setAllowGuestControl(this.allowGuestControl);
            return result;
         }
      }
   }

   public static final class CreateSpec implements Serializable, StaticStructure {
      private static final long serialVersionUID = 1L;
      private Boolean yieldOnPoll;
      private SerialTypes.BackingSpec backing;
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

      public Boolean getYieldOnPoll() {
         return this.yieldOnPoll;
      }

      public void setYieldOnPoll(Boolean yieldOnPoll) {
         this.yieldOnPoll = yieldOnPoll;
      }

      public SerialTypes.BackingSpec getBacking() {
         return this.backing;
      }

      public void setBacking(SerialTypes.BackingSpec backing) {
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
         return SerialDefinitions.createSpec;
      }

      public StructValue _getDataValue() {
         StructValue dataValue = this.__dynamicStructureFields.copy();
         this._updateDataValue(dataValue);
         return dataValue;
      }

      protected void _updateDataValue(StructValue structValue) {
         structValue.setField("yield_on_poll", BindingsUtil.toDataValue(this.yieldOnPoll, this._getType().getField("yield_on_poll")));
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
         return SerialDefinitions.createSpec;
      }

      public String _getCanonicalName() {
         return this.__dynamicStructureFields.getName();
      }

      public static String _getCanonicalTypeName() {
         return _getClassType().getName();
      }

      public static SerialTypes.CreateSpec _newInstance(StructValue structValue) {
         return new SerialTypes.CreateSpec(structValue);
      }

      private static StructValue createEmptyStructValue() {
         return new StructValue(SerialDefinitions.createSpec.getName());
      }

      public static final class Builder {
         private Boolean yieldOnPoll;
         private SerialTypes.BackingSpec backing;
         private Boolean startConnected;
         private Boolean allowGuestControl;

         public SerialTypes.CreateSpec.Builder setYieldOnPoll(Boolean yieldOnPoll) {
            this.yieldOnPoll = yieldOnPoll;
            return this;
         }

         public SerialTypes.CreateSpec.Builder setBacking(SerialTypes.BackingSpec backing) {
            this.backing = backing;
            return this;
         }

         public SerialTypes.CreateSpec.Builder setStartConnected(Boolean startConnected) {
            this.startConnected = startConnected;
            return this;
         }

         public SerialTypes.CreateSpec.Builder setAllowGuestControl(Boolean allowGuestControl) {
            this.allowGuestControl = allowGuestControl;
            return this;
         }

         public SerialTypes.CreateSpec build() {
            SerialTypes.CreateSpec result = new SerialTypes.CreateSpec();
            result.setYieldOnPoll(this.yieldOnPoll);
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
      private boolean yieldOnPoll;
      private SerialTypes.BackingInfo backing;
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

      public boolean getYieldOnPoll() {
         return this.yieldOnPoll;
      }

      public void setYieldOnPoll(boolean yieldOnPoll) {
         this.yieldOnPoll = yieldOnPoll;
      }

      public SerialTypes.BackingInfo getBacking() {
         return this.backing;
      }

      public void setBacking(SerialTypes.BackingInfo backing) {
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
         return SerialDefinitions.info;
      }

      public StructValue _getDataValue() {
         StructValue dataValue = this.__dynamicStructureFields.copy();
         this._updateDataValue(dataValue);
         return dataValue;
      }

      protected void _updateDataValue(StructValue structValue) {
         structValue.setField("label", BindingsUtil.toDataValue(this.label, this._getType().getField("label")));
         structValue.setField("yield_on_poll", BindingsUtil.toDataValue(this.yieldOnPoll, this._getType().getField("yield_on_poll")));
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
         return SerialDefinitions.info;
      }

      public String _getCanonicalName() {
         return this.__dynamicStructureFields.getName();
      }

      public static String _getCanonicalTypeName() {
         return _getClassType().getName();
      }

      public static SerialTypes.Info _newInstance(StructValue structValue) {
         return new SerialTypes.Info(structValue);
      }

      private static StructValue createEmptyStructValue() {
         return new StructValue(SerialDefinitions.info.getName());
      }

      public static final class Builder {
         private String label;
         private boolean yieldOnPoll;
         private SerialTypes.BackingInfo backing;
         private ConnectionState state;
         private boolean startConnected;
         private boolean allowGuestControl;

         public Builder(String label, boolean yieldOnPoll, SerialTypes.BackingInfo backing, ConnectionState state, boolean startConnected, boolean allowGuestControl) {
            this.label = label;
            this.yieldOnPoll = yieldOnPoll;
            this.backing = backing;
            this.state = state;
            this.startConnected = startConnected;
            this.allowGuestControl = allowGuestControl;
         }

         public SerialTypes.Info build() {
            SerialTypes.Info result = new SerialTypes.Info();
            result.setLabel(this.label);
            result.setYieldOnPoll(this.yieldOnPoll);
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
      private SerialTypes.BackingType type;
      private String file;
      private String hostDevice;
      private String pipe;
      private Boolean noRxLoss;
      private URI networkLocation;
      private URI proxy;
      protected final StructValue __dynamicStructureFields;

      public BackingSpec() {
         this(createEmptyStructValue());
      }

      protected BackingSpec(StructValue __dynamicStructureFields) {
         Validate.notNull(__dynamicStructureFields);
         this.__dynamicStructureFields = __dynamicStructureFields;
      }

      public SerialTypes.BackingType getType() {
         return this.type;
      }

      public void setType(SerialTypes.BackingType type) {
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

      public String getPipe() {
         return this.pipe;
      }

      public void setPipe(String pipe) {
         this.pipe = pipe;
      }

      public Boolean getNoRxLoss() {
         return this.noRxLoss;
      }

      public void setNoRxLoss(Boolean noRxLoss) {
         this.noRxLoss = noRxLoss;
      }

      public URI getNetworkLocation() {
         return this.networkLocation;
      }

      public void setNetworkLocation(URI networkLocation) {
         this.networkLocation = networkLocation;
      }

      public URI getProxy() {
         return this.proxy;
      }

      public void setProxy(URI proxy) {
         this.proxy = proxy;
      }

      public StructType _getType() {
         return SerialDefinitions.backingSpec;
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
         structValue.setField("pipe", BindingsUtil.toDataValue(this.pipe, this._getType().getField("pipe")));
         structValue.setField("no_rx_loss", BindingsUtil.toDataValue(this.noRxLoss, this._getType().getField("no_rx_loss")));
         structValue.setField("network_location", BindingsUtil.toDataValue(this.networkLocation, this._getType().getField("network_location")));
         structValue.setField("proxy", BindingsUtil.toDataValue(this.proxy, this._getType().getField("proxy")));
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
         return SerialDefinitions.backingSpec;
      }

      public String _getCanonicalName() {
         return this.__dynamicStructureFields.getName();
      }

      public static String _getCanonicalTypeName() {
         return _getClassType().getName();
      }

      public static SerialTypes.BackingSpec _newInstance(StructValue structValue) {
         return new SerialTypes.BackingSpec(structValue);
      }

      private static StructValue createEmptyStructValue() {
         return new StructValue(SerialDefinitions.backingSpec.getName());
      }

      public static final class Builder {
         private SerialTypes.BackingType type;
         private String file;
         private String hostDevice;
         private String pipe;
         private Boolean noRxLoss;
         private URI networkLocation;
         private URI proxy;

         public Builder(SerialTypes.BackingType type) {
            this.type = type;
         }

         public SerialTypes.BackingSpec.Builder setFile(String file) {
            this.file = file;
            return this;
         }

         public SerialTypes.BackingSpec.Builder setHostDevice(String hostDevice) {
            this.hostDevice = hostDevice;
            return this;
         }

         public SerialTypes.BackingSpec.Builder setPipe(String pipe) {
            this.pipe = pipe;
            return this;
         }

         public SerialTypes.BackingSpec.Builder setNoRxLoss(Boolean noRxLoss) {
            this.noRxLoss = noRxLoss;
            return this;
         }

         public SerialTypes.BackingSpec.Builder setNetworkLocation(URI networkLocation) {
            this.networkLocation = networkLocation;
            return this;
         }

         public SerialTypes.BackingSpec.Builder setProxy(URI proxy) {
            this.proxy = proxy;
            return this;
         }

         public SerialTypes.BackingSpec build() {
            SerialTypes.BackingSpec result = new SerialTypes.BackingSpec();
            result.setType(this.type);
            result.setFile(this.file);
            result.setHostDevice(this.hostDevice);
            result.setPipe(this.pipe);
            result.setNoRxLoss(this.noRxLoss);
            result.setNetworkLocation(this.networkLocation);
            result.setProxy(this.proxy);
            return result;
         }
      }
   }

   public static final class BackingInfo implements Serializable, StaticStructure {
      private static final long serialVersionUID = 1L;
      private SerialTypes.BackingType type;
      private String file;
      private String hostDevice;
      private Boolean autoDetect;
      private String pipe;
      private Boolean noRxLoss;
      private URI networkLocation;
      private URI proxy;
      protected final StructValue __dynamicStructureFields;

      public BackingInfo() {
         this(createEmptyStructValue());
      }

      protected BackingInfo(StructValue __dynamicStructureFields) {
         Validate.notNull(__dynamicStructureFields);
         this.__dynamicStructureFields = __dynamicStructureFields;
      }

      public SerialTypes.BackingType getType() {
         return this.type;
      }

      public void setType(SerialTypes.BackingType type) {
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

      public String getPipe() {
         return this.pipe;
      }

      public void setPipe(String pipe) {
         this.pipe = pipe;
      }

      public Boolean getNoRxLoss() {
         return this.noRxLoss;
      }

      public void setNoRxLoss(Boolean noRxLoss) {
         this.noRxLoss = noRxLoss;
      }

      public URI getNetworkLocation() {
         return this.networkLocation;
      }

      public void setNetworkLocation(URI networkLocation) {
         this.networkLocation = networkLocation;
      }

      public URI getProxy() {
         return this.proxy;
      }

      public void setProxy(URI proxy) {
         this.proxy = proxy;
      }

      public StructType _getType() {
         return SerialDefinitions.backingInfo;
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
         structValue.setField("pipe", BindingsUtil.toDataValue(this.pipe, this._getType().getField("pipe")));
         structValue.setField("no_rx_loss", BindingsUtil.toDataValue(this.noRxLoss, this._getType().getField("no_rx_loss")));
         structValue.setField("network_location", BindingsUtil.toDataValue(this.networkLocation, this._getType().getField("network_location")));
         structValue.setField("proxy", BindingsUtil.toDataValue(this.proxy, this._getType().getField("proxy")));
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
         return SerialDefinitions.backingInfo;
      }

      public String _getCanonicalName() {
         return this.__dynamicStructureFields.getName();
      }

      public static String _getCanonicalTypeName() {
         return _getClassType().getName();
      }

      public static SerialTypes.BackingInfo _newInstance(StructValue structValue) {
         return new SerialTypes.BackingInfo(structValue);
      }

      private static StructValue createEmptyStructValue() {
         return new StructValue(SerialDefinitions.backingInfo.getName());
      }

      public static final class Builder {
         private SerialTypes.BackingType type;
         private String file;
         private String hostDevice;
         private Boolean autoDetect;
         private String pipe;
         private Boolean noRxLoss;
         private URI networkLocation;
         private URI proxy;

         public Builder(SerialTypes.BackingType type) {
            this.type = type;
         }

         public SerialTypes.BackingInfo.Builder setFile(String file) {
            this.file = file;
            return this;
         }

         public SerialTypes.BackingInfo.Builder setHostDevice(String hostDevice) {
            this.hostDevice = hostDevice;
            return this;
         }

         public SerialTypes.BackingInfo.Builder setAutoDetect(Boolean autoDetect) {
            this.autoDetect = autoDetect;
            return this;
         }

         public SerialTypes.BackingInfo.Builder setPipe(String pipe) {
            this.pipe = pipe;
            return this;
         }

         public SerialTypes.BackingInfo.Builder setNoRxLoss(Boolean noRxLoss) {
            this.noRxLoss = noRxLoss;
            return this;
         }

         public SerialTypes.BackingInfo.Builder setNetworkLocation(URI networkLocation) {
            this.networkLocation = networkLocation;
            return this;
         }

         public SerialTypes.BackingInfo.Builder setProxy(URI proxy) {
            this.proxy = proxy;
            return this;
         }

         public SerialTypes.BackingInfo build() {
            SerialTypes.BackingInfo result = new SerialTypes.BackingInfo();
            result.setType(this.type);
            result.setFile(this.file);
            result.setHostDevice(this.hostDevice);
            result.setAutoDetect(this.autoDetect);
            result.setPipe(this.pipe);
            result.setNoRxLoss(this.noRxLoss);
            result.setNetworkLocation(this.networkLocation);
            result.setProxy(this.proxy);
            return result;
         }
      }
   }

   public static final class BackingType extends ApiEnumeration<SerialTypes.BackingType> {
      public static final SerialTypes.BackingType FILE = new SerialTypes.BackingType("FILE");
      public static final SerialTypes.BackingType HOST_DEVICE = new SerialTypes.BackingType("HOST_DEVICE");
      public static final SerialTypes.BackingType PIPE_SERVER = new SerialTypes.BackingType("PIPE_SERVER");
      public static final SerialTypes.BackingType PIPE_CLIENT = new SerialTypes.BackingType("PIPE_CLIENT");
      public static final SerialTypes.BackingType NETWORK_SERVER = new SerialTypes.BackingType("NETWORK_SERVER");
      public static final SerialTypes.BackingType NETWORK_CLIENT = new SerialTypes.BackingType("NETWORK_CLIENT");
      private static final long serialVersionUID = 1L;
      private static final SerialTypes.BackingType[] $VALUES;
      private static final Map<String, SerialTypes.BackingType> $NAME_TO_VALUE_MAP;

      private BackingType() {
         super(SerialTypes.BackingType.Values._UNKNOWN.name());
      }

      private BackingType(String name) {
         super(name);
      }

      public static SerialTypes.BackingType[] values() {
         return (SerialTypes.BackingType[])$VALUES.clone();
      }

      public static SerialTypes.BackingType valueOf(String name) {
         if (name == null) {
            throw new NullPointerException();
         } else {
            SerialTypes.BackingType predefined = (SerialTypes.BackingType)$NAME_TO_VALUE_MAP.get(name);
            return predefined != null ? predefined : new SerialTypes.BackingType(name);
         }
      }

      public boolean isUnknown() {
         return this.getEnumValue() == SerialTypes.BackingType.Values._UNKNOWN;
      }

      public SerialTypes.BackingType.Values getEnumValue() {
         try {
            return SerialTypes.BackingType.Values.valueOf(this.name());
         } catch (IllegalArgumentException var2) {
            return SerialTypes.BackingType.Values._UNKNOWN;
         }
      }

      private Object readResolve() {
         return valueOf(this.name());
      }

      static {
         $VALUES = new SerialTypes.BackingType[]{FILE, HOST_DEVICE, PIPE_SERVER, PIPE_CLIENT, NETWORK_SERVER, NETWORK_CLIENT};
         $NAME_TO_VALUE_MAP = ApiEnumeration.buildNameMap($VALUES);
      }

      public static enum Values {
         FILE,
         HOST_DEVICE,
         PIPE_SERVER,
         PIPE_CLIENT,
         NETWORK_SERVER,
         NETWORK_CLIENT,
         _UNKNOWN;
      }
   }
}
