package com.vmware.vcenter.deployment;

import com.vmware.vapi.bindings.StaticStructure;
import com.vmware.vapi.bindings.Structure;
import com.vmware.vapi.bindings.type.StructType;
import com.vmware.vapi.client.exception.BindingsException;
import com.vmware.vapi.data.DataValue;
import com.vmware.vapi.data.StructValue;
import com.vmware.vapi.internal.bindings.BindingsUtil;
import com.vmware.vapi.std.LocalizableMessage;
import java.io.Serializable;
import java.util.Calendar;
import java.util.Set;
import org.apache.commons.lang.Validate;

public final class Notification implements Serializable, StaticStructure {
   private static final long serialVersionUID = 1L;
   private String id;
   private Calendar time;
   private LocalizableMessage message;
   private LocalizableMessage resolution;
   protected final StructValue __dynamicStructureFields;

   public Notification() {
      this(createEmptyStructValue());
   }

   protected Notification(StructValue __dynamicStructureFields) {
      Validate.notNull(__dynamicStructureFields);
      this.__dynamicStructureFields = __dynamicStructureFields;
   }

   public String getId() {
      return this.id;
   }

   public void setId(String id) {
      this.id = id;
   }

   public Calendar getTime() {
      return this.time;
   }

   public void setTime(Calendar time) {
      this.time = time;
   }

   public LocalizableMessage getMessage() {
      return this.message;
   }

   public void setMessage(LocalizableMessage message) {
      this.message = message;
   }

   public LocalizableMessage getResolution() {
      return this.resolution;
   }

   public void setResolution(LocalizableMessage resolution) {
      this.resolution = resolution;
   }

   public StructType _getType() {
      return StructDefinitions.notification;
   }

   public StructValue _getDataValue() {
      StructValue dataValue = this.__dynamicStructureFields.copy();
      this._updateDataValue(dataValue);
      return dataValue;
   }

   protected void _updateDataValue(StructValue structValue) {
      structValue.setField("id", BindingsUtil.toDataValue(this.id, this._getType().getField("id")));
      structValue.setField("time", BindingsUtil.toDataValue(this.time, this._getType().getField("time")));
      structValue.setField("message", BindingsUtil.toDataValue(this.message, this._getType().getField("message")));
      structValue.setField("resolution", BindingsUtil.toDataValue(this.resolution, this._getType().getField("resolution")));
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
      return StructDefinitions.notification;
   }

   public String _getCanonicalName() {
      return this.__dynamicStructureFields.getName();
   }

   public static String _getCanonicalTypeName() {
      return _getClassType().getName();
   }

   public static Notification _newInstance(StructValue structValue) {
      return new Notification(structValue);
   }

   private static StructValue createEmptyStructValue() {
      return new StructValue(StructDefinitions.notification.getName());
   }

   public static final class Builder {
      private String id;
      private Calendar time;
      private LocalizableMessage message;
      private LocalizableMessage resolution;

      public Builder(String id, LocalizableMessage message) {
         this.id = id;
         this.message = message;
      }

      public Notification.Builder setTime(Calendar time) {
         this.time = time;
         return this;
      }

      public Notification.Builder setResolution(LocalizableMessage resolution) {
         this.resolution = resolution;
         return this;
      }

      public Notification build() {
         Notification result = new Notification();
         result.setId(this.id);
         result.setTime(this.time);
         result.setMessage(this.message);
         result.setResolution(this.resolution);
         return result;
      }
   }
}
