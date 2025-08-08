package com.vmware.vmc.model;

import com.vmware.vapi.bindings.StaticStructure;
import com.vmware.vapi.bindings.Structure;
import com.vmware.vapi.bindings.type.StructType;
import com.vmware.vapi.client.exception.BindingsException;
import com.vmware.vapi.data.DataValue;
import com.vmware.vapi.data.StructValue;
import com.vmware.vapi.internal.bindings.BindingsUtil;
import java.io.Serializable;
import java.util.List;
import java.util.Set;
import org.apache.commons.lang.Validate;

public final class ReservationSchedule implements Serializable, StaticStructure {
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
   private Long durationMin;
   private Long version;
   private List<Reservation> reservations;
   private List<ReservationInMw> reservationsMw;
   protected final StructValue __dynamicStructureFields;

   public ReservationSchedule() {
      this(createEmptyStructValue());
   }

   protected ReservationSchedule(StructValue __dynamicStructureFields) {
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

   public Long getDurationMin() {
      return this.durationMin;
   }

   public void setDurationMin(Long durationMin) {
      this.durationMin = durationMin;
   }

   public Long getVersion() {
      return this.version;
   }

   public void setVersion(Long version) {
      this.version = version;
   }

   public List<Reservation> getReservations() {
      return this.reservations;
   }

   public void setReservations(List<Reservation> reservations) {
      this.reservations = reservations;
   }

   public List<ReservationInMw> getReservationsMw() {
      return this.reservationsMw;
   }

   public void setReservationsMw(List<ReservationInMw> reservationsMw) {
      this.reservationsMw = reservationsMw;
   }

   public StructType _getType() {
      return StructDefinitions.reservationSchedule;
   }

   public StructValue _getDataValue() {
      StructValue dataValue = this.__dynamicStructureFields.copy();
      this._updateDataValue(dataValue);
      return dataValue;
   }

   protected void _updateDataValue(StructValue structValue) {
      structValue.setField("day_of_week", BindingsUtil.toDataValue(this.dayOfWeek, this._getType().getField("day_of_week")));
      structValue.setField("hour_of_day", BindingsUtil.toDataValue(this.hourOfDay, this._getType().getField("hour_of_day")));
      structValue.setField("duration_min", BindingsUtil.toDataValue(this.durationMin, this._getType().getField("duration_min")));
      structValue.setField("version", BindingsUtil.toDataValue(this.version, this._getType().getField("version")));
      structValue.setField("reservations", BindingsUtil.toDataValue(this.reservations, this._getType().getField("reservations")));
      structValue.setField("reservations_mw", BindingsUtil.toDataValue(this.reservationsMw, this._getType().getField("reservations_mw")));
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
      return StructDefinitions.reservationSchedule;
   }

   public String _getCanonicalName() {
      return this.__dynamicStructureFields.getName();
   }

   public static String _getCanonicalTypeName() {
      return _getClassType().getName();
   }

   public static ReservationSchedule _newInstance(StructValue structValue) {
      return new ReservationSchedule(structValue);
   }

   private static StructValue createEmptyStructValue() {
      return new StructValue(StructDefinitions.reservationSchedule.getName());
   }

   public static final class Builder {
      private String dayOfWeek;
      private Long hourOfDay;
      private Long durationMin;
      private Long version;
      private List<Reservation> reservations;
      private List<ReservationInMw> reservationsMw;

      public ReservationSchedule.Builder setDayOfWeek(String dayOfWeek) {
         this.dayOfWeek = dayOfWeek;
         return this;
      }

      public ReservationSchedule.Builder setHourOfDay(Long hourOfDay) {
         this.hourOfDay = hourOfDay;
         return this;
      }

      public ReservationSchedule.Builder setDurationMin(Long durationMin) {
         this.durationMin = durationMin;
         return this;
      }

      public ReservationSchedule.Builder setVersion(Long version) {
         this.version = version;
         return this;
      }

      public ReservationSchedule.Builder setReservations(List<Reservation> reservations) {
         this.reservations = reservations;
         return this;
      }

      public ReservationSchedule.Builder setReservationsMw(List<ReservationInMw> reservationsMw) {
         this.reservationsMw = reservationsMw;
         return this;
      }

      public ReservationSchedule build() {
         ReservationSchedule result = new ReservationSchedule();
         result.setDayOfWeek(this.dayOfWeek);
         result.setHourOfDay(this.hourOfDay);
         result.setDurationMin(this.durationMin);
         result.setVersion(this.version);
         result.setReservations(this.reservations);
         result.setReservationsMw(this.reservationsMw);
         return result;
      }
   }
}
