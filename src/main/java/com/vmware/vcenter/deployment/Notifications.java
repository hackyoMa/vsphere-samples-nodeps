package com.vmware.vcenter.deployment;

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

public final class Notifications implements Serializable, StaticStructure {
   private static final long serialVersionUID = 1L;
   private List<Notification> info;
   private List<Notification> warnings;
   private List<Notification> errors;
   protected final StructValue __dynamicStructureFields;

   public Notifications() {
      this(createEmptyStructValue());
   }

   protected Notifications(StructValue __dynamicStructureFields) {
      Validate.notNull(__dynamicStructureFields);
      this.__dynamicStructureFields = __dynamicStructureFields;
   }

   public List<Notification> getInfo() {
      return this.info;
   }

   public void setInfo(List<Notification> info) {
      this.info = info;
   }

   public List<Notification> getWarnings() {
      return this.warnings;
   }

   public void setWarnings(List<Notification> warnings) {
      this.warnings = warnings;
   }

   public List<Notification> getErrors() {
      return this.errors;
   }

   public void setErrors(List<Notification> errors) {
      this.errors = errors;
   }

   public StructType _getType() {
      return StructDefinitions.notifications;
   }

   public StructValue _getDataValue() {
      StructValue dataValue = this.__dynamicStructureFields.copy();
      this._updateDataValue(dataValue);
      return dataValue;
   }

   protected void _updateDataValue(StructValue structValue) {
      structValue.setField("info", BindingsUtil.toDataValue(this.info, this._getType().getField("info")));
      structValue.setField("warnings", BindingsUtil.toDataValue(this.warnings, this._getType().getField("warnings")));
      structValue.setField("errors", BindingsUtil.toDataValue(this.errors, this._getType().getField("errors")));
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
      return StructDefinitions.notifications;
   }

   public String _getCanonicalName() {
      return this.__dynamicStructureFields.getName();
   }

   public static String _getCanonicalTypeName() {
      return _getClassType().getName();
   }

   public static Notifications _newInstance(StructValue structValue) {
      return new Notifications(structValue);
   }

   private static StructValue createEmptyStructValue() {
      return new StructValue(StructDefinitions.notifications.getName());
   }

   public static final class Builder {
      private List<Notification> info;
      private List<Notification> warnings;
      private List<Notification> errors;

      public Notifications.Builder setInfo(List<Notification> info) {
         this.info = info;
         return this;
      }

      public Notifications.Builder setWarnings(List<Notification> warnings) {
         this.warnings = warnings;
         return this;
      }

      public Notifications.Builder setErrors(List<Notification> errors) {
         this.errors = errors;
         return this;
      }

      public Notifications build() {
         Notifications result = new Notifications();
         result.setInfo(this.info);
         result.setWarnings(this.warnings);
         result.setErrors(this.errors);
         return result;
      }
   }
}
