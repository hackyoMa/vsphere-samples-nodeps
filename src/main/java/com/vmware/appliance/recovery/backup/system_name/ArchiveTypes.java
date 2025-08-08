package com.vmware.appliance.recovery.backup.system_name;

import com.vmware.vapi.bindings.StaticStructure;
import com.vmware.vapi.bindings.Structure;
import com.vmware.vapi.bindings.type.StructType;
import com.vmware.vapi.client.exception.BindingsException;
import com.vmware.vapi.data.DataValue;
import com.vmware.vapi.data.StructValue;
import com.vmware.vapi.internal.bindings.BindingsUtil;
import java.io.Serializable;
import java.net.URI;
import java.util.Calendar;
import java.util.List;
import java.util.Set;
import org.apache.commons.lang.Validate;

public interface ArchiveTypes {
   public static final class FilterSpec implements Serializable, StaticStructure {
      private static final long serialVersionUID = 1L;
      private Calendar startTimestamp;
      private Calendar endTimestamp;
      private String commentSubstring;
      private Long maxResults;
      protected final StructValue __dynamicStructureFields;

      public FilterSpec() {
         this(createEmptyStructValue());
      }

      protected FilterSpec(StructValue __dynamicStructureFields) {
         Validate.notNull(__dynamicStructureFields);
         this.__dynamicStructureFields = __dynamicStructureFields;
      }

      public Calendar getStartTimestamp() {
         return this.startTimestamp;
      }

      public void setStartTimestamp(Calendar startTimestamp) {
         this.startTimestamp = startTimestamp;
      }

      public Calendar getEndTimestamp() {
         return this.endTimestamp;
      }

      public void setEndTimestamp(Calendar endTimestamp) {
         this.endTimestamp = endTimestamp;
      }

      public String getCommentSubstring() {
         return this.commentSubstring;
      }

      public void setCommentSubstring(String commentSubstring) {
         this.commentSubstring = commentSubstring;
      }

      public Long getMaxResults() {
         return this.maxResults;
      }

      public void setMaxResults(Long maxResults) {
         this.maxResults = maxResults;
      }

      public StructType _getType() {
         return ArchiveDefinitions.filterSpec;
      }

      public StructValue _getDataValue() {
         StructValue dataValue = this.__dynamicStructureFields.copy();
         this._updateDataValue(dataValue);
         return dataValue;
      }

      protected void _updateDataValue(StructValue structValue) {
         structValue.setField("start_timestamp", BindingsUtil.toDataValue(this.startTimestamp, this._getType().getField("start_timestamp")));
         structValue.setField("end_timestamp", BindingsUtil.toDataValue(this.endTimestamp, this._getType().getField("end_timestamp")));
         structValue.setField("comment_substring", BindingsUtil.toDataValue(this.commentSubstring, this._getType().getField("comment_substring")));
         structValue.setField("max_results", BindingsUtil.toDataValue(this.maxResults, this._getType().getField("max_results")));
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
         return ArchiveDefinitions.filterSpec;
      }

      public String _getCanonicalName() {
         return this.__dynamicStructureFields.getName();
      }

      public static String _getCanonicalTypeName() {
         return _getClassType().getName();
      }

      public static ArchiveTypes.FilterSpec _newInstance(StructValue structValue) {
         return new ArchiveTypes.FilterSpec(structValue);
      }

      private static StructValue createEmptyStructValue() {
         return new StructValue(ArchiveDefinitions.filterSpec.getName());
      }

      public static final class Builder {
         private Calendar startTimestamp;
         private Calendar endTimestamp;
         private String commentSubstring;
         private Long maxResults;

         public ArchiveTypes.FilterSpec.Builder setStartTimestamp(Calendar startTimestamp) {
            this.startTimestamp = startTimestamp;
            return this;
         }

         public ArchiveTypes.FilterSpec.Builder setEndTimestamp(Calendar endTimestamp) {
            this.endTimestamp = endTimestamp;
            return this;
         }

         public ArchiveTypes.FilterSpec.Builder setCommentSubstring(String commentSubstring) {
            this.commentSubstring = commentSubstring;
            return this;
         }

         public ArchiveTypes.FilterSpec.Builder setMaxResults(Long maxResults) {
            this.maxResults = maxResults;
            return this;
         }

         public ArchiveTypes.FilterSpec build() {
            ArchiveTypes.FilterSpec result = new ArchiveTypes.FilterSpec();
            result.setStartTimestamp(this.startTimestamp);
            result.setEndTimestamp(this.endTimestamp);
            result.setCommentSubstring(this.commentSubstring);
            result.setMaxResults(this.maxResults);
            return result;
         }
      }
   }

   public static final class Summary implements Serializable, StaticStructure {
      private static final long serialVersionUID = 1L;
      private String archive;
      private Calendar timestamp;
      private String version;
      private String comment;
      protected final StructValue __dynamicStructureFields;

      public Summary() {
         this(createEmptyStructValue());
      }

      protected Summary(StructValue __dynamicStructureFields) {
         Validate.notNull(__dynamicStructureFields);
         this.__dynamicStructureFields = __dynamicStructureFields;
      }

      public String getArchive() {
         return this.archive;
      }

      public void setArchive(String archive) {
         this.archive = archive;
      }

      public Calendar getTimestamp() {
         return this.timestamp;
      }

      public void setTimestamp(Calendar timestamp) {
         this.timestamp = timestamp;
      }

      public String getVersion() {
         return this.version;
      }

