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

public final class ReservationInMw implements Serializable, StaticStructure {
   private static final long serialVersionUID = 1L;
   private String rid;
   private String weekOf;
   private Calendar createTime;
   private Map<String, String> metadata;
   protected final StructValue __dynamicStructureFields;

   public ReservationInMw() {
      this(createEmptyStructValue());
   }

   protected ReservationInMw(StructValue __dynamicStructureFields) {
      Validate.notNull(__dynamicStructureFields);
      this.__dynamicStructureFields = __dynamicStructureFields;
   }

   public String getRid() {
      return this.rid;
   }

   public void setRid(String rid) {
      this.rid = rid;
   }

   public String getWeekOf() {
      return this.weekOf;
   }

   public void setWeekOf(String weekOf) {
      this.weekOf = weekOf;
   }

   public Calendar getCreateTime() {
      return this.createTime;
   }

   public void setCreateTime(Calendar createTime) {
      this.createTime = createTime;
   }

   public Map<String, String> getMetadata() {
      return this.metadata;
   }

   public void setMetadata(Map<String, String> metadata) {
      this.metadata = metadata;
   }

   public StructType _getType() {
      return StructDefinitions.reservationInMw;
   }

   public StructValue _getDataValue() {
      StructValue dataValue = this.__dynamicStructureFields.copy();
      this._updateDataValue(dataValue);
      return dataValue;
   }

   protected void _updateDataValue(StructValue structValue) {
      structValue.setField("rid", BindingsUtil.toDataValue(this.rid, this._getType().getField("rid")));
      structValue.setField("week_of", BindingsUtil.toDataValue(this.weekOf, this._getType().getField("week_of")));
      structValue.setField("create_time", BindingsUtil.toDataValue(this.createTime, this._getType().getField("create_time")));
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
      return StructDefinitions.reservationInMw;
   }

   public String _getCanonicalName() {
      return this.__dynamicStructureFields.getName();
   }

   public static String _getCanonicalTypeName() {
      return _getClassType().getName();
   }

   public static ReservationInMw _newInstance(StructValue structValue) {
      return new ReservationInMw(structValue);
   }

   private static StructValue createEmptyStructValue() {
      return new StructValue(StructDefinitions.reservationInMw.getName());
   }

   public static final class Builder {
      private String rid;
      private String weekOf;
      private Calendar createTime;
      private Map<String, String> metadata;

      public ReservationInMw.Builder setRid(String rid) {
         this.rid = rid;
         return this;
      }

      public ReservationInMw.Builder setWeekOf(String weekOf) {
         this.weekOf = weekOf;
         return this;
      }

      public ReservationInMw.Builder setCreateTime(Calendar createTime) {
         this.createTime = createTime;
         return this;
      }

      public ReservationInMw.Builder setMetadata(Map<String, String> metadata) {
         this.metadata = metadata;
         return this;
      }

      public ReservationInMw build() {
         ReservationInMw result = new ReservationInMw();
         result.setRid(this.rid);
         result.setWeekOf(this.weekOf);
         result.setCreateTime(this.createTime);
         result.setMetadata(this.metadata);
         return result;
      }
   }
}
