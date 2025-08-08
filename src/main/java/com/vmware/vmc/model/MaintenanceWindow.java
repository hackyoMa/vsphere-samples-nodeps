package com.vmware.vmc.model;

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

public final class MaintenanceWindow implements Serializable, StaticStructure {
   private static final long serialVersionUID = 1L;
   public static final String DAY_OF_WEEK_SUNDAY = "SUNDAY";
   public static final String DAY_OF_WEEK_MONDAY = "MONDAY";
   public static final String DAY_OF_WEEK_TUESDAY = "TUESDAY";
   public static final String DAY_OF_WEEK_WEDNESDAY = "WEDNESDAY";
   public static final String DAY_OF_WEEK_THURSDAY = "THURSDAY";
   public static final String DAY_OF_WEEK_FRIDAY = "FRIDAY";
   public static final String DAY_OF_WEEK_SATURDAY = "SATURDAY";
   private String dayOfWeek;
   private Long hourOfDay;
   protected final StructValue __dynamicStructureFields;

   public MaintenanceWindow() {
      this(createEmptyStructValue());
   }

   protected MaintenanceWindow(StructValue __dynamicStructureFields) {
      Validate.notNull(__dynamicStructureFields);
      this.__dynamicStructureFields = __dynamicStructureFields;
   }

   public String getDayOfWeek() {
      return this.dayOfWeek;
   }

   public void setDayOfWeek(String dayOfWeek) {
      this.dayOfWeek = dayOfWeek;
   }

   public Long getHourOfDay() {
      return this.hourOfDay;
   }

   public void setHourOfDay(Long hourOfDay) {
      this.hourOfDay = hourOfDay;
   }

   public StructType _getType() {
      return StructDefinitions.maintenanceWindow;
   }

   public StructValue _getDataValue() {
      StructValue dataValue = this.__dynamicStructureFields.copy();
      this._updateDataValue(dataValue);
      return dataValue;
   }

   protected void _updateDataValue(StructValue structValue) {
      structValue.setField("day_of_week", BindingsUtil.toDataValue(this.dayOfWeek, this._getType().getField("day_of_week")));
      structValue.setField("hour_of_day", BindingsUtil.toDataValue(this.hourOfDay, this._getType().getField("hour_of_day")));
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
      return StructDefinitions.maintenanceWindow;
   }

   public String _getCanonicalName() {
      return this.__dynamicStructureFields.getName();
   }

   public static String _getCanonicalTypeName() {
      return _getClassType().getName();
   }

   public static MaintenanceWindow _newInstance(StructValue structValue) {
      return new MaintenanceWindow(structValue);
   }

   private static StructValue createEmptyStructValue() {
      return new StructValue(StructDefinitions.maintenanceWindow.getName());
   }

   public static final class Builder {
      private String dayOfWeek;
      private Long hourOfDay;

      public MaintenanceWindow.Builder setDayOfWeek(String dayOfWeek) {
         this.dayOfWeek = dayOfWeek;
         return this;
      }

      public MaintenanceWindow.Builder setHourOfDay(Long hourOfDay) {
         this.hourOfDay = hourOfDay;
         return this;
      }

      public MaintenanceWindow build() {
         MaintenanceWindow result = new MaintenanceWindow();
         result.setDayOfWeek(this.dayOfWeek);
         result.setHourOfDay(this.hourOfDay);
         return result;
      }
   }
}
