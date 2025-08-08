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

public final class AwsKeyPair implements Serializable, StaticStructure {
   private static final long serialVersionUID = 1L;
   private String keyName;
   private String keyFingerprint;
   private String keyMaterial;
   protected final StructValue __dynamicStructureFields;

   public AwsKeyPair() {
      this(createEmptyStructValue());
   }

   protected AwsKeyPair(StructValue __dynamicStructureFields) {
      Validate.notNull(__dynamicStructureFields);
      this.__dynamicStructureFields = __dynamicStructureFields;
   }

   public String getKeyName() {
      return this.keyName;
   }

   public void setKeyName(String keyName) {
      this.keyName = keyName;
   }

   public String getKeyFingerprint() {
      return this.keyFingerprint;
   }

   public void setKeyFingerprint(String keyFingerprint) {
      this.keyFingerprint = keyFingerprint;
   }

   public String getKeyMaterial() {
      return this.keyMaterial;
   }

   public void setKeyMaterial(String keyMaterial) {
      this.keyMaterial = keyMaterial;
   }

   public StructType _getType() {
      return StructDefinitions.awsKeyPair;
   }

   public StructValue _getDataValue() {
      StructValue dataValue = this.__dynamicStructureFields.copy();
      this._updateDataValue(dataValue);
      return dataValue;
   }

   protected void _updateDataValue(StructValue structValue) {
      structValue.setField("key_name", BindingsUtil.toDataValue(this.keyName, this._getType().getField("key_name")));
      structValue.setField("key_fingerprint", BindingsUtil.toDataValue(this.keyFingerprint, this._getType().getField("key_fingerprint")));
      structValue.setField("key_material", BindingsUtil.toDataValue(this.keyMaterial, this._getType().getField("key_material")));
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
      return StructDefinitions.awsKeyPair;
   }

   public String _getCanonicalName() {
      return this.__dynamicStructureFields.getName();
   }

   public static String _getCanonicalTypeName() {
      return _getClassType().getName();
   }

   public static AwsKeyPair _newInstance(StructValue structValue) {
      return new AwsKeyPair(structValue);
   }

   private static StructValue createEmptyStructValue() {
      return new StructValue(StructDefinitions.awsKeyPair.getName());
   }

   public static final class Builder {
      private String keyName;
      private String keyFingerprint;
      private String keyMaterial;

      public AwsKeyPair.Builder setKeyName(String keyName) {
         this.keyName = keyName;
         return this;
      }

      public AwsKeyPair.Builder setKeyFingerprint(String keyFingerprint) {
         this.keyFingerprint = keyFingerprint;
         return this;
      }

      public AwsKeyPair.Builder setKeyMaterial(String keyMaterial) {
         this.keyMaterial = keyMaterial;
         return this;
      }

      public AwsKeyPair build() {
         AwsKeyPair result = new AwsKeyPair();
         result.setKeyName(this.keyName);
         result.setKeyFingerprint(this.keyFingerprint);
         result.setKeyMaterial(this.keyMaterial);
         return result;
      }
   }
}
