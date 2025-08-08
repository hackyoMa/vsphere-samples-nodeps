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

public final class ScaleOutGroup implements Serializable, StaticStructure {
   private static final long serialVersionUID = 1L;
   private String id;
   private String description;
   private Long instanceCount;
   private Long minimumInstanceCount;
   private Long maximumInstanceCount;
   protected final StructValue __dynamicStructureFields;

   public ScaleOutGroup() {
      this(createEmptyStructValue());
   }

   protected ScaleOutGroup(StructValue __dynamicStructureFields) {
      Validate.notNull(__dynamicStructureFields);
      this.__dynamicStructureFields = __dynamicStructureFields;
   }

   public String getId() {
      return this.id;
   }

   public void setId(String id) {
      this.id = id;
   }

   public String getDescription() {
      return this.description;
   }

   public void setDescription(String description) {
      this.description = description;
   }

   public Long getInstanceCount() {
      return this.instanceCount;
   }

   public void setInstanceCount(Long instanceCount) {
      this.instanceCount = instanceCount;
   }

   public Long getMinimumInstanceCount() {
      return this.minimumInstanceCount;
   }

   public void setMinimumInstanceCount(Long minimumInstanceCount) {
      this.minimumInstanceCount = minimumInstanceCount;
   }

   public Long getMaximumInstanceCount() {
      return this.maximumInstanceCount;
   }

   public void setMaximumInstanceCount(Long maximumInstanceCount) {
      this.maximumInstanceCount = maximumInstanceCount;
   }

   public StructType _getType() {
      return StructDefinitions.scaleOutGroup;
   }

   public StructValue _getDataValue() {
      StructValue dataValue = this.__dynamicStructureFields.copy();
      this._updateDataValue(dataValue);
      return dataValue;
   }

   protected void _updateDataValue(StructValue structValue) {
      structValue.setField("id", BindingsUtil.toDataValue(this.id, this._getType().getField("id")));
      structValue.setField("description", BindingsUtil.toDataValue(this.description, this._getType().getField("description")));
      structValue.setField("instance_count", BindingsUtil.toDataValue(this.instanceCount, this._getType().getField("instance_count")));
      structValue.setField("minimum_instance_count", BindingsUtil.toDataValue(this.minimumInstanceCount, this._getType().getField("minimum_instance_count")));
      structValue.setField("maximum_instance_count", BindingsUtil.toDataValue(this.maximumInstanceCount, this._getType().getField("maximum_instance_count")));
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
      return StructDefinitions.scaleOutGroup;
   }

   public String _getCanonicalName() {
      return this.__dynamicStructureFields.getName();
   }

   public static String _getCanonicalTypeName() {
      return _getClassType().getName();
   }

   public static ScaleOutGroup _newInstance(StructValue structValue) {
      return new ScaleOutGroup(structValue);
   }

   private static StructValue createEmptyStructValue() {
      return new StructValue(StructDefinitions.scaleOutGroup.getName());
   }

   public static final class Builder {
      private String id;
      private String description;
      private Long instanceCount;
      private Long minimumInstanceCount;
      private Long maximumInstanceCount;

      public ScaleOutGroup.Builder setId(String id) {
         this.id = id;
         return this;
      }

      public ScaleOutGroup.Builder setDescription(String description) {
         this.description = description;
         return this;
      }

      public ScaleOutGroup.Builder setInstanceCount(Long instanceCount) {
         this.instanceCount = instanceCount;
         return this;
      }

      public ScaleOutGroup.Builder setMinimumInstanceCount(Long minimumInstanceCount) {
         this.minimumInstanceCount = minimumInstanceCount;
         return this;
      }

      public ScaleOutGroup.Builder setMaximumInstanceCount(Long maximumInstanceCount) {
         this.maximumInstanceCount = maximumInstanceCount;
         return this;
      }

      public ScaleOutGroup build() {
         ScaleOutGroup result = new ScaleOutGroup();
         result.setId(this.id);
         result.setDescription(this.description);
         result.setInstanceCount(this.instanceCount);
         result.setMinimumInstanceCount(this.minimumInstanceCount);
         result.setMaximumInstanceCount(this.maximumInstanceCount);
         return result;
      }
   }
}
