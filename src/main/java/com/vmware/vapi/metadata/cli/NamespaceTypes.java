package com.vmware.vapi.metadata.cli;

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

public interface NamespaceTypes {
   public static final class Info implements Serializable, StaticStructure {
      private static final long serialVersionUID = 1L;
      private NamespaceTypes.Identity identity;
      private String description;
      private List<NamespaceTypes.Identity> children;
      protected final StructValue __dynamicStructureFields;

      public Info() {
         this(createEmptyStructValue());
      }

      protected Info(StructValue __dynamicStructureFields) {
         Validate.notNull(__dynamicStructureFields);
         this.__dynamicStructureFields = __dynamicStructureFields;
      }

      public NamespaceTypes.Identity getIdentity() {
         return this.identity;
      }

      public void setIdentity(NamespaceTypes.Identity identity) {
         this.identity = identity;
      }

      public String getDescription() {
         return this.description;
      }

      public void setDescription(String description) {
         this.description = description;
      }

      public List<NamespaceTypes.Identity> getChildren() {
         return this.children;
      }

      public void setChildren(List<NamespaceTypes.Identity> children) {
         this.children = children;
      }

      public StructType _getType() {
         return NamespaceDefinitions.info;
      }

      public StructValue _getDataValue() {
         StructValue dataValue = this.__dynamicStructureFields.copy();
         this._updateDataValue(dataValue);
         return dataValue;
      }

      protected void _updateDataValue(StructValue structValue) {
         structValue.setField("identity", BindingsUtil.toDataValue(this.identity, this._getType().getField("identity")));
         structValue.setField("description", BindingsUtil.toDataValue(this.description, this._getType().getField("description")));
         structValue.setField("children", BindingsUtil.toDataValue(this.children, this._getType().getField("children")));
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
         return NamespaceDefinitions.info;
      }

      public String _getCanonicalName() {
         return this.__dynamicStructureFields.getName();
      }

      public static String _getCanonicalTypeName() {
         return _getClassType().getName();
      }

      public static NamespaceTypes.Info _newInstance(StructValue structValue) {
         return new NamespaceTypes.Info(structValue);
      }

      private static StructValue createEmptyStructValue() {
         return new StructValue(NamespaceDefinitions.info.getName());
      }

      public static final class Builder {
         private NamespaceTypes.Identity identity;
         private String description;
         private List<NamespaceTypes.Identity> children;

         public Builder(NamespaceTypes.Identity identity, String description, List<NamespaceTypes.Identity> children) {
            this.identity = identity;
            this.description = description;
            this.children = children;
         }

         public NamespaceTypes.Info build() {
            NamespaceTypes.Info result = new NamespaceTypes.Info();
            result.setIdentity(this.identity);
            result.setDescription(this.description);
            result.setChildren(this.children);
            return result;
         }
      }
   }

   public static final class Identity implements Serializable, StaticStructure {
      private static final long serialVersionUID = 1L;
      private String path;
      private String name;
      protected final StructValue __dynamicStructureFields;

      public Identity() {
         this(createEmptyStructValue());
      }

      protected Identity(StructValue __dynamicStructureFields) {
         Validate.notNull(__dynamicStructureFields);
         this.__dynamicStructureFields = __dynamicStructureFields;
      }

      public String getPath() {
         return this.path;
      }

      public void setPath(String path) {
         this.path = path;
      }

      public String getName() {
         return this.name;
      }

      public void setName(String name) {
         this.name = name;
      }

      public StructType _getType() {
         return NamespaceDefinitions.identity;
      }

      public StructValue _getDataValue() {
         StructValue dataValue = this.__dynamicStructureFields.copy();
         this._updateDataValue(dataValue);
         return dataValue;
      }

      protected void _updateDataValue(StructValue structValue) {
         structValue.setField("path", BindingsUtil.toDataValue(this.path, this._getType().getField("path")));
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
         return NamespaceDefinitions.identity;
      }

      public String _getCanonicalName() {
         return this.__dynamicStructureFields.getName();
      }

      public static String _getCanonicalTypeName() {
         return _getClassType().getName();
      }

      public static NamespaceTypes.Identity _newInstance(StructValue structValue) {
         return new NamespaceTypes.Identity(structValue);
      }

      private static StructValue createEmptyStructValue() {
         return new StructValue(NamespaceDefinitions.identity.getName());
      }

      public static final class Builder {
         private String path;
         private String name;

         public Builder(String path, String name) {
            this.path = path;
            this.name = name;
         }

         public NamespaceTypes.Identity build() {
            NamespaceTypes.Identity result = new NamespaceTypes.Identity();
            result.setPath(this.path);
            result.setName(this.name);
            return result;
         }
      }
   }
}
