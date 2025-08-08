package com.vmware.vcenter.ovf;

import com.vmware.vapi.bindings.ApiEnumeration;
import com.vmware.vapi.bindings.StaticStructure;
import com.vmware.vapi.bindings.Structure;
import com.vmware.vapi.bindings.type.StructType;
import com.vmware.vapi.client.exception.BindingsException;
import com.vmware.vapi.data.DataValue;
import com.vmware.vapi.data.StructValue;
import com.vmware.vapi.internal.bindings.BindingsUtil;
import com.vmware.vapi.std.LocalizableMessage;
import java.io.Serializable;
import java.util.Map;
import java.util.Set;
import org.apache.commons.lang.Validate;

public final class ParseIssue implements Serializable, StaticStructure {
   private static final long serialVersionUID = 1L;
   private ParseIssue.Category category;
   private String file;
   private long lineNumber;
   private long columnNumber;
   private LocalizableMessage message;
   protected final StructValue __dynamicStructureFields;

   public ParseIssue() {
      this(createEmptyStructValue());
   }

   protected ParseIssue(StructValue __dynamicStructureFields) {
      Validate.notNull(__dynamicStructureFields);
      this.__dynamicStructureFields = __dynamicStructureFields;
   }

   public ParseIssue.Category getCategory() {
      return this.category;
   }

   public void setCategory(ParseIssue.Category category) {
      this.category = category;
   }

   public String getFile() {
      return this.file;
   }

   public void setFile(String file) {
      this.file = file;
   }

   public long getLineNumber() {
      return this.lineNumber;
   }

   public void setLineNumber(long lineNumber) {
      this.lineNumber = lineNumber;
   }

   public long getColumnNumber() {
      return this.columnNumber;
   }

   public void setColumnNumber(long columnNumber) {
      this.columnNumber = columnNumber;
   }

   public LocalizableMessage getMessage() {
      return this.message;
   }

   public void setMessage(LocalizableMessage message) {
      this.message = message;
   }

   public StructType _getType() {
      return StructDefinitions.parseIssue;
   }

   public StructValue _getDataValue() {
      StructValue dataValue = this.__dynamicStructureFields.copy();
      this._updateDataValue(dataValue);
      return dataValue;
   }

   protected void _updateDataValue(StructValue structValue) {
      structValue.setField("category", BindingsUtil.toDataValue(this.category, this._getType().getField("category")));
      structValue.setField("file", BindingsUtil.toDataValue(this.file, this._getType().getField("file")));
      structValue.setField("line_number", BindingsUtil.toDataValue(this.lineNumber, this._getType().getField("line_number")));
      structValue.setField("column_number", BindingsUtil.toDataValue(this.columnNumber, this._getType().getField("column_number")));
      structValue.setField("message", BindingsUtil.toDataValue(this.message, this._getType().getField("message")));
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
      return StructDefinitions.parseIssue;
   }

   public String _getCanonicalName() {
      return this.__dynamicStructureFields.getName();
   }

   public static String _getCanonicalTypeName() {
      return _getClassType().getName();
   }

   public static ParseIssue _newInstance(StructValue structValue) {
      return new ParseIssue(structValue);
   }

   private static StructValue createEmptyStructValue() {
      return new StructValue(StructDefinitions.parseIssue.getName());
   }

   public static final class Builder {
      private ParseIssue.Category category;
      private String file;
      private long lineNumber;
      private long columnNumber;
      private LocalizableMessage message;

      public Builder(ParseIssue.Category category, String file, long lineNumber, long columnNumber, LocalizableMessage message) {
         this.category = category;
         this.file = file;
         this.lineNumber = lineNumber;
         this.columnNumber = columnNumber;
         this.message = message;
      }

      public ParseIssue build() {
         ParseIssue result = new ParseIssue();
         result.setCategory(this.category);
         result.setFile(this.file);
         result.setLineNumber(this.lineNumber);
         result.setColumnNumber(this.columnNumber);
         result.setMessage(this.message);
         return result;
      }
   }

