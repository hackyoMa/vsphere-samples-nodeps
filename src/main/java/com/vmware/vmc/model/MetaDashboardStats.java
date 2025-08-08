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

public final class MetaDashboardStats implements Serializable, StaticStructure {
   private static final long serialVersionUID = 1L;
   private List<Vnic> vnics;
   private Long endTime;
   private Long startTime;
   private Long interval;
   protected final StructValue __dynamicStructureFields;

   public MetaDashboardStats() {
      this(createEmptyStructValue());
   }

   protected MetaDashboardStats(StructValue __dynamicStructureFields) {
      Validate.notNull(__dynamicStructureFields);
      this.__dynamicStructureFields = __dynamicStructureFields;
   }

   public List<Vnic> getVnics() {
      return this.vnics;
   }

   public void setVnics(List<Vnic> vnics) {
      this.vnics = vnics;
   }

   public Long getEndTime() {
      return this.endTime;
   }

   public void setEndTime(Long endTime) {
      this.endTime = endTime;
   }

   public Long getStartTime() {
      return this.startTime;
   }

   public void setStartTime(Long startTime) {
      this.startTime = startTime;
   }

   public Long getInterval() {
      return this.interval;
   }

   public void setInterval(Long interval) {
      this.interval = interval;
   }

   public StructType _getType() {
      return StructDefinitions.metaDashboardStats;
   }

   public StructValue _getDataValue() {
      StructValue dataValue = this.__dynamicStructureFields.copy();
      this._updateDataValue(dataValue);
      return dataValue;
   }

   protected void _updateDataValue(StructValue structValue) {
      structValue.setField("vnics", BindingsUtil.toDataValue(this.vnics, this._getType().getField("vnics")));
      structValue.setField("endTime", BindingsUtil.toDataValue(this.endTime, this._getType().getField("endTime")));
      structValue.setField("startTime", BindingsUtil.toDataValue(this.startTime, this._getType().getField("startTime")));
      structValue.setField("interval", BindingsUtil.toDataValue(this.interval, this._getType().getField("interval")));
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
      return StructDefinitions.metaDashboardStats;
   }

   public String _getCanonicalName() {
      return this.__dynamicStructureFields.getName();
   }

   public static String _getCanonicalTypeName() {
      return _getClassType().getName();
   }

   public static MetaDashboardStats _newInstance(StructValue structValue) {
      return new MetaDashboardStats(structValue);
   }

   private static StructValue createEmptyStructValue() {
      return new StructValue(StructDefinitions.metaDashboardStats.getName());
   }

   public static final class Builder {
      private List<Vnic> vnics;
      private Long endTime;
      private Long startTime;
      private Long interval;

      public MetaDashboardStats.Builder setVnics(List<Vnic> vnics) {
         this.vnics = vnics;
         return this;
      }

      public MetaDashboardStats.Builder setEndTime(Long endTime) {
         this.endTime = endTime;
         return this;
      }

      public MetaDashboardStats.Builder setStartTime(Long startTime) {
         this.startTime = startTime;
         return this;
      }

      public MetaDashboardStats.Builder setInterval(Long interval) {
         this.interval = interval;
         return this;
      }

      public MetaDashboardStats build() {
         MetaDashboardStats result = new MetaDashboardStats();
         result.setVnics(this.vnics);
         result.setEndTime(this.endTime);
         result.setStartTime(this.startTime);
         result.setInterval(this.interval);
         return result;
      }
   }
}
