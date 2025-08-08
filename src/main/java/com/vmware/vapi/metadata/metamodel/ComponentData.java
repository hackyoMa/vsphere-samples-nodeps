package com.vmware.vapi.metadata.metamodel;

import com.vmware.vapi.bindings.StaticStructure;
import com.vmware.vapi.bindings.type.StructType;
import com.vmware.vapi.client.exception.BindingsException;
import com.vmware.vapi.data.DataValue;
import com.vmware.vapi.data.StructValue;
import com.vmware.vapi.internal.bindings.BindingsUtil;
import java.io.Serializable;
import java.util.Set;
import org.apache.commons.lang.Validate;

public final class ComponentData implements Serializable, StaticStructure {
   private static final long serialVersionUID = 1L;
   private ComponentInfo info;
   private String fingerprint;
   protected final StructValue __dynamicStructureFields;

   public ComponentData() {
      this(createEmptyStructValue());
   }

   protected ComponentData(StructValue __dynamicStructureFields) {
      Validate.notNull(__dynamicStructureFields);
      this.__dynamicStructureFields = __dynamicStructureFields;
   }

   public ComponentInfo getInfo() {
      return this.info;
   }

   public void setInfo(ComponentInfo info) {
      this.info = info;
   }

   public String getFingerprint() {
      return this.fingerprint;
   }

   public void setFingerprint(String fingerprint) {
      this.fingerprint = fingerprint;
   }

   public StructType _getType() {
      return StructDefinitions.componentData;
   }

   public StructValue _getDataValue() {
      StructValue dataValue = this.__dynamicStructureFields.copy();
      this._updateDataValue(dataValue);
      return dataValue;
   }

   protected void _updateDataValue(StructValue structValue) {
      structValue.setField("info", BindingsUtil.toDataValue(this.info, this._getType().getField("info")));
      structValue.setField("fingerprint", BindingsUtil.toDataValue(this.fingerprint, this._getType().getField("fingerprint")));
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

   public boolean _hasTypeNameOf(Class<? extends com.vmware.vapi.bindings.Structure> clazz) {
      return BindingsUtil.hasTypeNameOf(this.__dynamicStructureFields, clazz);
   }

   public <T extends com.vmware.vapi.bindings.Structure> T _convertTo(Class<T> clazz) {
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
      return StructDefinitions.componentData;
   }

   public String _getCanonicalName() {
      return this.__dynamicStructureFields.getName();
   }

   public static String _getCanonicalTypeName() {
      return _getClassType().getName();
   }

   public static ComponentData _newInstance(StructValue structValue) {
      return new ComponentData(structValue);
   }

   private static StructValue createEmptyStructValue() {
      return new StructValue(StructDefinitions.componentData.getName());
   }

   public static final class Builder {
      private ComponentInfo info;
      private String fingerprint;

      public Builder(ComponentInfo info, String fingerprint) {
         this.info = info;
         this.fingerprint = fingerprint;
      }

      public ComponentData build() {
         ComponentData result = new ComponentData();
         result.setInfo(this.info);
         result.setFingerprint(this.fingerprint);
         return result;
      }
   }
}
