package com.vmware.appliance.update;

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
import java.util.Calendar;
import java.util.Map;
import java.util.Set;
import org.apache.commons.lang.Validate;

public final class CommonInfo implements Serializable, StaticStructure {
   private static final long serialVersionUID = 1L;
   private LocalizableMessage description;
   private CommonInfo.Priority priority;
   private CommonInfo.Severity severity;
   private CommonInfo.Category updateType;
   private Calendar releaseDate;
   private boolean rebootRequired;
   private long size;
   protected final StructValue __dynamicStructureFields;

   public CommonInfo() {
      this(createEmptyStructValue());
   }

   protected CommonInfo(StructValue __dynamicStructureFields) {
      Validate.notNull(__dynamicStructureFields);
      this.__dynamicStructureFields = __dynamicStructureFields;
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
      return StructDefinitions.commonInfo;
   }

   public StructValue _getDataValue() {
      StructValue dataValue = this.__dynamicStructureFields.copy();
      this._updateDataValue(dataValue);
      return dataValue;
   }

   protected void _updateDataValue(StructValue structValue) {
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
      return StructDefinitions.commonInfo;
   }

   public String _getCanonicalName() {
      return this.__dynamicStructureFields.getName();
   }

   public static String _getCanonicalTypeName() {
      return _getClassType().getName();
   }

   public static CommonInfo _newInstance(StructValue structValue) {
      return new CommonInfo(structValue);
   }

   private static StructValue createEmptyStructValue() {
      return new StructValue(StructDefinitions.commonInfo.getName());
   }

   public static final class Builder {
      private LocalizableMessage description;
      private CommonInfo.Priority priority;
      private CommonInfo.Severity severity;
      private CommonInfo.Category updateType;
      private Calendar releaseDate;
      private boolean rebootRequired;
      private long size;

      public Builder(LocalizableMessage description, CommonInfo.Priority priority, CommonInfo.Severity severity, CommonInfo.Category updateType, Calendar releaseDate, boolean rebootRequired, long size) {
         this.description = description;
         this.priority = priority;
         this.severity = severity;
         this.updateType = updateType;
         this.releaseDate = releaseDate;
         this.rebootRequired = rebootRequired;
         this.size = size;
      }

