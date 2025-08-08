package com.vmware.appliance.recovery.backup;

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

public interface PartsTypes {
   public static final class Part implements Serializable, StaticStructure {
      private static final long serialVersionUID = 1L;
      private String id;
      private PartsTypes.LocalizableMessage name;
      private PartsTypes.LocalizableMessage description;
      private boolean selectedByDefault;
      private boolean optional;
      protected final StructValue __dynamicStructureFields;

      public Part() {
         this(createEmptyStructValue());
      }

      protected Part(StructValue __dynamicStructureFields) {
         Validate.notNull(__dynamicStructureFields);
         this.__dynamicStructureFields = __dynamicStructureFields;
      }

      public String getId() {
         return this.id;
      }

      public void setId(String id) {
         this.id = id;
      }

      public PartsTypes.LocalizableMessage getName() {
         return this.name;
      }

      public void setName(PartsTypes.LocalizableMessage name) {
         this.name = name;
      }

      public PartsTypes.LocalizableMessage getDescription() {
         return this.description;
      }

      public void setDescription(PartsTypes.LocalizableMessage description) {
         this.description = description;
      }

      public boolean getSelectedByDefault() {
         return this.selectedByDefault;
      }

      public void setSelectedByDefault(boolean selectedByDefault) {
         this.selectedByDefault = selectedByDefault;
      }

      public boolean getOptional() {
         return this.optional;
      }

      public void setOptional(boolean optional) {
         this.optional = optional;
      }

      public StructType _getType() {
         return PartsDefinitions.part;
      }

      public StructValue _getDataValue() {
         StructValue dataValue = this.__dynamicStructureFields.copy();
         this._updateDataValue(dataValue);
         return dataValue;
      }

      protected void _updateDataValue(StructValue structValue) {
         structValue.setField("id", BindingsUtil.toDataValue(this.id, this._getType().getField("id")));
         structValue.setField("name", BindingsUtil.toDataValue(this.name, this._getType().getField("name")));
         structValue.setField("description", BindingsUtil.toDataValue(this.description, this._getType().getField("description")));
         structValue.setField("selected_by_default", BindingsUtil.toDataValue(this.selectedByDefault, this._getType().getField("selected_by_default")));
         structValue.setField("optional", BindingsUtil.toDataValue(this.optional, this._getType().getField("optional")));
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
         return PartsDefinitions.part;
      }

      public String _getCanonicalName() {
         return this.__dynamicStructureFields.getName();
      }

      public static String _getCanonicalTypeName() {
         return _getClassType().getName();
      }

      public static PartsTypes.Part _newInstance(StructValue structValue) {
         return new PartsTypes.Part(structValue);
      }

      private static StructValue createEmptyStructValue() {
         return new StructValue(PartsDefinitions.part.getName());
      }

      public static final class Builder {
         private String id;
         private PartsTypes.LocalizableMessage name;
         private PartsTypes.LocalizableMessage description;
         private boolean selectedByDefault;
         private boolean optional;

         public Builder(String id, PartsTypes.LocalizableMessage name, PartsTypes.LocalizableMessage description, boolean selectedByDefault, boolean optional) {
            this.id = id;
            this.name = name;
            this.description = description;
            this.selectedByDefault = selectedByDefault;
            this.optional = optional;
         }

         public PartsTypes.Part build() {
            PartsTypes.Part result = new PartsTypes.Part();
            result.setId(this.id);
            result.setName(this.name);
            result.setDescription(this.description);
            result.setSelectedByDefault(this.selectedByDefault);
            result.setOptional(this.optional);
            return result;
         }
      }
   }

   public static final class LocalizableMessage implements Serializable, StaticStructure {
      private static final long serialVersionUID = 1L;
      private String id;
      private String defaultMessage;
      private List<String> args;
      protected final StructValue __dynamicStructureFields;

      public LocalizableMessage() {
         this(createEmptyStructValue());
      }

      protected LocalizableMessage(StructValue __dynamicStructureFields) {
         Validate.notNull(__dynamicStructureFields);
         this.__dynamicStructureFields = __dynamicStructureFields;
      }

      public String getId() {
         return this.id;
      }

      public void setId(String id) {
         this.id = id;
      }

      public String getDefaultMessage() {
         return this.defaultMessage;
      }

      public void setDefaultMessage(String defaultMessage) {
         this.defaultMessage = defaultMessage;
      }

      public List<String> getArgs() {
         return this.args;
      }

      public void setArgs(List<String> args) {
         this.args = args;
      }

      public StructType _getType() {
         return PartsDefinitions.localizableMessage;
      }

      public StructValue _getDataValue() {
         StructValue dataValue = this.__dynamicStructureFields.copy();
         this._updateDataValue(dataValue);
         return dataValue;
      }

      protected void _updateDataValue(StructValue structValue) {
         structValue.setField("id", BindingsUtil.toDataValue(this.id, this._getType().getField("id")));
         structValue.setField("default_message", BindingsUtil.toDataValue(this.defaultMessage, this._getType().getField("default_message")));
         structValue.setField("args", BindingsUtil.toDataValue(this.args, this._getType().getField("args")));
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
         return PartsDefinitions.localizableMessage;
      }

      public String _getCanonicalName() {
         return this.__dynamicStructureFields.getName();
      }

      public static String _getCanonicalTypeName() {
         return _getClassType().getName();
      }

      public static PartsTypes.LocalizableMessage _newInstance(StructValue structValue) {
         return new PartsTypes.LocalizableMessage(structValue);
      }

      private static StructValue createEmptyStructValue() {
         return new StructValue(PartsDefinitions.localizableMessage.getName());
      }

      public static final class Builder {
         private String id;
         private String defaultMessage;
         private List<String> args;

         public Builder(String id, String defaultMessage, List<String> args) {
            this.id = id;
            this.defaultMessage = defaultMessage;
            this.args = args;
         }

         public PartsTypes.LocalizableMessage build() {
            PartsTypes.LocalizableMessage result = new PartsTypes.LocalizableMessage();
            result.setId(this.id);
            result.setDefaultMessage(this.defaultMessage);
            result.setArgs(this.args);
            return result;
         }
      }
   }
}
