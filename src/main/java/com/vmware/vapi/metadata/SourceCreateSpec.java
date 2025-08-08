package com.vmware.vapi.metadata;

import com.vmware.vapi.bindings.StaticStructure;
import com.vmware.vapi.bindings.Structure;
import com.vmware.vapi.bindings.type.StructType;
import com.vmware.vapi.client.exception.BindingsException;
import com.vmware.vapi.data.DataValue;
import com.vmware.vapi.data.StructValue;
import com.vmware.vapi.internal.bindings.BindingsUtil;
import java.io.Serializable;
import java.net.URI;
import java.util.Set;
import org.apache.commons.lang.Validate;

public final class SourceCreateSpec implements Serializable, StaticStructure {
   private static final long serialVersionUID = 1L;
   private String description;
   private SourceType type;
   private String filepath;
   private URI address;
   protected final StructValue __dynamicStructureFields;

   public SourceCreateSpec() {
      this(createEmptyStructValue());
   }

   protected SourceCreateSpec(StructValue __dynamicStructureFields) {
      Validate.notNull(__dynamicStructureFields);
      this.__dynamicStructureFields = __dynamicStructureFields;
   }

   public String getDescription() {
      return this.description;
   }

   public void setDescription(String description) {
      this.description = description;
   }

   public SourceType getType() {
      return this.type;
   }

   public void setType(SourceType type) {
      this.type = type;
   }

   public String getFilepath() {
      return this.filepath;
   }

   public void setFilepath(String filepath) {
      this.filepath = filepath;
   }

   public URI getAddress() {
      return this.address;
   }

   public void setAddress(URI address) {
      this.address = address;
   }

   public StructType _getType() {
      return StructDefinitions.sourceCreateSpec;
   }

   public StructValue _getDataValue() {
      StructValue dataValue = this.__dynamicStructureFields.copy();
      this._updateDataValue(dataValue);
      return dataValue;
   }

   protected void _updateDataValue(StructValue structValue) {
      structValue.setField("description", BindingsUtil.toDataValue(this.description, this._getType().getField("description")));
      structValue.setField("type", BindingsUtil.toDataValue(this.type, this._getType().getField("type")));
      structValue.setField("filepath", BindingsUtil.toDataValue(this.filepath, this._getType().getField("filepath")));
      structValue.setField("address", BindingsUtil.toDataValue(this.address, this._getType().getField("address")));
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
      return StructDefinitions.sourceCreateSpec;
   }

   public String _getCanonicalName() {
      return this.__dynamicStructureFields.getName();
   }

   public static String _getCanonicalTypeName() {
      return _getClassType().getName();
   }

   public static SourceCreateSpec _newInstance(StructValue structValue) {
      return new SourceCreateSpec(structValue);
   }

   private static StructValue createEmptyStructValue() {
      return new StructValue(StructDefinitions.sourceCreateSpec.getName());
   }

   public static final class Builder {
      private String description;
      private SourceType type;
      private String filepath;
      private URI address;

      public Builder(String description, SourceType type) {
         this.description = description;
         this.type = type;
      }

      public SourceCreateSpec.Builder setFilepath(String filepath) {
         this.filepath = filepath;
         return this;
      }

      public SourceCreateSpec.Builder setAddress(URI address) {
         this.address = address;
         return this;
      }

      public SourceCreateSpec build() {
         SourceCreateSpec result = new SourceCreateSpec();
         result.setDescription(this.description);
         result.setType(this.type);
         result.setFilepath(this.filepath);
         result.setAddress(this.address);
         return result;
      }
   }
}
