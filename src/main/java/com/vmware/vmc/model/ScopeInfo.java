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

public final class ScopeInfo implements Serializable, StaticStructure {
   private static final long serialVersionUID = 1L;
   private String objectTypeName;
   private String id;
   private String name;
   protected final StructValue __dynamicStructureFields;

   public ScopeInfo() {
      this(createEmptyStructValue());
   }

   protected ScopeInfo(StructValue __dynamicStructureFields) {
      Validate.notNull(__dynamicStructureFields);
      this.__dynamicStructureFields = __dynamicStructureFields;
   }

   public String getObjectTypeName() {
      return this.objectTypeName;
   }

   public void setObjectTypeName(String objectTypeName) {
      this.objectTypeName = objectTypeName;
   }

   public String getId() {
      return this.id;
   }

   public void setId(String id) {
      this.id = id;
   }

   public String getName() {
      return this.name;
   }

   public void setName(String name) {
      this.name = name;
   }

   public StructType _getType() {
      return StructDefinitions.scopeInfo;
   }

   public StructValue _getDataValue() {
      StructValue dataValue = this.__dynamicStructureFields.copy();
      this._updateDataValue(dataValue);
      return dataValue;
   }

   protected void _updateDataValue(StructValue structValue) {
      structValue.setField("objectTypeName", BindingsUtil.toDataValue(this.objectTypeName, this._getType().getField("objectTypeName")));
      structValue.setField("id", BindingsUtil.toDataValue(this.id, this._getType().getField("id")));
      structValue.setField("name", BindingsUtil.toDataValue(this.name, this._getType().getField("name")));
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
      return StructDefinitions.scopeInfo;
   }

   public String _getCanonicalName() {
      return this.__dynamicStructureFields.getName();
   }

   public static String _getCanonicalTypeName() {
      return _getClassType().getName();
   }

   public static ScopeInfo _newInstance(StructValue structValue) {
      return new ScopeInfo(structValue);
   }

   private static StructValue createEmptyStructValue() {
      return new StructValue(StructDefinitions.scopeInfo.getName());
   }

   public static final class Builder {
      private String objectTypeName;
      private String id;
      private String name;

      public ScopeInfo.Builder setObjectTypeName(String objectTypeName) {
         this.objectTypeName = objectTypeName;
         return this;
      }

      public ScopeInfo.Builder setId(String id) {
         this.id = id;
         return this;
      }

      public ScopeInfo.Builder setName(String name) {
         this.name = name;
         return this;
      }

      public ScopeInfo build() {
         ScopeInfo result = new ScopeInfo();
         result.setObjectTypeName(this.objectTypeName);
         result.setId(this.id);
         result.setName(this.name);
         return result;
      }
   }
}
