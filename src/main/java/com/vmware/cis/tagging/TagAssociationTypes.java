package com.vmware.cis.tagging;

import com.vmware.vapi.bindings.StaticStructure;
import com.vmware.vapi.bindings.Structure;
import com.vmware.vapi.bindings.type.StructType;
import com.vmware.vapi.client.exception.BindingsException;
import com.vmware.vapi.data.DataValue;
import com.vmware.vapi.data.StructValue;
import com.vmware.vapi.internal.bindings.BindingsUtil;
import com.vmware.vapi.std.DynamicID;
import com.vmware.vapi.std.LocalizableMessage;
import java.io.Serializable;
import java.util.List;
import java.util.Set;
import org.apache.commons.lang.Validate;

public interface TagAssociationTypes {
   public static final class ObjectToTags implements Serializable, StaticStructure {
      private static final long serialVersionUID = 1L;
      private DynamicID objectId;
      private List<String> tagIds;
      protected final StructValue __dynamicStructureFields;

      public ObjectToTags() {
         this(createEmptyStructValue());
      }

      protected ObjectToTags(StructValue __dynamicStructureFields) {
         Validate.notNull(__dynamicStructureFields);
         this.__dynamicStructureFields = __dynamicStructureFields;
      }

      public DynamicID getObjectId() {
         return this.objectId;
      }

      public void setObjectId(DynamicID objectId) {
         this.objectId = objectId;
      }

      public List<String> getTagIds() {
         return this.tagIds;
      }

      public void setTagIds(List<String> tagIds) {
         this.tagIds = tagIds;
      }

      public StructType _getType() {
         return TagAssociationDefinitions.objectToTags;
      }

      public StructValue _getDataValue() {
         StructValue dataValue = this.__dynamicStructureFields.copy();
         this._updateDataValue(dataValue);
         return dataValue;
      }

      protected void _updateDataValue(StructValue structValue) {
         structValue.setField("object_id", BindingsUtil.toDataValue(this.objectId, this._getType().getField("object_id")));
         structValue.setField("tag_ids", BindingsUtil.toDataValue(this.tagIds, this._getType().getField("tag_ids")));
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
         return TagAssociationDefinitions.objectToTags;
      }

      public String _getCanonicalName() {
         return this.__dynamicStructureFields.getName();
      }

      public static String _getCanonicalTypeName() {
         return _getClassType().getName();
      }

      public static TagAssociationTypes.ObjectToTags _newInstance(StructValue structValue) {
         return new TagAssociationTypes.ObjectToTags(structValue);
      }

      private static StructValue createEmptyStructValue() {
         return new StructValue(TagAssociationDefinitions.objectToTags.getName());
      }

      public static final class Builder {
         private DynamicID objectId;
         private List<String> tagIds;

         public Builder(DynamicID objectId, List<String> tagIds) {
            this.objectId = objectId;
            this.tagIds = tagIds;
         }

         public TagAssociationTypes.ObjectToTags build() {
            TagAssociationTypes.ObjectToTags result = new TagAssociationTypes.ObjectToTags();
            result.setObjectId(this.objectId);
            result.setTagIds(this.tagIds);
            return result;
         }
      }
   }

   public static final class TagToObjects implements Serializable, StaticStructure {
      private static final long serialVersionUID = 1L;
      private String tagId;
      private List<DynamicID> objectIds;
      protected final StructValue __dynamicStructureFields;

      public TagToObjects() {
         this(createEmptyStructValue());
      }

      protected TagToObjects(StructValue __dynamicStructureFields) {
         Validate.notNull(__dynamicStructureFields);
         this.__dynamicStructureFields = __dynamicStructureFields;
      }

      public String getTagId() {
         return this.tagId;
      }

      public void setTagId(String tagId) {
         this.tagId = tagId;
      }

      public List<DynamicID> getObjectIds() {
         return this.objectIds;
      }

      public void setObjectIds(List<DynamicID> objectIds) {
         this.objectIds = objectIds;
      }