   public static final class Category extends ApiEnumeration<ParseIssue.Category> {
      public static final ParseIssue.Category VALUE_ILLEGAL = new ParseIssue.Category("VALUE_ILLEGAL");
      public static final ParseIssue.Category ATTRIBUTE_REQUIRED = new ParseIssue.Category("ATTRIBUTE_REQUIRED");
      public static final ParseIssue.Category ATTRIBUTE_ILLEGAL = new ParseIssue.Category("ATTRIBUTE_ILLEGAL");
      public static final ParseIssue.Category ELEMENT_REQUIRED = new ParseIssue.Category("ELEMENT_REQUIRED");
      public static final ParseIssue.Category ELEMENT_ILLEGAL = new ParseIssue.Category("ELEMENT_ILLEGAL");
      public static final ParseIssue.Category ELEMENT_UNKNOWN = new ParseIssue.Category("ELEMENT_UNKNOWN");
      public static final ParseIssue.Category SECTION_UNKNOWN = new ParseIssue.Category("SECTION_UNKNOWN");
      public static final ParseIssue.Category SECTION_RESTRICTION = new ParseIssue.Category("SECTION_RESTRICTION");
      public static final ParseIssue.Category PARSE_ERROR = new ParseIssue.Category("PARSE_ERROR");
      public static final ParseIssue.Category GENERATE_ERROR = new ParseIssue.Category("GENERATE_ERROR");
      public static final ParseIssue.Category VALIDATION_ERROR = new ParseIssue.Category("VALIDATION_ERROR");
      public static final ParseIssue.Category EXPORT_ERROR = new ParseIssue.Category("EXPORT_ERROR");
      public static final ParseIssue.Category INTERNAL_ERROR = new ParseIssue.Category("INTERNAL_ERROR");
      private static final long serialVersionUID = 1L;
      private static final ParseIssue.Category[] $VALUES;
      private static final Map<String, ParseIssue.Category> $NAME_TO_VALUE_MAP;

      private Category() {
         super(ParseIssue.Category.Values._UNKNOWN.name());
      }

      private Category(String name) {
         super(name);
      }

      public static ParseIssue.Category[] values() {
         return (ParseIssue.Category[])$VALUES.clone();
      }

      public static ParseIssue.Category valueOf(String name) {
         if (name == null) {
            throw new NullPointerException();
         } else {
            ParseIssue.Category predefined = (ParseIssue.Category)$NAME_TO_VALUE_MAP.get(name);
            return predefined != null ? predefined : new ParseIssue.Category(name);
         }
      }

      public boolean isUnknown() {
         return this.getEnumValue() == ParseIssue.Category.Values._UNKNOWN;
      }

      public ParseIssue.Category.Values getEnumValue() {
         try {
            return ParseIssue.Category.Values.valueOf(this.name());
         } catch (IllegalArgumentException var2) {
            return ParseIssue.Category.Values._UNKNOWN;
         }
      }

      private Object readResolve() {
         return valueOf(this.name());
      }

      static {
         $VALUES = new ParseIssue.Category[]{VALUE_ILLEGAL, ATTRIBUTE_REQUIRED, ATTRIBUTE_ILLEGAL, ELEMENT_REQUIRED, ELEMENT_ILLEGAL, ELEMENT_UNKNOWN, SECTION_UNKNOWN, SECTION_RESTRICTION, PARSE_ERROR, GENERATE_ERROR, VALIDATION_ERROR, EXPORT_ERROR, INTERNAL_ERROR};
         $NAME_TO_VALUE_MAP = ApiEnumeration.buildNameMap($VALUES);
      }

      public static enum Values {
         VALUE_ILLEGAL,
         ATTRIBUTE_REQUIRED,
         ATTRIBUTE_ILLEGAL,
         ELEMENT_REQUIRED,
         ELEMENT_ILLEGAL,
         ELEMENT_UNKNOWN,
         SECTION_UNKNOWN,
         SECTION_RESTRICTION,
         PARSE_ERROR,
         GENERATE_ERROR,
         VALIDATION_ERROR,
         EXPORT_ERROR,
         INTERNAL_ERROR,
         _UNKNOWN;
      }
   }
}
