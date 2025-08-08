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

public final class ExtraConfigParams implements Serializable, StaticStructure {
   private static final long serialVersionUID = 1L;
   private List<ExtraConfig> extraConfigs;
   private List<String> excludeKeys;
   private List<String> includeKeys;
   private String type;
   protected final StructValue __dynamicStructureFields;

   public ExtraConfigParams() {
      this(createEmptyStructValue());
   }

   protected ExtraConfigParams(StructValue __dynamicStructureFields) {
      Validate.notNull(__dynamicStructureFields);
      this.__dynamicStructureFields = __dynamicStructureFields;
   }

   public List<ExtraConfig> getExtraConfigs() {
      return this.extraConfigs;
   }

   public void setExtraConfigs(List<ExtraConfig> extraConfigs) {
      this.extraConfigs = extraConfigs;
   }

   public List<String> getExcludeKeys() {
      return this.excludeKeys;
   }

   public void setExcludeKeys(List<String> excludeKeys) {
      this.excludeKeys = excludeKeys;
   }

   public List<String> getIncludeKeys() {
      return this.includeKeys;
   }

   public void setIncludeKeys(List<String> includeKeys) {
      this.includeKeys = includeKeys;
   }

   public String getType() {
      return this.type;
   }

   public void setType(String type) {
      this.type = type;
   }

   public StructType _getType() {
      return StructDefinitions.extraConfigParams;
   }

   public StructValue _getDataValue() {
      StructValue dataValue = this.__dynamicStructureFields.copy();
      this._updateDataValue(dataValue);
      return dataValue;
   }

   protected void _updateDataValue(StructValue structValue) {
      structValue.setField("extra_configs", BindingsUtil.toDataValue(this.extraConfigs, this._getType().getField("extra_configs")));
      structValue.setField("exclude_keys", BindingsUtil.toDataValue(this.excludeKeys, this._getType().getField("exclude_keys")));
      structValue.setField("include_keys", BindingsUtil.toDataValue(this.includeKeys, this._getType().getField("include_keys")));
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
      return StructDefinitions.extraConfigParams;
   }

   public String _getCanonicalName() {
      return this.__dynamicStructureFields.getName();
   }

   public static String _getCanonicalTypeName() {
      return _getClassType().getName();
   }

   public static ExtraConfigParams _newInstance(StructValue structValue) {
      return new ExtraConfigParams(structValue);
   }

   private static StructValue createEmptyStructValue() {
      return new StructValue(StructDefinitions.extraConfigParams.getName());
   }

   public static final class Builder {
      private List<ExtraConfig> extraConfigs;
      private List<String> excludeKeys;
      private List<String> includeKeys;
      private String type;

      public ExtraConfigParams.Builder setExtraConfigs(List<ExtraConfig> extraConfigs) {
         this.extraConfigs = extraConfigs;
         return this;
      }

      public ExtraConfigParams.Builder setExcludeKeys(List<String> excludeKeys) {
         this.excludeKeys = excludeKeys;
         return this;
      }

      public ExtraConfigParams.Builder setIncludeKeys(List<String> includeKeys) {
         this.includeKeys = includeKeys;
         return this;
      }

      public ExtraConfigParams.Builder setType(String type) {
         this.type = type;
         return this;
      }

      public ExtraConfigParams build() {
         ExtraConfigParams result = new ExtraConfigParams();
         result.setExtraConfigs(this.extraConfigs);
         result.setExcludeKeys(this.excludeKeys);
         result.setIncludeKeys(this.includeKeys);
         result.setType(this.type);
         return result;
      }
   }
}
