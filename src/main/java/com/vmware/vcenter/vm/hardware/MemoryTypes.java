package com.vmware.vcenter.vm.hardware;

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

public interface MemoryTypes {
   public static final class UpdateSpec implements Serializable, StaticStructure {
      private static final long serialVersionUID = 1L;
      private Long sizeMiB;
      private Boolean hotAddEnabled;
      protected final StructValue __dynamicStructureFields;

      public UpdateSpec() {
         this(createEmptyStructValue());
      }

      protected UpdateSpec(StructValue __dynamicStructureFields) {
         Validate.notNull(__dynamicStructureFields);
         this.__dynamicStructureFields = __dynamicStructureFields;
      }

      public Long getSizeMiB() {
         return this.sizeMiB;
      }

      public void setSizeMiB(Long sizeMiB) {
         this.sizeMiB = sizeMiB;
      }

      public Boolean getHotAddEnabled() {
         return this.hotAddEnabled;
      }

      public void setHotAddEnabled(Boolean hotAddEnabled) {
         this.hotAddEnabled = hotAddEnabled;
      }

      public StructType _getType() {
         return MemoryDefinitions.updateSpec;
      }

      public StructValue _getDataValue() {
         StructValue dataValue = this.__dynamicStructureFields.copy();
         this._updateDataValue(dataValue);
         return dataValue;
      }

      protected void _updateDataValue(StructValue structValue) {
         structValue.setField("size_MiB", BindingsUtil.toDataValue(this.sizeMiB, this._getType().getField("size_MiB")));
         structValue.setField("hot_add_enabled", BindingsUtil.toDataValue(this.hotAddEnabled, this._getType().getField("hot_add_enabled")));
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
         return MemoryDefinitions.updateSpec;
      }

      public String _getCanonicalName() {
         return this.__dynamicStructureFields.getName();
      }

      public static String _getCanonicalTypeName() {
         return _getClassType().getName();
      }

      public static MemoryTypes.UpdateSpec _newInstance(StructValue structValue) {
         return new MemoryTypes.UpdateSpec(structValue);
      }

      private static StructValue createEmptyStructValue() {
         return new StructValue(MemoryDefinitions.updateSpec.getName());
      }

      public static final class Builder {
         private Long sizeMiB;
         private Boolean hotAddEnabled;

         public MemoryTypes.UpdateSpec.Builder setSizeMiB(Long sizeMiB) {
            this.sizeMiB = sizeMiB;
            return this;
         }

         public MemoryTypes.UpdateSpec.Builder setHotAddEnabled(Boolean hotAddEnabled) {
            this.hotAddEnabled = hotAddEnabled;
            return this;
         }

         public MemoryTypes.UpdateSpec build() {
            MemoryTypes.UpdateSpec result = new MemoryTypes.UpdateSpec();
            result.setSizeMiB(this.sizeMiB);
            result.setHotAddEnabled(this.hotAddEnabled);
            return result;
         }
      }
   }

   public static final class Info implements Serializable, StaticStructure {
      private static final long serialVersionUID = 1L;
      private long sizeMiB;
      private boolean hotAddEnabled;
      private Long hotAddIncrementSizeMiB;
      private Long hotAddLimitMiB;
      protected final StructValue __dynamicStructureFields;

      public Info() {
         this(createEmptyStructValue());
      }

      protected Info(StructValue __dynamicStructureFields) {
         Validate.notNull(__dynamicStructureFields);
         this.__dynamicStructureFields = __dynamicStructureFields;
      }

      public long getSizeMiB() {
         return this.sizeMiB;
      }

      public void setSizeMiB(long sizeMiB) {
         this.sizeMiB = sizeMiB;
      }

      public boolean getHotAddEnabled() {
         return this.hotAddEnabled;
      }

      public void setHotAddEnabled(boolean hotAddEnabled) {
         this.hotAddEnabled = hotAddEnabled;
      }

      public Long getHotAddIncrementSizeMiB() {
         return this.hotAddIncrementSizeMiB;
      }

      public void setHotAddIncrementSizeMiB(Long hotAddIncrementSizeMiB) {
         this.hotAddIncrementSizeMiB = hotAddIncrementSizeMiB;
      }

      public Long getHotAddLimitMiB() {
         return this.hotAddLimitMiB;
      }

      public void setHotAddLimitMiB(Long hotAddLimitMiB) {
         this.hotAddLimitMiB = hotAddLimitMiB;
      }

      public StructType _getType() {
         return MemoryDefinitions.info;
      }

      public StructValue _getDataValue() {
         StructValue dataValue = this.__dynamicStructureFields.copy();
         this._updateDataValue(dataValue);
         return dataValue;
      }

      protected void _updateDataValue(StructValue structValue) {
         structValue.setField("size_MiB", BindingsUtil.toDataValue(this.sizeMiB, this._getType().getField("size_MiB")));
         structValue.setField("hot_add_enabled", BindingsUtil.toDataValue(this.hotAddEnabled, this._getType().getField("hot_add_enabled")));
         structValue.setField("hot_add_increment_size_MiB", BindingsUtil.toDataValue(this.hotAddIncrementSizeMiB, this._getType().getField("hot_add_increment_size_MiB")));
         structValue.setField("hot_add_limit_MiB", BindingsUtil.toDataValue(this.hotAddLimitMiB, this._getType().getField("hot_add_limit_MiB")));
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
         return MemoryDefinitions.info;
      }

      public String _getCanonicalName() {
         return this.__dynamicStructureFields.getName();
      }

      public static String _getCanonicalTypeName() {
         return _getClassType().getName();
      }

      public static MemoryTypes.Info _newInstance(StructValue structValue) {
         return new MemoryTypes.Info(structValue);
      }

      private static StructValue createEmptyStructValue() {
         return new StructValue(MemoryDefinitions.info.getName());
      }

      public static final class Builder {
         private long sizeMiB;
         private boolean hotAddEnabled;
         private Long hotAddIncrementSizeMiB;
         private Long hotAddLimitMiB;

         public Builder(long sizeMiB, boolean hotAddEnabled) {
            this.sizeMiB = sizeMiB;
            this.hotAddEnabled = hotAddEnabled;
         }

         public MemoryTypes.Info.Builder setHotAddIncrementSizeMiB(Long hotAddIncrementSizeMiB) {
            this.hotAddIncrementSizeMiB = hotAddIncrementSizeMiB;
            return this;
         }

         public MemoryTypes.Info.Builder setHotAddLimitMiB(Long hotAddLimitMiB) {
            this.hotAddLimitMiB = hotAddLimitMiB;
            return this;
         }

         public MemoryTypes.Info build() {
            MemoryTypes.Info result = new MemoryTypes.Info();
            result.setSizeMiB(this.sizeMiB);
            result.setHotAddEnabled(this.hotAddEnabled);
            result.setHotAddIncrementSizeMiB(this.hotAddIncrementSizeMiB);
            result.setHotAddLimitMiB(this.hotAddLimitMiB);
            return result;
         }
      }
   }
}
