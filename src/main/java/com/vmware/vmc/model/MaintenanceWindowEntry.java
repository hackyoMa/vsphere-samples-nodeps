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

public final class MaintenanceWindowEntry implements Serializable, StaticStructure {
   private static final long serialVersionUID = 1L;
   private ReservationSchedule reservationSchedule;
   private String reservationId;
   private Boolean isUndergoingMaintenance;
   private String sddcId;
   protected final StructValue __dynamicStructureFields;

   public MaintenanceWindowEntry() {
      this(createEmptyStructValue());
   }

   protected MaintenanceWindowEntry(StructValue __dynamicStructureFields) {
      Validate.notNull(__dynamicStructureFields);
      this.__dynamicStructureFields = __dynamicStructureFields;
   }

   public ReservationSchedule getReservationSchedule() {
      return this.reservationSchedule;
   }

   public void setReservationSchedule(ReservationSchedule reservationSchedule) {
      this.reservationSchedule = reservationSchedule;
   }

   public String getReservationId() {
      return this.reservationId;
   }

   public void setReservationId(String reservationId) {
      this.reservationId = reservationId;
   }

   public Boolean getIsUndergoingMaintenance() {
      return this.isUndergoingMaintenance;
   }

   public void setIsUndergoingMaintenance(Boolean isUndergoingMaintenance) {
      this.isUndergoingMaintenance = isUndergoingMaintenance;
   }

   public String getSddcId() {
      return this.sddcId;
   }

   public void setSddcId(String sddcId) {
      this.sddcId = sddcId;
   }

   public StructType _getType() {
      return StructDefinitions.maintenanceWindowEntry;
   }

   public StructValue _getDataValue() {
      StructValue dataValue = this.__dynamicStructureFields.copy();
      this._updateDataValue(dataValue);
      return dataValue;
   }

   protected void _updateDataValue(StructValue structValue) {
      structValue.setField("reservation_schedule", BindingsUtil.toDataValue(this.reservationSchedule, this._getType().getField("reservation_schedule")));
      structValue.setField("reservation_id", BindingsUtil.toDataValue(this.reservationId, this._getType().getField("reservation_id")));
      structValue.setField("is_undergoing_maintenance", BindingsUtil.toDataValue(this.isUndergoingMaintenance, this._getType().getField("is_undergoing_maintenance")));
      structValue.setField("sddc_id", BindingsUtil.toDataValue(this.sddcId, this._getType().getField("sddc_id")));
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
      return StructDefinitions.maintenanceWindowEntry;
   }

   public String _getCanonicalName() {
      return this.__dynamicStructureFields.getName();
   }

   public static String _getCanonicalTypeName() {
      return _getClassType().getName();
   }

   public static MaintenanceWindowEntry _newInstance(StructValue structValue) {
      return new MaintenanceWindowEntry(structValue);
   }

   private static StructValue createEmptyStructValue() {
      return new StructValue(StructDefinitions.maintenanceWindowEntry.getName());
   }

   public static final class Builder {
      private ReservationSchedule reservationSchedule;
      private String reservationId;
      private Boolean isUndergoingMaintenance;
      private String sddcId;

      public MaintenanceWindowEntry.Builder setReservationSchedule(ReservationSchedule reservationSchedule) {
         this.reservationSchedule = reservationSchedule;
         return this;
      }

      public MaintenanceWindowEntry.Builder setReservationId(String reservationId) {
         this.reservationId = reservationId;
         return this;
      }

      public MaintenanceWindowEntry.Builder setIsUndergoingMaintenance(Boolean isUndergoingMaintenance) {
         this.isUndergoingMaintenance = isUndergoingMaintenance;
         return this;
      }

      public MaintenanceWindowEntry.Builder setSddcId(String sddcId) {
         this.sddcId = sddcId;
         return this;
      }

      public MaintenanceWindowEntry build() {
         MaintenanceWindowEntry result = new MaintenanceWindowEntry();
         result.setReservationSchedule(this.reservationSchedule);
         result.setReservationId(this.reservationId);
         result.setIsUndergoingMaintenance(this.isUndergoingMaintenance);
         result.setSddcId(this.sddcId);
         return result;
      }
   }
}