      public StructType _getType() {
         return TagAssociationDefinitions.tagToObjects;
      }

      public StructValue _getDataValue() {
         StructValue dataValue = this.__dynamicStructureFields.copy();
         this._updateDataValue(dataValue);
         return dataValue;
      }

      protected void _updateDataValue(StructValue structValue) {
         structValue.setField("tag_id", BindingsUtil.toDataValue(this.tagId, this._getType().getField("tag_id")));
         structValue.setField("object_ids", BindingsUtil.toDataValue(this.objectIds, this._getType().getField("object_ids")));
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
         return TagAssociationDefinitions.tagToObjects;
      }

      public String _getCanonicalName() {
         return this.__dynamicStructureFields.getName();
      }

      public static String _getCanonicalTypeName() {
         return _getClassType().getName();
      }

      public static TagAssociationTypes.TagToObjects _newInstance(StructValue structValue) {
         return new TagAssociationTypes.TagToObjects(structValue);
      }

      private static StructValue createEmptyStructValue() {
         return new StructValue(TagAssociationDefinitions.tagToObjects.getName());
      }

      public static final class Builder {
         private String tagId;
         private List<DynamicID> objectIds;

         public Builder(String tagId, List<DynamicID> objectIds) {
            this.tagId = tagId;
            this.objectIds = objectIds;
         }

         public TagAssociationTypes.TagToObjects build() {
            TagAssociationTypes.TagToObjects result = new TagAssociationTypes.TagToObjects();
            result.setTagId(this.tagId);
            result.setObjectIds(this.objectIds);
            return result;
         }
      }
   }

   public static final class BatchResult implements Serializable, StaticStructure {
      private static final long serialVersionUID = 1L;
      private boolean success;
      private List<LocalizableMessage> errorMessages;
      protected final StructValue __dynamicStructureFields;

      public BatchResult() {
         this(createEmptyStructValue());
      }

      protected BatchResult(StructValue __dynamicStructureFields) {
         Validate.notNull(__dynamicStructureFields);
         this.__dynamicStructureFields = __dynamicStructureFields;
      }

      public boolean getSuccess() {
         return this.success;
      }

      public void setSuccess(boolean success) {
         this.success = success;
      }

      public List<LocalizableMessage> getErrorMessages() {
         return this.errorMessages;
      }

      public void setErrorMessages(List<LocalizableMessage> errorMessages) {
         this.errorMessages = errorMessages;
      }

      public StructType _getType() {
         return TagAssociationDefinitions.batchResult;
      }

      public StructValue _getDataValue() {
         StructValue dataValue = this.__dynamicStructureFields.copy();
         this._updateDataValue(dataValue);
         return dataValue;
      }

      protected void _updateDataValue(StructValue structValue) {
         structValue.setField("success", BindingsUtil.toDataValue(this.success, this._getType().getField("success")));
         structValue.setField("error_messages", BindingsUtil.toDataValue(this.errorMessages, this._getType().getField("error_messages")));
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
         return TagAssociationDefinitions.batchResult;
      }

      public String _getCanonicalName() {
         return this.__dynamicStructureFields.getName();
      }

      public static String _getCanonicalTypeName() {
         return _getClassType().getName();
      }

      public static TagAssociationTypes.BatchResult _newInstance(StructValue structValue) {
         return new TagAssociationTypes.BatchResult(structValue);
      }

      private static StructValue createEmptyStructValue() {
         return new StructValue(TagAssociationDefinitions.batchResult.getName());
      }

      public static final class Builder {
         private boolean success;
         private List<LocalizableMessage> errorMessages;

         public Builder(boolean success, List<LocalizableMessage> errorMessages) {
            this.success = success;
            this.errorMessages = errorMessages;
         }

         public TagAssociationTypes.BatchResult build() {
            TagAssociationTypes.BatchResult result = new TagAssociationTypes.BatchResult();
            result.setSuccess(this.success);
            result.setErrorMessages(this.errorMessages);
            return result;
         }
      }
   }
}
