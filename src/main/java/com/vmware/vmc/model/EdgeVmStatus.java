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

public final class EdgeVmStatus implements Serializable, StaticStructure {
   private static final long serialVersionUID = 1L;
   private Long index;
   private String haState;
   private String name;
   private String id;
   private String edgeVMStatus;
   private Long preRulesGenerationNumber;
   protected final StructValue __dynamicStructureFields;

   public EdgeVmStatus() {
      this(createEmptyStructValue());
   }

   protected EdgeVmStatus(StructValue __dynamicStructureFields) {
      Validate.notNull(__dynamicStructureFields);
      this.__dynamicStructureFields = __dynamicStructureFields;
   }

   public Long getIndex() {
      return this.index;
   }

   public void setIndex(Long index) {
      this.index = index;
   }

   public String getHaState() {
      return this.haState;
   }

   public void setHaState(String haState) {
      this.haState = haState;
   }

   public String getName() {
      return this.name;
   }

   public void setName(String name) {
      this.name = name;
   }

   public String getId() {
      return this.id;
   }

   public void setId(String id) {
      this.id = id;
   }

   public String getEdgeVMStatus() {
      return this.edgeVMStatus;
   }

   public void setEdgeVMStatus(String edgeVMStatus) {
      this.edgeVMStatus = edgeVMStatus;
   }

   public Long getPreRulesGenerationNumber() {
      return this.preRulesGenerationNumber;
   }

   public void setPreRulesGenerationNumber(Long preRulesGenerationNumber) {
      this.preRulesGenerationNumber = preRulesGenerationNumber;
   }

   public StructType _getType() {
      return StructDefinitions.edgeVmStatus;
   }

   public StructValue _getDataValue() {
      StructValue dataValue = this.__dynamicStructureFields.copy();
      this._updateDataValue(dataValue);
      return dataValue;
   }

   protected void _updateDataValue(StructValue structValue) {
      structValue.setField("index", BindingsUtil.toDataValue(this.index, this._getType().getField("index")));
      structValue.setField("haState", BindingsUtil.toDataValue(this.haState, this._getType().getField("haState")));
      structValue.setField("name", BindingsUtil.toDataValue(this.name, this._getType().getField("name")));
      structValue.setField("id", BindingsUtil.toDataValue(this.id, this._getType().getField("id")));
      structValue.setField("edgeVMStatus", BindingsUtil.toDataValue(this.edgeVMStatus, this._getType().getField("edgeVMStatus")));
      structValue.setField("preRulesGenerationNumber", BindingsUtil.toDataValue(this.preRulesGenerationNumber, this._getType().getField("preRulesGenerationNumber")));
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
      return StructDefinitions.edgeVmStatus;
   }

   public String _getCanonicalName() {
      return this.__dynamicStructureFields.getName();
   }

   public static String _getCanonicalTypeName() {
      return _getClassType().getName();
   }

   public static EdgeVmStatus _newInstance(StructValue structValue) {
      return new EdgeVmStatus(structValue);
   }

   private static StructValue createEmptyStructValue() {
      return new StructValue(StructDefinitions.edgeVmStatus.getName());
   }

   public static final class Builder {
      private Long index;
      private String haState;
      private String name;
      private String id;
      private String edgeVMStatus;
      private Long preRulesGenerationNumber;

      public EdgeVmStatus.Builder setIndex(Long index) {
         this.index = index;
         return this;
      }

      public EdgeVmStatus.Builder setHaState(String haState) {
         this.haState = haState;
         return this;
      }

      public EdgeVmStatus.Builder setName(String name) {
         this.name = name;
         return this;
      }

      public EdgeVmStatus.Builder setId(String id) {
         this.id = id;
         return this;
      }

      public EdgeVmStatus.Builder setEdgeVMStatus(String edgeVMStatus) {
         this.edgeVMStatus = edgeVMStatus;
         return this;
      }

      public EdgeVmStatus.Builder setPreRulesGenerationNumber(Long preRulesGenerationNumber) {
         this.preRulesGenerationNumber = preRulesGenerationNumber;
         return this;
      }

      public EdgeVmStatus build() {
         EdgeVmStatus result = new EdgeVmStatus();
         result.setIndex(this.index);
         result.setHaState(this.haState);
         result.setName(this.name);
         result.setId(this.id);
         result.setEdgeVMStatus(this.edgeVMStatus);
         result.setPreRulesGenerationNumber(this.preRulesGenerationNumber);
         return result;
      }
   }
}
