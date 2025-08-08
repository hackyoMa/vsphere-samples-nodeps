package com.vmware.vmc.model;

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

public final class FeatureCapabilities implements Serializable, StaticStructure {
   private static final long serialVersionUID = 1L;
   private Long timestamp;
   private List<FeatureCapability> featureCapabilities;
   protected final StructValue __dynamicStructureFields;

   public FeatureCapabilities() {
      this(createEmptyStructValue());
   }

   protected FeatureCapabilities(StructValue __dynamicStructureFields) {
      Validate.notNull(__dynamicStructureFields);
      this.__dynamicStructureFields = __dynamicStructureFields;
   }

   public Long getTimestamp() {
      return this.timestamp;
   }

   public void setTimestamp(Long timestamp) {
      this.timestamp = timestamp;
   }

   public List<FeatureCapability> getFeatureCapabilities() {
      return this.featureCapabilities;
   }

   public void setFeatureCapabilities(List<FeatureCapability> featureCapabilities) {
      this.featureCapabilities = featureCapabilities;
   }

   public StructType _getType() {
      return StructDefinitions.featureCapabilities;
   }

   public StructValue _getDataValue() {
      StructValue dataValue = this.__dynamicStructureFields.copy();
      this._updateDataValue(dataValue);
      return dataValue;
   }

   protected void _updateDataValue(StructValue structValue) {
      structValue.setField("timestamp", BindingsUtil.toDataValue(this.timestamp, this._getType().getField("timestamp")));
      structValue.setField("featureCapabilities", BindingsUtil.toDataValue(this.featureCapabilities, this._getType().getField("featureCapabilities")));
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
      return StructDefinitions.featureCapabilities;
   }

   public String _getCanonicalName() {
      return this.__dynamicStructureFields.getName();
   }

   public static String _getCanonicalTypeName() {
      return _getClassType().getName();
   }

   public static FeatureCapabilities _newInstance(StructValue structValue) {
      return new FeatureCapabilities(structValue);
   }

   private static StructValue createEmptyStructValue() {
      return new StructValue(StructDefinitions.featureCapabilities.getName());
   }

   public static final class Builder {
      private Long timestamp;
      private List<FeatureCapability> featureCapabilities;

      public FeatureCapabilities.Builder setTimestamp(Long timestamp) {
         this.timestamp = timestamp;
         return this;
      }

      public FeatureCapabilities.Builder setFeatureCapabilities(List<FeatureCapability> featureCapabilities) {
         this.featureCapabilities = featureCapabilities;
         return this;
      }

      public FeatureCapabilities build() {
         FeatureCapabilities result = new FeatureCapabilities();
         result.setTimestamp(this.timestamp);
         result.setFeatureCapabilities(this.featureCapabilities);
         return result;
      }
   }
}
