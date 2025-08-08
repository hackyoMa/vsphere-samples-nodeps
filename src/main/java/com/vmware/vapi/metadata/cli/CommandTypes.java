package com.vmware.vapi.metadata.cli;

import com.vmware.vapi.bindings.ApiEnumeration;
import com.vmware.vapi.bindings.StaticStructure;
import com.vmware.vapi.bindings.Structure;
import com.vmware.vapi.bindings.type.StructType;
import com.vmware.vapi.client.exception.BindingsException;
import com.vmware.vapi.data.DataValue;
import com.vmware.vapi.data.StructValue;
import com.vmware.vapi.internal.bindings.BindingsUtil;
import java.io.Serializable;
import java.util.List;
import java.util.Map;
import java.util.Set;
import org.apache.commons.lang.Validate;

public interface CommandTypes {
   public static final class Info implements Serializable, StaticStructure {
      private static final long serialVersionUID = 1L;
      private CommandTypes.Identity identity;
      private String description;
      private String serviceId;
      private String operationId;
      private List<CommandTypes.OptionInfo> options;
      private CommandTypes.FormatterType formatter;
      private List<CommandTypes.OutputInfo> outputFieldList;
      protected final StructValue __dynamicStructureFields;

      public Info() {
         this(createEmptyStructValue());
      }

      protected Info(StructValue __dynamicStructureFields) {
         Validate.notNull(__dynamicStructureFields);
         this.__dynamicStructureFields = __dynamicStructureFields;
      }

      public CommandTypes.Identity getIdentity() {
         return this.identity;
      }

      public void setIdentity(CommandTypes.Identity identity) {
         this.identity = identity;
      }

      public String getDescription() {
         return this.description;
      }

      public void setDescription(String description) {
         this.description = description;
      }

      public String getServiceId() {
         return this.serviceId;
      }

      public void setServiceId(String serviceId) {
         this.serviceId = serviceId;
      }

      public String getOperationId() {
         return this.operationId;
      }

      public void setOperationId(String operationId) {
         this.operationId = operationId;
      }

      public List<CommandTypes.OptionInfo> getOptions() {
         return this.options;
      }

      public void setOptions(List<CommandTypes.OptionInfo> options) {
         this.options = options;
      }

      public CommandTypes.FormatterType getFormatter() {
         return this.formatter;
      }

      public void setFormatter(CommandTypes.FormatterType formatter) {
         this.formatter = formatter;
      }

      public List<CommandTypes.OutputInfo> getOutputFieldList() {
         return this.outputFieldList;
      }

      public void setOutputFieldList(List<CommandTypes.OutputInfo> outputFieldList) {
         this.outputFieldList = outputFieldList;
      }

      public StructType _getType() {
         return CommandDefinitions.info;
      }

      public StructValue _getDataValue() {
         StructValue dataValue = this.__dynamicStructureFields.copy();
         this._updateDataValue(dataValue);
         return dataValue;
      }

      protected void _updateDataValue(StructValue structValue) {
         structValue.setField("identity", BindingsUtil.toDataValue(this.identity, this._getType().getField("identity")));
         structValue.setField("description", BindingsUtil.toDataValue(this.description, this._getType().getField("description")));
         structValue.setField("service_id", BindingsUtil.toDataValue(this.serviceId, this._getType().getField("service_id")));
         structValue.setField("operation_id", BindingsUtil.toDataValue(this.operationId, this._getType().getField("operation_id")));
         structValue.setField("options", BindingsUtil.toDataValue(this.options, this._getType().getField("options")));
         structValue.setField("formatter", BindingsUtil.toDataValue(this.formatter, this._getType().getField("formatter")));
         structValue.setField("output_field_list", BindingsUtil.toDataValue(this.outputFieldList, this._getType().getField("output_field_list")));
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
         return CommandDefinitions.info;
      }

      public String _getCanonicalName() {
         return this.__dynamicStructureFields.getName();
      }

