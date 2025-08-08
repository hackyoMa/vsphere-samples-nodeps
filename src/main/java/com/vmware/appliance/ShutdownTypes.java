package com.vmware.appliance;

import com.vmware.vapi.bindings.StaticStructure;
import com.vmware.vapi.bindings.Structure;
import com.vmware.vapi.bindings.type.StructType;
import com.vmware.vapi.client.exception.BindingsException;
import com.vmware.vapi.data.DataValue;
import com.vmware.vapi.data.StructValue;
import com.vmware.vapi.internal.bindings.BindingsUtil;
import java.io.Serializable;
import java.util.Calendar;
import java.util.Set;
import org.apache.commons.lang.Validate;

public interface ShutdownTypes {
   public static final class ShutdownConfig implements Serializable, StaticStructure {
      private static final long serialVersionUID = 1L;
      private Calendar shutdownTime;
      private String action;
      private String reason;
      protected final StructValue __dynamicStructureFields;

      public ShutdownConfig() {
         this(createEmptyStructValue());
      }

      protected ShutdownConfig(StructValue __dynamicStructureFields) {
         Validate.notNull(__dynamicStructureFields);
         this.__dynamicStructureFields = __dynamicStructureFields;
      }

      public Calendar getShutdownTime() {
         return this.shutdownTime;
      }

      public void setShutdownTime(Calendar shutdownTime) {
         this.shutdownTime = shutdownTime;
      }

      public String getAction() {
         return this.action;
      }

      public void setAction(String action) {
         this.action = action;
      }

      public String getReason() {
         return this.reason;
      }

      public void setReason(String reason) {
         this.reason = reason;
      }

      public StructType _getType() {
         return ShutdownDefinitions.shutdownConfig;
      }

      public StructValue _getDataValue() {
         StructValue dataValue = this.__dynamicStructureFields.copy();
         this._updateDataValue(dataValue);
         return dataValue;
      }

      protected void _updateDataValue(StructValue structValue) {
         structValue.setField("shutdown_time", BindingsUtil.toDataValue(this.shutdownTime, this._getType().getField("shutdown_time")));
         structValue.setField("action", BindingsUtil.toDataValue(this.action, this._getType().getField("action")));
         structValue.setField("reason", BindingsUtil.toDataValue(this.reason, this._getType().getField("reason")));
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
         return ShutdownDefinitions.shutdownConfig;
      }

      public String _getCanonicalName() {
         return this.__dynamicStructureFields.getName();
      }

      public static String _getCanonicalTypeName() {
         return _getClassType().getName();
      }

      public static ShutdownTypes.ShutdownConfig _newInstance(StructValue structValue) {
         return new ShutdownTypes.ShutdownConfig(structValue);
      }

      private static StructValue createEmptyStructValue() {
         return new StructValue(ShutdownDefinitions.shutdownConfig.getName());
      }

      public static final class Builder {
         private Calendar shutdownTime;
         private String action;
         private String reason;

         public Builder(String action, String reason) {
            this.action = action;
            this.reason = reason;
         }

         public ShutdownTypes.ShutdownConfig.Builder setShutdownTime(Calendar shutdownTime) {
            this.shutdownTime = shutdownTime;
            return this;
         }

         public ShutdownTypes.ShutdownConfig build() {
            ShutdownTypes.ShutdownConfig result = new ShutdownTypes.ShutdownConfig();
            result.setShutdownTime(this.shutdownTime);
            result.setAction(this.action);
            result.setReason(this.reason);
            return result;
         }
      }
   }
}
