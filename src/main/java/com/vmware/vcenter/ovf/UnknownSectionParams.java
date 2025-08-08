package com.vmware.vcenter.ovf;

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

public final class UnknownSectionParams implements Serializable, StaticStructure {
   private static final long serialVersionUID = 1L;
   private List<UnknownSection> unknownSections;
   private String type;
   protected final StructValue __dynamicStructureFields;

   public UnknownSectionParams() {
      this(createEmptyStructValue());
   }

   protected UnknownSectionParams(StructValue __dynamicStructureFields) {
      Validate.notNull(__dynamicStructureFields);
      this.__dynamicStructureFields = __dynamicStructureFields;
   }

   public List<UnknownSection> getUnknownSections() {
      return this.unknownSections;
   }

   public void setUnknownSections(List<UnknownSection> unknownSections) {
      this.unknownSections = unknownSections;
   }

   public String getType() {
      return this.type;
   }

   public void setType(String type) {
      this.type = type;
   }

   public StructType _getType() {
      return StructDefinitions.unknownSectionParams;
   }

   public StructValue _getDataValue() {
      StructValue dataValue = this.__dynamicStructureFields.copy();
      this._updateDataValue(dataValue);
      return dataValue;
   }

   protected void _updateDataValue(StructValue structValue) {
      structValue.setField("unknown_sections", BindingsUtil.toDataValue(this.unknownSections, this._getType().getField("unknown_sections")));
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
      return StructDefinitions.unknownSectionParams;
   }

   public String _getCanonicalName() {
      return this.__dynamicStructureFields.getName();
   }

   public static String _getCanonicalTypeName() {
      return _getClassType().getName();
   }

   public static UnknownSectionParams _newInstance(StructValue structValue) {
      return new UnknownSectionParams(structValue);
   }

   private static StructValue createEmptyStructValue() {
      return new StructValue(StructDefinitions.unknownSectionParams.getName());
   }

   public static final class Builder {
      private List<UnknownSection> unknownSections;
      private String type;

      public UnknownSectionParams.Builder setUnknownSections(List<UnknownSection> unknownSections) {
         this.unknownSections = unknownSections;
         return this;
      }

      public UnknownSectionParams.Builder setType(String type) {
         this.type = type;
         return this;
      }

      public UnknownSectionParams build() {
         UnknownSectionParams result = new UnknownSectionParams();
         result.setUnknownSections(this.unknownSections);
         result.setType(this.type);
         return result;
      }
   }
}