      public static String _getCanonicalTypeName() {
         return _getClassType().getName();
      }

      public static CommandTypes.Info _newInstance(StructValue structValue) {
         return new CommandTypes.Info(structValue);
      }

      private static StructValue createEmptyStructValue() {
         return new StructValue(CommandDefinitions.info.getName());
      }

      public static final class Builder {
         private CommandTypes.Identity identity;
         private String description;
         private String serviceId;
         private String operationId;
         private List<CommandTypes.OptionInfo> options;
         private CommandTypes.FormatterType formatter;
         private List<CommandTypes.OutputInfo> outputFieldList;

         public Builder(CommandTypes.Identity identity, String description, String serviceId, String operationId, List<CommandTypes.OptionInfo> options, List<CommandTypes.OutputInfo> outputFieldList) {
            this.identity = identity;
            this.description = description;
            this.serviceId = serviceId;
            this.operationId = operationId;
            this.options = options;
            this.outputFieldList = outputFieldList;
         }

         public CommandTypes.Info.Builder setFormatter(CommandTypes.FormatterType formatter) {
            this.formatter = formatter;
            return this;
         }

         public CommandTypes.Info build() {
            CommandTypes.Info result = new CommandTypes.Info();
            result.setIdentity(this.identity);
            result.setDescription(this.description);
            result.setServiceId(this.serviceId);
            result.setOperationId(this.operationId);
            result.setOptions(this.options);
            result.setFormatter(this.formatter);
            result.setOutputFieldList(this.outputFieldList);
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
         return CommandDefinitions.identity;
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
         return CommandDefinitions.identity;
      }

      public String _getCanonicalName() {
         return this.__dynamicStructureFields.getName();
      }

      public static String _getCanonicalTypeName() {
         return _getClassType().getName();
      }

      public static CommandTypes.Identity _newInstance(StructValue structValue) {
         return new CommandTypes.Identity(structValue);
      }

      private static StructValue createEmptyStructValue() {
         return new StructValue(CommandDefinitions.identity.getName());
      }

      public static final class Builder {
         private String path;
         private String name;

         public Builder(String path, String name) {
            this.path = path;
            this.name = name;
         }

         public CommandTypes.Identity build() {
            CommandTypes.Identity result = new CommandTypes.Identity();
            result.setPath(this.path);
            result.setName(this.name);
            return result;
         }
      }
   }

   public static final class OptionInfo implements Serializable, StaticStructure {
      private static final long serialVersionUID = 1L;
      private String longOption;
      private String shortOption;
      private String fieldName;
      private String description;
      private String type;
      private CommandTypes.GenericType generic;
      protected final StructValue __dynamicStructureFields;

      public OptionInfo() {
         this(createEmptyStructValue());
      }

      protected OptionInfo(StructValue __dynamicStructureFields) {
         Validate.notNull(__dynamicStructureFields);
         this.__dynamicStructureFields = __dynamicStructureFields;
      }

      public String getLongOption() {
         return this.longOption;
      }

      public void setLongOption(String longOption) {
         this.longOption = longOption;
      }

      public String getShortOption() {
         return this.shortOption;
      }

      public void setShortOption(String shortOption) {
         this.shortOption = shortOption;
      }

      public String getFieldName() {
         return this.fieldName;
      }

      public void setFieldName(String fieldName) {
         this.fieldName = fieldName;
      }

      public String getDescription() {
         return this.description;
      }

      public void setDescription(String description) {
         this.description = description;
      }

      public String getType() {
         return this.type;
      }

      public void setType(String type) {
         this.type = type;
      }

      public CommandTypes.GenericType getGeneric() {
         return this.generic;
      }

      public void setGeneric(CommandTypes.GenericType generic) {
         this.generic = generic;
      }

      public StructType _getType() {
         return CommandDefinitions.optionInfo;
      }

      public StructValue _getDataValue() {
         StructValue dataValue = this.__dynamicStructureFields.copy();
         this._updateDataValue(dataValue);
         return dataValue;
      }

