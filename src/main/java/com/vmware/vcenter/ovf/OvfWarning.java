package com.vmware.vcenter.ovf;

import com.vmware.vapi.bindings.StaticStructure;
import com.vmware.vapi.bindings.Structure;
import com.vmware.vapi.bindings.type.StructType;
import com.vmware.vapi.client.exception.BindingsException;
import com.vmware.vapi.data.DataValue;
import com.vmware.vapi.data.StructValue;
import com.vmware.vapi.internal.bindings.BindingsUtil;
import com.vmware.vapi.std.LocalizableMessage;
import java.io.Serializable;
import java.util.List;
import java.util.Set;
import org.apache.commons.lang.Validate;

public final class OvfWarning implements Serializable, StaticStructure {
   private static final long serialVersionUID = 1L;
   private OvfMessage.Category category;
   private List<ParseIssue> issues;
   private String name;
   private String value;
   private LocalizableMessage message;
   private Structure error;
   protected final StructValue __dynamicStructureFields;

   public OvfWarning() {
      this(createEmptyStructValue());
   }

   protected OvfWarning(StructValue __dynamicStructureFields) {
      Validate.notNull(__dynamicStructureFields);
      this.__dynamicStructureFields = __dynamicStructureFields;
   }

   public OvfMessage.Category getCategory() {
      return this.category;
   }

   public void setCategory(OvfMessage.Category category) {
      this.category = category;
   }

   public List<ParseIssue> getIssues() {
      return this.issues;
   }

   public void setIssues(List<ParseIssue> issues) {
      this.issues = issues;
   }

   public String getName() {
      return this.name;
   }

   public void setName(String name) {
      this.name = name;
   }

   public String getValue() {
      return this.value;
   }

   public void setValue(String value) {
      this.value = value;
   }

   public LocalizableMessage getMessage() {
      return this.message;
   }

   public void setMessage(LocalizableMessage message) {
      this.message = message;
   }

   public Structure getError() {
      return this.error;
   }

   public void setError(Structure error) {
      this.error = error;
   }

   public StructType _getType() {
      return StructDefinitions.ovfWarning;
   }

   public StructValue _getDataValue() {
      StructValue dataValue = this.__dynamicStructureFields.copy();
      this._updateDataValue(dataValue);
      return dataValue;
   }

   protected void _updateDataValue(StructValue structValue) {
      structValue.setField("category", BindingsUtil.toDataValue(this.category, this._getType().getField("category")));
      structValue.setField("issues", BindingsUtil.toDataValue(this.issues, this._getType().getField("issues")));
      structValue.setField("name", BindingsUtil.toDataValue(this.name, this._getType().getField("name")));
      structValue.setField("value", BindingsUtil.toDataValue(this.value, this._getType().getField("value")));
      structValue.setField("message", BindingsUtil.toDataValue(this.message, this._getType().getField("message")));
      structValue.setField("error", BindingsUtil.toDataValue(this.error, this._getType().getField("error")));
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
      return StructDefinitions.ovfWarning;
   }

   public String _getCanonicalName() {
      return this.__dynamicStructureFields.getName();
   }

   public static String _getCanonicalTypeName() {
      return _getClassType().getName();
   }

   public static OvfWarning _newInstance(StructValue structValue) {
      return new OvfWarning(structValue);
   }

   private static StructValue createEmptyStructValue() {
      return new StructValue(StructDefinitions.ovfWarning.getName());
   }

   public static final class Builder {
      private OvfMessage.Category category;
      private List<ParseIssue> issues;
      private String name;
      private String value;
      private LocalizableMessage message;
      private Structure error;

      public Builder(OvfMessage.Category category) {
         this.category = category;
      }

      public OvfWarning.Builder setIssues(List<ParseIssue> issues) {
         this.issues = issues;
         return this;
      }

      public OvfWarning.Builder setName(String name) {
         this.name = name;
         return this;
      }

      public OvfWarning.Builder setValue(String value) {
         this.value = value;
         return this;
      }

      public OvfWarning.Builder setMessage(LocalizableMessage message) {
         this.message = message;
         return this;
      }

      public OvfWarning.Builder setError(Structure error) {
         this.error = error;
         return this;
      }

      public OvfWarning build() {
         OvfWarning result = new OvfWarning();
         result.setCategory(this.category);
         result.setIssues(this.issues);
         result.setName(this.name);
         result.setValue(this.value);
         result.setMessage(this.message);
         result.setError(this.error);
         return result;
      }
   }
}
