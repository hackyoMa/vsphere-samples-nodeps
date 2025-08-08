package com.vmware.vcenter.ovf;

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

public final class VcenterExtensionParams implements Serializable, StaticStructure {
   private static final long serialVersionUID = 1L;
   private Boolean required;
   private Boolean registrationAccepted;
   private String type;
   protected final StructValue __dynamicStructureFields;

   public VcenterExtensionParams() {
      this(createEmptyStructValue());
   }

   protected VcenterExtensionParams(StructValue __dynamicStructureFields) {
      Validate.notNull(__dynamicStructureFields);
      this.__dynamicStructureFields = __dynamicStructureFields;
   }

   public Boolean getRequired() {
      return this.required;
   }

   public void setRequired(Boolean required) {
      this.required = required;
   }

   public Boolean getRegistrationAccepted() {
      return this.registrationAccepted;
   }

   public void setRegistrationAccepted(Boolean registrationAccepted) {
      this.registrationAccepted = registrationAccepted;
   }

   public String getType() {
      return this.type;
   }

   public void setType(String type) {
      this.type = type;
   }

   public StructType _getType() {
      return StructDefinitions.vcenterExtensionParams;
   }

   public StructValue _getDataValue() {
      StructValue dataValue = this.__dynamicStructureFields.copy();
      this._updateDataValue(dataValue);
      return dataValue;
   }

   protected void _updateDataValue(StructValue structValue) {
      structValue.setField("required", BindingsUtil.toDataValue(this.required, this._getType().getField("required")));
      structValue.setField("registration_accepted", BindingsUtil.toDataValue(this.registrationAccepted, this._getType().getField("registration_accepted")));
      structValue.setField("type", BindingsUtil.toDataValue(this.type, this._getType().getField("type")));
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
      return StructDefinitions.vcenterExtensionParams;
   }

   public String _getCanonicalName() {
      return this.__dynamicStructureFields.getName();
   }

   public static String _getCanonicalTypeName() {
      return _getClassType().getName();
   }

   public static VcenterExtensionParams _newInstance(StructValue structValue) {
      return new VcenterExtensionParams(structValue);
   }

   private static StructValue createEmptyStructValue() {
      return new StructValue(StructDefinitions.vcenterExtensionParams.getName());
   }

   public static final class Builder {
      private Boolean required;
      private Boolean registrationAccepted;
      private String type;

      public VcenterExtensionParams.Builder setRequired(Boolean required) {
         this.required = required;
         return this;
      }

      public VcenterExtensionParams.Builder setRegistrationAccepted(Boolean registrationAccepted) {
         this.registrationAccepted = registrationAccepted;
         return this;
      }

      public VcenterExtensionParams.Builder setType(String type) {
         this.type = type;
         return this;
      }

      public VcenterExtensionParams build() {
         VcenterExtensionParams result = new VcenterExtensionParams();
         result.setRequired(this.required);
         result.setRegistrationAccepted(this.registrationAccepted);
         result.setType(this.type);
         return result;
      }
   }
}