      protected void _updateDataValue(StructValue structValue) {
         structValue.setField("long_option", BindingsUtil.toDataValue(this.longOption, this._getType().getField("long_option")));
         structValue.setField("short_option", BindingsUtil.toDataValue(this.shortOption, this._getType().getField("short_option")));
         structValue.setField("field_name", BindingsUtil.toDataValue(this.fieldName, this._getType().getField("field_name")));
         structValue.setField("description", BindingsUtil.toDataValue(this.description, this._getType().getField("description")));
         structValue.setField("type", BindingsUtil.toDataValue(this.type, this._getType().getField("type")));
         structValue.setField("generic", BindingsUtil.toDataValue(this.generic, this._getType().getField("generic")));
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
         return CommandDefinitions.optionInfo;
      }

      public String _getCanonicalName() {
         return this.__dynamicStructureFields.getName();
      }

      public static String _getCanonicalTypeName() {
         return _getClassType().getName();
      }

      public static CommandTypes.OptionInfo _newInstance(StructValue structValue) {
         return new CommandTypes.OptionInfo(structValue);
      }

      private static StructValue createEmptyStructValue() {
         return new StructValue(CommandDefinitions.optionInfo.getName());
      }

      public static final class Builder {
         private String longOption;
         private String shortOption;
         private String fieldName;
         private String description;
         private String type;
         private CommandTypes.GenericType generic;

         public Builder(String longOption, String fieldName, String description, String type, CommandTypes.GenericType generic) {
            this.longOption = longOption;
            this.fieldName = fieldName;
            this.description = description;
            this.type = type;
            this.generic = generic;
         }

         public CommandTypes.OptionInfo.Builder setShortOption(String shortOption) {
            this.shortOption = shortOption;
            return this;
         }

         public CommandTypes.OptionInfo build() {
            CommandTypes.OptionInfo result = new CommandTypes.OptionInfo();
            result.setLongOption(this.longOption);
            result.setShortOption(this.shortOption);
            result.setFieldName(this.fieldName);
            result.setDescription(this.description);
            result.setType(this.type);
            result.setGeneric(this.generic);
            return result;
         }
      }
   }

   public static final class OutputInfo implements Serializable, StaticStructure {
      private static final long serialVersionUID = 1L;
      private String structureId;
      private List<CommandTypes.OutputFieldInfo> outputFields;
      protected final StructValue __dynamicStructureFields;

      public OutputInfo() {
         this(createEmptyStructValue());
      }

      protected OutputInfo(StructValue __dynamicStructureFields) {
         Validate.notNull(__dynamicStructureFields);
         this.__dynamicStructureFields = __dynamicStructureFields;
      }

      public String getStructureId() {
         return this.structureId;
      }

      public void setStructureId(String structureId) {
         this.structureId = structureId;
      }

      public List<CommandTypes.OutputFieldInfo> getOutputFields() {
         return this.outputFields;
      }

      public void setOutputFields(List<CommandTypes.OutputFieldInfo> outputFields) {
         this.outputFields = outputFields;
      }

      public StructType _getType() {
         return CommandDefinitions.outputInfo;
      }

      public StructValue _getDataValue() {
         StructValue dataValue = this.__dynamicStructureFields.copy();
         this._updateDataValue(dataValue);
         return dataValue;
      }

      protected void _updateDataValue(StructValue structValue) {
         structValue.setField("structure_id", BindingsUtil.toDataValue(this.structureId, this._getType().getField("structure_id")));
         structValue.setField("output_fields", BindingsUtil.toDataValue(this.outputFields, this._getType().getField("output_fields")));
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
         return CommandDefinitions.outputInfo;
      }

      public String _getCanonicalName() {
         return this.__dynamicStructureFields.getName();
      }

      public static String _getCanonicalTypeName() {
         return _getClassType().getName();
      }

      public static CommandTypes.OutputInfo _newInstance(StructValue structValue) {
         return new CommandTypes.OutputInfo(structValue);
      }

