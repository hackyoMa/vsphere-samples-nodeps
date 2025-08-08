package com.vmware.vcenter.vm.hardware;

import com.vmware.vapi.bindings.StaticStructure;
import com.vmware.vapi.bindings.Structure;
import com.vmware.vapi.bindings.type.StructType;
import com.vmware.vapi.client.exception.BindingsException;
import com.vmware.vapi.data.DataValue;
import com.vmware.vapi.data.StructValue;
import com.vmware.vapi.internal.bindings.BindingsUtil;
import java.io.Serializable;
import java.util.Set;
import org.apache.commons.lang.Validate;

public final class ConnectionInfo implements Serializable, StaticStructure {
   private static final long serialVersionUID = 1L;
   private ConnectionState state;
   private boolean startConnected;
   private boolean allowGuestControl;
   protected final StructValue __dynamicStructureFields;

   public ConnectionInfo() {
      this(createEmptyStructValue());
   }

   protected ConnectionInfo(StructValue __dynamicStructureFields) {
      Validate.notNull(__dynamicStructureFields);
      this.__dynamicStructureFields = __dynamicStructureFields;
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
      return StructDefinitions.connectionInfo;
   }

   public StructValue _getDataValue() {
      StructValue dataValue = this.__dynamicStructureFields.copy();
      this._updateDataValue(dataValue);
      return dataValue;
   }

   protected void _updateDataValue(StructValue structValue) {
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
      return StructDefinitions.connectionInfo;
   }

   public String _getCanonicalName() {
      return this.__dynamicStructureFields.getName();
   }

   public static String _getCanonicalTypeName() {
      return _getClassType().getName();
   }

   public static ConnectionInfo _newInstance(StructValue structValue) {
      return new ConnectionInfo(structValue);
   }

   private static StructValue createEmptyStructValue() {
      return new StructValue(StructDefinitions.connectionInfo.getName());
   }

   public static final class Builder {
      private ConnectionState state;
      private boolean startConnected;
      private boolean allowGuestControl;

      public Builder(ConnectionState state, boolean startConnected, boolean allowGuestControl) {
         this.state = state;
         this.startConnected = startConnected;
         this.allowGuestControl = allowGuestControl;
      }

      public ConnectionInfo build() {
         ConnectionInfo result = new ConnectionInfo();
         result.setState(this.state);
         result.setStartConnected(this.startConnected);
         result.setAllowGuestControl(this.allowGuestControl);
         return result;
      }
   }
}
