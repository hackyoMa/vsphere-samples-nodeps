package com.vmware.vcenter.deployment;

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

public final class HistoryMigrationSpec implements Serializable, StaticStructure {
   private static final long serialVersionUID = 1L;
   private HistoryMigrationOption dataSet;
   private Boolean deferImport;
   protected final StructValue __dynamicStructureFields;

   public HistoryMigrationSpec() {
      this(createEmptyStructValue());
   }

   protected HistoryMigrationSpec(StructValue __dynamicStructureFields) {
      Validate.notNull(__dynamicStructureFields);
      this.__dynamicStructureFields = __dynamicStructureFields;
   }

   public HistoryMigrationOption getDataSet() {
      return this.dataSet;
   }

   public void setDataSet(HistoryMigrationOption dataSet) {
      this.dataSet = dataSet;
   }

   public Boolean getDeferImport() {
      return this.deferImport;
   }

   public void setDeferImport(Boolean deferImport) {
      this.deferImport = deferImport;
   }

   public StructType _getType() {
      return StructDefinitions.historyMigrationSpec;
   }

   public StructValue _getDataValue() {
      StructValue dataValue = this.__dynamicStructureFields.copy();
      this._updateDataValue(dataValue);
      return dataValue;
   }

   protected void _updateDataValue(StructValue structValue) {
      structValue.setField("data_set", BindingsUtil.toDataValue(this.dataSet, this._getType().getField("data_set")));
      structValue.setField("defer_import", BindingsUtil.toDataValue(this.deferImport, this._getType().getField("defer_import")));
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
      return StructDefinitions.historyMigrationSpec;
   }

   public String _getCanonicalName() {
      return this.__dynamicStructureFields.getName();
   }

   public static String _getCanonicalTypeName() {
      return _getClassType().getName();
   }

   public static HistoryMigrationSpec _newInstance(StructValue structValue) {
      return new HistoryMigrationSpec(structValue);
   }

   private static StructValue createEmptyStructValue() {
      return new StructValue(StructDefinitions.historyMigrationSpec.getName());
   }

   public static final class Builder {
      private HistoryMigrationOption dataSet;
      private Boolean deferImport;

      public Builder(HistoryMigrationOption dataSet) {
         this.dataSet = dataSet;
      }

      public HistoryMigrationSpec.Builder setDeferImport(Boolean deferImport) {
         this.deferImport = deferImport;
         return this;
      }

      public HistoryMigrationSpec build() {
         HistoryMigrationSpec result = new HistoryMigrationSpec();
         result.setDataSet(this.dataSet);
         result.setDeferImport(this.deferImport);
         return result;
      }
   }
}