      private static StructValue createEmptyStructValue() {
         return new StructValue(CommandDefinitions.outputInfo.getName());
      }

      public static final class Builder {
         private String structureId;
         private List<CommandTypes.OutputFieldInfo> outputFields;

         public Builder(String structureId, List<CommandTypes.OutputFieldInfo> outputFields) {
            this.structureId = structureId;
            this.outputFields = outputFields;
         }

         public CommandTypes.OutputInfo build() {
            CommandTypes.OutputInfo result = new CommandTypes.OutputInfo();
            result.setStructureId(this.structureId);
            result.setOutputFields(this.outputFields);
            return result;
         }
      }
   }

   public static final class OutputFieldInfo implements Serializable, StaticStructure {
      private static final long serialVersionUID = 1L;
      private String fieldName;
      private String displayName;
      protected final StructValue __dynamicStructureFields;

      public OutputFieldInfo() {
         this(createEmptyStructValue());
      }

      protected OutputFieldInfo(StructValue __dynamicStructureFields) {
         Validate.notNull(__dynamicStructureFields);
         this.__dynamicStructureFields = __dynamicStructureFields;
      }

      public String getFieldName() {
         return this.fieldName;
      }

      public void setFieldName(String fieldName) {
         this.fieldName = fieldName;
      }

      public String getDisplayName() {
         return this.displayName;
      }

      public void setDisplayName(String displayName) {
         this.displayName = displayName;
      }

      public StructType _getType() {
         return CommandDefinitions.outputFieldInfo;
      }

      public StructValue _getDataValue() {
         StructValue dataValue = this.__dynamicStructureFields.copy();
         this._updateDataValue(dataValue);
         return dataValue;
      }

      protected void _updateDataValue(StructValue structValue) {
         structValue.setField("field_name", BindingsUtil.toDataValue(this.fieldName, this._getType().getField("field_name")));
         structValue.setField("display_name", BindingsUtil.toDataValue(this.displayName, this._getType().getField("display_name")));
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
         return CommandDefinitions.outputFieldInfo;
      }

      public String _getCanonicalName() {
         return this.__dynamicStructureFields.getName();
      }

      public static String _getCanonicalTypeName() {
         return _getClassType().getName();
      }

      public static CommandTypes.OutputFieldInfo _newInstance(StructValue structValue) {
         return new CommandTypes.OutputFieldInfo(structValue);
      }

      private static StructValue createEmptyStructValue() {
         return new StructValue(CommandDefinitions.outputFieldInfo.getName());
      }

      public static final class Builder {
         private String fieldName;
         private String displayName;

         public Builder(String fieldName, String displayName) {
            this.fieldName = fieldName;
            this.displayName = displayName;
         }

         public CommandTypes.OutputFieldInfo build() {
            CommandTypes.OutputFieldInfo result = new CommandTypes.OutputFieldInfo();
            result.setFieldName(this.fieldName);
            result.setDisplayName(this.displayName);
            return result;
         }
      }
   }

   public static final class GenericType extends ApiEnumeration<CommandTypes.GenericType> {
      public static final CommandTypes.GenericType NONE = new CommandTypes.GenericType("NONE");
      public static final CommandTypes.GenericType OPTIONAL = new CommandTypes.GenericType("OPTIONAL");
      public static final CommandTypes.GenericType LIST = new CommandTypes.GenericType("LIST");
      public static final CommandTypes.GenericType OPTIONAL_LIST = new CommandTypes.GenericType("OPTIONAL_LIST");
      public static final CommandTypes.GenericType LIST_OPTIONAL = new CommandTypes.GenericType("LIST_OPTIONAL");
      private static final long serialVersionUID = 1L;
      private static final CommandTypes.GenericType[] $VALUES;
      private static final Map<String, CommandTypes.GenericType> $NAME_TO_VALUE_MAP;

      private GenericType() {
         super(CommandTypes.GenericType.Values._UNKNOWN.name());
      }

