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

public final class InteractionPermissions implements Serializable, StaticStructure {
   private static final long serialVersionUID = 1L;
   private Boolean managePermission;
   private Boolean viewPermission;
   protected final StructValue __dynamicStructureFields;

   public InteractionPermissions() {
      this(createEmptyStructValue());
   }

   protected InteractionPermissions(StructValue __dynamicStructureFields) {
      Validate.notNull(__dynamicStructureFields);
      this.__dynamicStructureFields = __dynamicStructureFields;
   }

   public Boolean getManagePermission() {
      return this.managePermission;
   }

   public void setManagePermission(Boolean managePermission) {
      this.managePermission = managePermission;
   }

   public Boolean getViewPermission() {
      return this.viewPermission;
   }

   public void setViewPermission(Boolean viewPermission) {
      this.viewPermission = viewPermission;
   }

   public StructType _getType() {
      return StructDefinitions.interactionPermissions;
   }

   public StructValue _getDataValue() {
      StructValue dataValue = this.__dynamicStructureFields.copy();
      this._updateDataValue(dataValue);
      return dataValue;
   }

   protected void _updateDataValue(StructValue structValue) {
      structValue.setField("managePermission", BindingsUtil.toDataValue(this.managePermission, this._getType().getField("managePermission")));
      structValue.setField("viewPermission", BindingsUtil.toDataValue(this.viewPermission, this._getType().getField("viewPermission")));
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
      return StructDefinitions.interactionPermissions;
   }

   public String _getCanonicalName() {
      return this.__dynamicStructureFields.getName();
   }

   public static String _getCanonicalTypeName() {
      return _getClassType().getName();
   }

   public static InteractionPermissions _newInstance(StructValue structValue) {
      return new InteractionPermissions(structValue);
   }

   private static StructValue createEmptyStructValue() {
      return new StructValue(StructDefinitions.interactionPermissions.getName());
   }

   public static final class Builder {
      private Boolean managePermission;
      private Boolean viewPermission;

      public InteractionPermissions.Builder setManagePermission(Boolean managePermission) {
         this.managePermission = managePermission;
         return this;
      }

      public InteractionPermissions.Builder setViewPermission(Boolean viewPermission) {
         this.viewPermission = viewPermission;
         return this;
      }

      public InteractionPermissions build() {
         InteractionPermissions result = new InteractionPermissions();
         result.setManagePermission(this.managePermission);
         result.setViewPermission(this.viewPermission);
         return result;
      }
   }
}
