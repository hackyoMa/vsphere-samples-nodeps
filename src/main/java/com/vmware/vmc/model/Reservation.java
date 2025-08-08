package com.vmware.vmc.model;

import com.vmware.vapi.bindings.StaticStructure;
import com.vmware.vapi.bindings.Structure;
import com.vmware.vapi.bindings.type.StructType;
import com.vmware.vapi.client.exception.BindingsException;
import com.vmware.vapi.data.DataValue;
import com.vmware.vapi.data.StructValue;
import com.vmware.vapi.internal.bindings.BindingsUtil;
import java.io.Serializable;
import java.util.Calendar;
import java.util.Map;
import java.util.Set;
import org.apache.commons.lang.Validate;

public final class Reservation implements Serializable, StaticStructure {
   private static final long serialVersionUID = 1L;
   private Long duration;
   private String rid;
   private String createTime;
   private Calendar startTime;
   private Map<String, String> metadata;
   protected final StructValue __dynamicStructureFields;

   public Reservation() {
      this(createEmptyStructValue());
   }

   protected Reservation(StructValue __dynamicStructureFields) {
      Validate.notNull(__dynamicStructureFields);
      this.__dynamicStructureFields = __dynamicStructureFields;
   }

   public Long getDuration() {
      return this.duration;
   }

   public void setDuration(Long duration) {
      this.duration = duration;
   }

   public String getRid() {
      return this.rid;
   }

   public void setRid(String rid) {
      this.rid = rid;
   }

   public String getCreateTime() {
      return this.createTime;
   }

   public void setCreateTime(String createTime) {
      this.createTime = createTime;
   }

   public Calendar getStartTime() {
      return this.startTime;
   }

   public void setStartTime(Calendar startTime) {
      this.startTime = startTime;
   }

   public Map<String, String> getMetadata() {
      return this.metadata;
   }

   public void setMetadata(Map<String, String> metadata) {
      this.metadata = metadata;
   }

   public StructType _getType() {
      return StructDefinitions.reservation;
   }

   public StructValue _getDataValue() {
      StructValue dataValue = this.__dynamicStructureFields.copy();
      this._updateDataValue(dataValue);
      return dataValue;
   }

   protected void _updateDataValue(StructValue structValue) {
      structValue.setField("duration", BindingsUtil.toDataValue(this.duration, this._getType().getField("duration")));
      structValue.setField("rid", BindingsUtil.toDataValue(this.rid, this._getType().getField("rid")));
      structValue.setField("create_time", BindingsUtil.toDataValue(this.createTime, this._getType().getField("create_time")));
      structValue.setField("start_time", BindingsUtil.toDataValue(this.startTime, this._getType().getField("start_time")));
      structValue.setField("metadata", BindingsUtil.toDataValue(this.metadata, this._getType().getField("metadata")));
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
      return StructDefinitions.reservation;
   }

   public String _getCanonicalName() {
      return this.__dynamicStructureFields.getName();
   }

   public static String _getCanonicalTypeName() {
      return _getClassType().getName();
   }

   public static Reservation _newInstance(StructValue structValue) {
      return new Reservation(structValue);
   }

   private static StructValue createEmptyStructValue() {
      return new StructValue(StructDefinitions.reservation.getName());
   }

   public static final class Builder {
      private Long duration;
      private String rid;
      private String createTime;
      private Calendar startTime;
      private Map<String, String> metadata;

      public Reservation.Builder setDuration(Long duration) {
         this.duration = duration;
         return this;
      }

      public Reservation.Builder setRid(String rid) {
         this.rid = rid;
         return this;
      }

      public Reservation.Builder setCreateTime(String createTime) {
         this.createTime = createTime;
         return this;
      }

      public Reservation.Builder setStartTime(Calendar startTime) {
         this.startTime = startTime;
         return this;
      }

      public Reservation.Builder setMetadata(Map<String, String> metadata) {
         this.metadata = metadata;
         return this;
      }

      public Reservation build() {
         Reservation result = new Reservation();
         result.setDuration(this.duration);
         result.setRid(this.rid);
         result.setCreateTime(this.createTime);
         result.setStartTime(this.startTime);
         result.setMetadata(this.metadata);
         return result;
      }
   }
}