      private GenericType(String name) {
         super(name);
      }

      public static CommandTypes.GenericType[] values() {
         return (CommandTypes.GenericType[])$VALUES.clone();
      }

      public static CommandTypes.GenericType valueOf(String name) {
         if (name == null) {
            throw new NullPointerException();
         } else {
            CommandTypes.GenericType predefined = (CommandTypes.GenericType)$NAME_TO_VALUE_MAP.get(name);
            return predefined != null ? predefined : new CommandTypes.GenericType(name);
         }
      }

      public boolean isUnknown() {
         return this.getEnumValue() == CommandTypes.GenericType.Values._UNKNOWN;
      }

      public CommandTypes.GenericType.Values getEnumValue() {
         try {
            return CommandTypes.GenericType.Values.valueOf(this.name());
         } catch (IllegalArgumentException var2) {
            return CommandTypes.GenericType.Values._UNKNOWN;
         }
      }

      private Object readResolve() {
         return valueOf(this.name());
      }

      static {
         $VALUES = new CommandTypes.GenericType[]{NONE, OPTIONAL, LIST, OPTIONAL_LIST, LIST_OPTIONAL};
         $NAME_TO_VALUE_MAP = ApiEnumeration.buildNameMap($VALUES);
      }

      public static enum Values {
         NONE,
         OPTIONAL,
         LIST,
         OPTIONAL_LIST,
         LIST_OPTIONAL,
         _UNKNOWN;
      }
   }

   public static final class FormatterType extends ApiEnumeration<CommandTypes.FormatterType> {
      public static final CommandTypes.FormatterType SIMPLE = new CommandTypes.FormatterType("SIMPLE");
      public static final CommandTypes.FormatterType TABLE = new CommandTypes.FormatterType("TABLE");
      public static final CommandTypes.FormatterType JSON = new CommandTypes.FormatterType("JSON");
      public static final CommandTypes.FormatterType XML = new CommandTypes.FormatterType("XML");
      public static final CommandTypes.FormatterType CSV = new CommandTypes.FormatterType("CSV");
      public static final CommandTypes.FormatterType HTML = new CommandTypes.FormatterType("HTML");
      private static final long serialVersionUID = 1L;
      private static final CommandTypes.FormatterType[] $VALUES;
      private static final Map<String, CommandTypes.FormatterType> $NAME_TO_VALUE_MAP;

      private FormatterType() {
         super(CommandTypes.FormatterType.Values._UNKNOWN.name());
      }

      private FormatterType(String name) {
         super(name);
      }

      public static CommandTypes.FormatterType[] values() {
         return (CommandTypes.FormatterType[])$VALUES.clone();
      }

      public static CommandTypes.FormatterType valueOf(String name) {
         if (name == null) {
            throw new NullPointerException();
         } else {
            CommandTypes.FormatterType predefined = (CommandTypes.FormatterType)$NAME_TO_VALUE_MAP.get(name);
            return predefined != null ? predefined : new CommandTypes.FormatterType(name);
         }
      }

      public boolean isUnknown() {
         return this.getEnumValue() == CommandTypes.FormatterType.Values._UNKNOWN;
      }

      public CommandTypes.FormatterType.Values getEnumValue() {
         try {
            return CommandTypes.FormatterType.Values.valueOf(this.name());
         } catch (IllegalArgumentException var2) {
            return CommandTypes.FormatterType.Values._UNKNOWN;
         }
      }

      private Object readResolve() {
         return valueOf(this.name());
      }

      static {
         $VALUES = new CommandTypes.FormatterType[]{SIMPLE, TABLE, JSON, XML, CSV, HTML};
         $NAME_TO_VALUE_MAP = ApiEnumeration.buildNameMap($VALUES);
      }

      public static enum Values {
         SIMPLE,
         TABLE,
         JSON,
         XML,
         CSV,
         HTML,
         _UNKNOWN;
      }
   }
}