      public CommonInfo build() {
         CommonInfo result = new CommonInfo();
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

   public static final class Category extends ApiEnumeration<CommonInfo.Category> {
      public static final CommonInfo.Category SECURITY = new CommonInfo.Category("SECURITY");
      public static final CommonInfo.Category FIX = new CommonInfo.Category("FIX");
      public static final CommonInfo.Category UPDATE = new CommonInfo.Category("UPDATE");
      public static final CommonInfo.Category UPGRADE = new CommonInfo.Category("UPGRADE");
      private static final long serialVersionUID = 1L;
      private static final CommonInfo.Category[] $VALUES;
      private static final Map<String, CommonInfo.Category> $NAME_TO_VALUE_MAP;

      private Category() {
         super(CommonInfo.Category.Values._UNKNOWN.name());
      }

      private Category(String name) {
         super(name);
      }

      public static CommonInfo.Category[] values() {
         return (CommonInfo.Category[])$VALUES.clone();
      }

      public static CommonInfo.Category valueOf(String name) {
         if (name == null) {
            throw new NullPointerException();
         } else {
            CommonInfo.Category predefined = (CommonInfo.Category)$NAME_TO_VALUE_MAP.get(name);
            return predefined != null ? predefined : new CommonInfo.Category(name);
         }
      }

      public boolean isUnknown() {
         return this.getEnumValue() == CommonInfo.Category.Values._UNKNOWN;
      }

      public CommonInfo.Category.Values getEnumValue() {
         try {
            return CommonInfo.Category.Values.valueOf(this.name());
         } catch (IllegalArgumentException var2) {
            return CommonInfo.Category.Values._UNKNOWN;
         }
      }

      private Object readResolve() {
         return valueOf(this.name());
      }

      static {
         $VALUES = new CommonInfo.Category[]{SECURITY, FIX, UPDATE, UPGRADE};
         $NAME_TO_VALUE_MAP = ApiEnumeration.buildNameMap($VALUES);
      }

      public static enum Values {
         SECURITY,
         FIX,
         UPDATE,
         UPGRADE,
         _UNKNOWN;
      }
   }

   public static final class Severity extends ApiEnumeration<CommonInfo.Severity> {
      public static final CommonInfo.Severity CRITICAL = new CommonInfo.Severity("CRITICAL");
      public static final CommonInfo.Severity IMPORTANT = new CommonInfo.Severity("IMPORTANT");
      public static final CommonInfo.Severity MODERATE = new CommonInfo.Severity("MODERATE");
      public static final CommonInfo.Severity LOW = new CommonInfo.Severity("LOW");
      private static final long serialVersionUID = 1L;
      private static final CommonInfo.Severity[] $VALUES;
      private static final Map<String, CommonInfo.Severity> $NAME_TO_VALUE_MAP;

      private Severity() {
         super(CommonInfo.Severity.Values._UNKNOWN.name());
      }

      private Severity(String name) {
         super(name);
      }

      public static CommonInfo.Severity[] values() {
         return (CommonInfo.Severity[])$VALUES.clone();
      }

      public static CommonInfo.Severity valueOf(String name) {
         if (name == null) {
            throw new NullPointerException();
         } else {
            CommonInfo.Severity predefined = (CommonInfo.Severity)$NAME_TO_VALUE_MAP.get(name);
            return predefined != null ? predefined : new CommonInfo.Severity(name);
         }
      }

      public boolean isUnknown() {
         return this.getEnumValue() == CommonInfo.Severity.Values._UNKNOWN;
      }

      public CommonInfo.Severity.Values getEnumValue() {
         try {
            return CommonInfo.Severity.Values.valueOf(this.name());
         } catch (IllegalArgumentException var2) {
            return CommonInfo.Severity.Values._UNKNOWN;
         }
      }

      private Object readResolve() {
         return valueOf(this.name());
      }

      static {
         $VALUES = new CommonInfo.Severity[]{CRITICAL, IMPORTANT, MODERATE, LOW};
         $NAME_TO_VALUE_MAP = ApiEnumeration.buildNameMap($VALUES);
      }

      public static enum Values {
         CRITICAL,
         IMPORTANT,
         MODERATE,
         LOW,
         _UNKNOWN;
      }
   }

   public static final class Priority extends ApiEnumeration<CommonInfo.Priority> {
      public static final CommonInfo.Priority HIGH = new CommonInfo.Priority("HIGH");
      public static final CommonInfo.Priority MEDIUM = new CommonInfo.Priority("MEDIUM");
      public static final CommonInfo.Priority LOW = new CommonInfo.Priority("LOW");
      private static final long serialVersionUID = 1L;
      private static final CommonInfo.Priority[] $VALUES;
      private static final Map<String, CommonInfo.Priority> $NAME_TO_VALUE_MAP;

      private Priority() {
         super(CommonInfo.Priority.Values._UNKNOWN.name());
      }

      private Priority(String name) {
         super(name);
      }

      public static CommonInfo.Priority[] values() {
         return (CommonInfo.Priority[])$VALUES.clone();
      }

      public static CommonInfo.Priority valueOf(String name) {
         if (name == null) {
            throw new NullPointerException();
         } else {
            CommonInfo.Priority predefined = (CommonInfo.Priority)$NAME_TO_VALUE_MAP.get(name);
            return predefined != null ? predefined : new CommonInfo.Priority(name);
         }
      }

      public boolean isUnknown() {
         return this.getEnumValue() == CommonInfo.Priority.Values._UNKNOWN;
      }

      public CommonInfo.Priority.Values getEnumValue() {
         try {
            return CommonInfo.Priority.Values.valueOf(this.name());
         } catch (IllegalArgumentException var2) {
            return CommonInfo.Priority.Values._UNKNOWN;
         }
      }

      private Object readResolve() {
         return valueOf(this.name());
      }

      static {
         $VALUES = new CommonInfo.Priority[]{HIGH, MEDIUM, LOW};
         $NAME_TO_VALUE_MAP = ApiEnumeration.buildNameMap($VALUES);
      }

      public static enum Values {
         HIGH,
         MEDIUM,
         LOW,
         _UNKNOWN;
      }
   }
}
