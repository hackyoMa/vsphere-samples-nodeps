package com.vmware.appliance.update;

import com.vmware.vapi.bindings.StaticStructure;
import com.vmware.vapi.bindings.Structure;
import com.vmware.vapi.bindings.type.StructType;
import com.vmware.vapi.client.exception.BindingsException;
import com.vmware.vapi.data.DataValue;
import com.vmware.vapi.data.StructValue;
import com.vmware.vapi.internal.bindings.BindingsUtil;
import com.vmware.vapi.std.LocalizableMessage;
import java.io.Serializable;
import java.util.Calendar;
import java.util.Set;
import org.apache.commons.lang.Validate;

public interface StagedTypes {
   public static final class Info implements Serializable, StaticStructure {
      private static final long serialVersionUID = 1L;
      private boolean stagingComplete;
      private String version;
      private LocalizableMessage description;
      private CommonInfo.Priority priority;
      private CommonInfo.Severity severity;
      private CommonInfo.Category updateType;
      private Calendar releaseDate;
      private boolean rebootRequired;
      private long size;
      protected final StructValue __dynamicStructureFields;

      public Info() {
         this(createEmptyStructValue());
      }

      protected Info(StructValue __dynamicStructureFields) {
         Validate.notNull(__dynamicStructureFields);
         this.__dynamicStructureFields = __dynamicStructureFields;
      }

      public boolean getStagingComplete() {
         return this.stagingComplete;
      }

      public void setStagingComplete(boolean stagingComplete) {
         this.stagingComplete = stagingComplete;
      }

      public String getVersion() {
         return this.version;
      }

      public void setVersion(String version) {
         this.version = version;
      }

      public LocalizableMessage getDescription() {
         return this.description;
      }

      public void setDescription(LocalizableMessage description) {
         this.description = description;
      }

      public CommonInfo.Priority getPriority() {
         return this.priority;
      }

      public void setPriority(CommonInfo.Priority priority) {
         this.priority = priority;
      }

      public CommonInfo.Severity getSeverity() {
         return this.severity;
      }

      public void setSeverity(CommonInfo.Severity severity) {
         this.severity = severity;
      }

      public CommonInfo.Category getUpdateType() {
         return this.updateType;
      }

      public void setUpdateType(CommonInfo.Category updateType) {
         this.updateType = updateType;
      }

      public Calendar getReleaseDate() {
         return this.releaseDate;
      }

      public void setReleaseDate(Calendar releaseDate) {
         this.releaseDate = releaseDate;
      }

      public boolean getRebootRequired() {
         return this.rebootRequired;
      }

      public void setRebootRequired(boolean rebootRequired) {
         this.rebootRequired = rebootRequired;
      }

      public long getSize() {
         return this.size;
      }

      public void setSize(long size) {
         this.size = size;
      }

      public StructType _getType() {
         return StagedDefinitions.info;
      }

      public StructValue _getDataValue() {
         StructValue dataValue = this.__dynamicStructureFields.copy();
         this._updateDataValue(dataValue);
         return dataValue;
      }

      protected void _updateDataValue(StructValue structValue) {
         structValue.setField("staging_complete", BindingsUtil.toDataValue(this.stagingComplete, this._getType().getField("staging_complete")));
         structValue.setField("version", BindingsUtil.toDataValue(this.version, this._getType().getField("version")));
         structValue.setField("description", BindingsUtil.toDataValue(this.description, this._getType().getField("description")));
         structValue.setField("priority", BindingsUtil.toDataValue(this.priority, this._getType().getField("priority")));
         structValue.setField("severity", BindingsUtil.toDataValue(this.severity, this._getType().getField("severity")));
         structValue.setField("update_type", BindingsUtil.toDataValue(this.updateType, this._getType().getField("update_type")));
         structValue.setField("release_date", BindingsUtil.toDataValue(this.releaseDate, this._getType().getField("release_date")));
         structValue.setField("reboot_required", BindingsUtil.toDataValue(this.rebootRequired, this._getType().getField("reboot_required")));
         structValue.setField("size", BindingsUtil.toDataValue(this.size, this._getType().getField("size")));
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
         return StagedDefinitions.info;
      }

      public String _getCanonicalName() {
         return this.__dynamicStructureFields.getName();
      }

      public static String _getCanonicalTypeName() {
         return _getClassType().getName();
      }

      public static StagedTypes.Info _newInstance(StructValue structValue) {
         return new StagedTypes.Info(structValue);
      }

      private static StructValue createEmptyStructValue() {
         return new StructValue(StagedDefinitions.info.getName());
      }

      public static final class Builder {
         private boolean stagingComplete;
         private String version;
         private LocalizableMessage description;
         private CommonInfo.Priority priority;
         private CommonInfo.Severity severity;
         private CommonInfo.Category updateType;
         private Calendar releaseDate;
         private boolean rebootRequired;
         private long size;

         public Builder(boolean stagingComplete, String version, LocalizableMessage description, CommonInfo.Priority priority, CommonInfo.Severity severity, CommonInfo.Category updateType, Calendar releaseDate, boolean rebootRequired, long size) {
            this.stagingComplete = stagingComplete;
            this.version = version;
            this.description = description;
            this.priority = priority;
            this.severity = severity;
            this.updateType = updateType;
            this.releaseDate = releaseDate;
            this.rebootRequired = rebootRequired;
            this.size = size;
         }

         public StagedTypes.Info build() {
            StagedTypes.Info result = new StagedTypes.Info();
            result.setStagingComplete(this.stagingComplete);
            result.setVersion(this.version);
            result.setDescription(this.description);
            result.setPriority(this.priority);
            result.setSeverity(this.severity);
            result.setUpdateType(this.updateType);
            result.setReleaseDate(this.releaseDate);
            result.setRebootRequired(this.rebootRequired);
            result.setSize(this.size);
            return result;
         }
      }
   }
}
