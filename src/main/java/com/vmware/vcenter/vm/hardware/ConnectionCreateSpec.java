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

public final class ConnectionCreateSpec implements Serializable, StaticStructure {
   private static final long serialVersionUID = 1L;
   private Boolean startConnected;
   private Boolean allowGuestControl;
   protected final StructValue __dynamicStructureFields;

   public ConnectionCreateSpec() {
      this(createEmptyStructValue());
   }

   protected ConnectionCreateSpec(StructValue __dynamicStructureFields) {
      Validate.notNull(__dynamicStructureFields);
      this.__dynamicStructureFields = __dynamicStructureFields;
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
      return StructDefinitions.connectionCreateSpec;
   }

   public StructValue _getDataValue() {
      StructValue dataValue = this.__dynamicStructureFields.copy();
      this._updateDataValue(dataValue);
      return dataValue;
   }

   protected void _updateDataValue(StructValue structValue) {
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
      return StructDefinitions.connectionCreateSpec;
   }

   public String _getCanonicalName() {
      return this.__dynamicStructureFields.getName();
   }

   public static String _getCanonicalTypeName() {
      return _getClassType().getName();
   }

   public static ConnectionCreateSpec _newInstance(StructValue structValue) {
      return new ConnectionCreateSpec(structValue);
   }

   private static StructValue createEmptyStructValue() {
      return new StructValue(StructDefinitions.connectionCreateSpec.getName());
   }

   public static final class Builder {
      private Boolean startConnected;
      private Boolean allowGuestControl;

      public ConnectionCreateSpec.Builder setStartConnected(Boolean startConnected) {
         this.startConnected = startConnected;
         return this;
      }

      public ConnectionCreateSpec.Builder setAllowGuestControl(Boolean allowGuestControl) {
         this.allowGuestControl = allowGuestControl;
         return this;
      }

      public ConnectionCreateSpec build() {
         ConnectionCreateSpec result = new ConnectionCreateSpec();
         result.setStartConnected(this.startConnected);
         result.setAllowGuestControl(this.allowGuestControl);
         return result;
      }
   }
}
