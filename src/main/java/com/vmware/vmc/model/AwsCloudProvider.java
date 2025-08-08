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

public final class AwsCloudProvider implements Serializable, StaticStructure {
   private static final long serialVersionUID = 1L;
   public static final String _TYPE_IDENTIFIER = "AWS";
   private List<String> regions;
   private String provider;
   protected final StructValue __dynamicStructureFields;

   public AwsCloudProvider() {
      this(createEmptyStructValue());
   }

   protected AwsCloudProvider(StructValue __dynamicStructureFields) {
      this.provider = "AWS";
      Validate.notNull(__dynamicStructureFields);
      this.__dynamicStructureFields = __dynamicStructureFields;
   }

   public List<String> getRegions() {
      return this.regions;
   }

   public void setRegions(List<String> regions) {
      this.regions = regions;
   }

   public String getProvider() {
      return this.provider;
   }

   public void setProvider(String provider) {
      this.provider = provider;
   }

   public StructType _getType() {
      return StructDefinitions.awsCloudProvider;
   }

   public StructValue _getDataValue() {
      StructValue dataValue = this.__dynamicStructureFields.copy();
      this._updateDataValue(dataValue);
      return dataValue;
   }

   protected void _updateDataValue(StructValue structValue) {
      structValue.setField("regions", BindingsUtil.toDataValue(this.regions, this._getType().getField("regions")));
      structValue.setField("provider", BindingsUtil.toDataValue(this.provider, this._getType().getField("provider")));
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
      return StructDefinitions.awsCloudProvider;
   }

   public String _getCanonicalName() {
      return this.__dynamicStructureFields.getName();
   }

   public static String _getCanonicalTypeName() {
      return _getClassType().getName();
   }

   public static AwsCloudProvider _newInstance(StructValue structValue) {
      return new AwsCloudProvider(structValue);
   }

   private static StructValue createEmptyStructValue() {
      return new StructValue(StructDefinitions.awsCloudProvider.getName());
   }

   public static final class Builder {
      private List<String> regions;
      private String provider;

      public Builder(String provider) {
         this.provider = provider;
      }

      public AwsCloudProvider.Builder setRegions(List<String> regions) {
         this.regions = regions;
         return this;
      }

      public AwsCloudProvider build() {
         AwsCloudProvider result = new AwsCloudProvider();
         result.setRegions(this.regions);
         result.setProvider(this.provider);
         return result;
      }
   }
}