      public void setVersion(String version) {
         this.version = version;
      }

      public String getComment() {
         return this.comment;
      }

      public void setComment(String comment) {
         this.comment = comment;
      }

      public StructType _getType() {
         return ArchiveDefinitions.summary;
      }

      public StructValue _getDataValue() {
         StructValue dataValue = this.__dynamicStructureFields.copy();
         this._updateDataValue(dataValue);
         return dataValue;
      }

      protected void _updateDataValue(StructValue structValue) {
         structValue.setField("archive", BindingsUtil.toDataValue(this.archive, this._getType().getField("archive")));
         structValue.setField("timestamp", BindingsUtil.toDataValue(this.timestamp, this._getType().getField("timestamp")));
         structValue.setField("version", BindingsUtil.toDataValue(this.version, this._getType().getField("version")));
         structValue.setField("comment", BindingsUtil.toDataValue(this.comment, this._getType().getField("comment")));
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
         return ArchiveDefinitions.summary;
      }

      public String _getCanonicalName() {
         return this.__dynamicStructureFields.getName();
      }

      public static String _getCanonicalTypeName() {
         return _getClassType().getName();
      }

      public static ArchiveTypes.Summary _newInstance(StructValue structValue) {
         return new ArchiveTypes.Summary(structValue);
      }

      private static StructValue createEmptyStructValue() {
         return new StructValue(ArchiveDefinitions.summary.getName());
      }

      public static final class Builder {
         private String archive;
         private Calendar timestamp;
         private String version;
         private String comment;

         public Builder(String archive, Calendar timestamp, String version, String comment) {
            this.archive = archive;
            this.timestamp = timestamp;
            this.version = version;
            this.comment = comment;
         }

         public ArchiveTypes.Summary build() {
            ArchiveTypes.Summary result = new ArchiveTypes.Summary();
            result.setArchive(this.archive);
            result.setTimestamp(this.timestamp);
            result.setVersion(this.version);
            result.setComment(this.comment);
            return result;
         }
      }
   }

   public static final class Info implements Serializable, StaticStructure {
      private static final long serialVersionUID = 1L;
      private Calendar timestamp;
      private URI location;
      private List<String> parts;
      private String version;
      private String systemName;
      private String comment;
      protected final StructValue __dynamicStructureFields;

      public Info() {
         this(createEmptyStructValue());
      }

      protected Info(StructValue __dynamicStructureFields) {
         Validate.notNull(__dynamicStructureFields);
         this.__dynamicStructureFields = __dynamicStructureFields;
      }

      public Calendar getTimestamp() {
         return this.timestamp;
      }

      public void setTimestamp(Calendar timestamp) {
         this.timestamp = timestamp;
      }

      public URI getLocation() {
         return this.location;
      }

      public void setLocation(URI location) {
         this.location = location;
      }

      public List<String> getParts() {
         return this.parts;
      }

      public void setParts(List<String> parts) {
         this.parts = parts;
      }

      public String getVersion() {
         return this.version;
      }

      public void setVersion(String version) {
         this.version = version;
      }

      public String getSystemName() {
         return this.systemName;
      }

      public void setSystemName(String systemName) {
         this.systemName = systemName;
      }

      public String getComment() {
         return this.comment;
      }

      public void setComment(String comment) {
         this.comment = comment;
      }

      public StructType _getType() {
         return ArchiveDefinitions.info;
      }

      public StructValue _getDataValue() {
         StructValue dataValue = this.__dynamicStructureFields.copy();
         this._updateDataValue(dataValue);
         return dataValue;
      }

      protected void _updateDataValue(StructValue structValue) {
         structValue.setField("timestamp", BindingsUtil.toDataValue(this.timestamp, this._getType().getField("timestamp")));
         structValue.setField("location", BindingsUtil.toDataValue(this.location, this._getType().getField("location")));
         structValue.setField("parts", BindingsUtil.toDataValue(this.parts, this._getType().getField("parts")));
         structValue.setField("version", BindingsUtil.toDataValue(this.version, this._getType().getField("version")));
         structValue.setField("system_name", BindingsUtil.toDataValue(this.systemName, this._getType().getField("system_name")));
         structValue.setField("comment", BindingsUtil.toDataValue(this.comment, this._getType().getField("comment")));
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
         return ArchiveDefinitions.info;
      }

      public String _getCanonicalName() {
         return this.__dynamicStructureFields.getName();
      }

      public static String _getCanonicalTypeName() {
         return _getClassType().getName();
      }

      public static ArchiveTypes.Info _newInstance(StructValue structValue) {
         return new ArchiveTypes.Info(structValue);
      }

      private static StructValue createEmptyStructValue() {
         return new StructValue(ArchiveDefinitions.info.getName());
      }

      public static final class Builder {
         private Calendar timestamp;
         private URI location;
         private List<String> parts;
         private String version;
         private String systemName;
         private String comment;

         public Builder(Calendar timestamp, URI location, List<String> parts, String version, String systemName, String comment) {
            this.timestamp = timestamp;
            this.location = location;
            this.parts = parts;
            this.version = version;
            this.systemName = systemName;
            this.comment = comment;
         }

         public ArchiveTypes.Info build() {
            ArchiveTypes.Info result = new ArchiveTypes.Info();
            result.setTimestamp(this.timestamp);
            result.setLocation(this.location);
            result.setParts(this.parts);
            result.setVersion(this.version);
            result.setSystemName(this.systemName);
            result.setComment(this.comment);
            return result;
         }
      }
   }
}
