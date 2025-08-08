package com.vmware.appliance.system;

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

public interface TimeTypes {
   public static final class SystemTimeStruct implements Serializable, StaticStructure {
      private static final long serialVersionUID = 1L;
      private double secondsSinceEpoch;
      private String date;
      private String time;
      private String timezone;
      protected final StructValue __dynamicStructureFields;

      public SystemTimeStruct() {
         this(createEmptyStructValue());
      }

      protected SystemTimeStruct(StructValue __dynamicStructureFields) {
         Validate.notNull(__dynamicStructureFields);
         this.__dynamicStructureFields = __dynamicStructureFields;
      }

      public double getSecondsSinceEpoch() {
         return this.secondsSinceEpoch;
      }

      public void setSecondsSinceEpoch(double secondsSinceEpoch) {
         this.secondsSinceEpoch = secondsSinceEpoch;
      }

      public String getDate() {
         return this.date;
      }

      public void setDate(String date) {
         this.date = date;
      }

      public String getTime() {
         return this.time;
      }

      public void setTime(String time) {
         this.time = time;
      }

      public String getTimezone() {
         return this.timezone;
      }

      public void setTimezone(String timezone) {
         this.timezone = timezone;
      }

      public StructType _getType() {
         return TimeDefinitions.systemTimeStruct;
      }

      public StructValue _getDataValue() {
         StructValue dataValue = this.__dynamicStructureFields.copy();
         this._updateDataValue(dataValue);
         return dataValue;
      }

      protected void _updateDataValue(StructValue structValue) {
         structValue.setField("seconds_since_epoch", BindingsUtil.toDataValue(this.secondsSinceEpoch, this._getType().getField("seconds_since_epoch")));
         structValue.setField("date", BindingsUtil.toDataValue(this.date, this._getType().getField("date")));
         structValue.setField("time", BindingsUtil.toDataValue(this.time, this._getType().getField("time")));
         structValue.setField("timezone", BindingsUtil.toDataValue(this.timezone, this._getType().getField("timezone")));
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
         return TimeDefinitions.systemTimeStruct;
      }

      public String _getCanonicalName() {
         return this.__dynamicStructureFields.getName();
      }

      public static String _getCanonicalTypeName() {
         return _getClassType().getName();
      }

      public static TimeTypes.SystemTimeStruct _newInstance(StructValue structValue) {
         return new TimeTypes.SystemTimeStruct(structValue);
      }

      private static StructValue createEmptyStructValue() {
         return new StructValue(TimeDefinitions.systemTimeStruct.getName());
      }

      public static final class Builder {
         private double secondsSinceEpoch;
         private String date;
         private String time;
         private String timezone;

         public Builder(double secondsSinceEpoch, String date, String time, String timezone) {
            this.secondsSinceEpoch = secondsSinceEpoch;
            this.date = date;
            this.time = time;
            this.timezone = timezone;
         }

         public TimeTypes.SystemTimeStruct build() {
            TimeTypes.SystemTimeStruct result = new TimeTypes.SystemTimeStruct();
            result.setSecondsSinceEpoch(this.secondsSinceEpoch);
            result.setDate(this.date);
            result.setTime(this.time);
            result.setTimezone(this.timezone);
            return result;
         }
      }
   }
}
