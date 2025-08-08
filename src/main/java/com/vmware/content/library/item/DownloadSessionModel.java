package com.vmware.content.library.item;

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

public final class DownloadSessionModel implements Serializable, StaticStructure {
   private static final long serialVersionUID = 1L;
   private String id;
   private String libraryItemId;
   private String libraryItemContentVersion;
   private LocalizableMessage errorMessage;
   private Long clientProgress;
   private DownloadSessionModel.State state;
   private Calendar expirationTime;
   protected final StructValue __dynamicStructureFields;

   public DownloadSessionModel() {
      this(createEmptyStructValue());
   }

   protected DownloadSessionModel(StructValue __dynamicStructureFields) {
      Validate.notNull(__dynamicStructureFields);
      this.__dynamicStructureFields = __dynamicStructureFields;
   }

   public String getId() {
      return this.id;
   }

   public void setId(String id) {
      this.id = id;
   }

   public String getLibraryItemId() {
      return this.libraryItemId;
   }

   public void setLibraryItemId(String libraryItemId) {
      this.libraryItemId = libraryItemId;
   }

   public String getLibraryItemContentVersion() {
      return this.libraryItemContentVersion;
   }

   public void setLibraryItemContentVersion(String libraryItemContentVersion) {
      this.libraryItemContentVersion = libraryItemContentVersion;
   }

   public LocalizableMessage getErrorMessage() {
      return this.errorMessage;
   }

   public void setErrorMessage(LocalizableMessage errorMessage) {
      this.errorMessage = errorMessage;
   }

   public Long getClientProgress() {
      return this.clientProgress;
   }

   public void setClientProgress(Long clientProgress) {
      this.clientProgress = clientProgress;
   }

   public DownloadSessionModel.State getState() {
      return this.state;
   }

   public void setState(DownloadSessionModel.State state) {
      this.state = state;
   }

   public Calendar getExpirationTime() {
      return this.expirationTime;
   }

   public void setExpirationTime(Calendar expirationTime) {
      this.expirationTime = expirationTime;
   }

   public StructType _getType() {
      return StructDefinitions.downloadSessionModel;
   }

   public StructValue _getDataValue() {
      StructValue dataValue = this.__dynamicStructureFields.copy();
      this._updateDataValue(dataValue);
      return dataValue;
   }

   protected void _updateDataValue(StructValue structValue) {
      structValue.setField("id", BindingsUtil.toDataValue(this.id, this._getType().getField("id")));
      structValue.setField("library_item_id", BindingsUtil.toDataValue(this.libraryItemId, this._getType().getField("library_item_id")));
      structValue.setField("library_item_content_version", BindingsUtil.toDataValue(this.libraryItemContentVersion, this._getType().getField("library_item_content_version")));
      structValue.setField("error_message", BindingsUtil.toDataValue(this.errorMessage, this._getType().getField("error_message")));
      structValue.setField("client_progress", BindingsUtil.toDataValue(this.clientProgress, this._getType().getField("client_progress")));
      structValue.setField("state", BindingsUtil.toDataValue(this.state, this._getType().getField("state")));
      structValue.setField("expiration_time", BindingsUtil.toDataValue(this.expirationTime, this._getType().getField("expiration_time")));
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
      return StructDefinitions.downloadSessionModel;
   }

   public String _getCanonicalName() {
      return this.__dynamicStructureFields.getName();
   }

   public static String _getCanonicalTypeName() {
      return _getClassType().getName();
   }

   public static DownloadSessionModel _newInstance(StructValue structValue) {
      return new DownloadSessionModel(structValue);
   }

   private static StructValue createEmptyStructValue() {
      return new StructValue(StructDefinitions.downloadSessionModel.getName());
   }

   public static final class Builder {
      private String id;
      private String libraryItemId;
      private String libraryItemContentVersion;
      private LocalizableMessage errorMessage;
      private Long clientProgress;
      private DownloadSessionModel.State state;
      private Calendar expirationTime;

      public DownloadSessionModel.Builder setId(String id) {
         this.id = id;
         return this;
      }

      public DownloadSessionModel.Builder setLibraryItemId(String libraryItemId) {
         this.libraryItemId = libraryItemId;
         return this;
      }

      public DownloadSessionModel.Builder setLibraryItemContentVersion(String libraryItemContentVersion) {
         this.libraryItemContentVersion = libraryItemContentVersion;
         return this;
      }

      public DownloadSessionModel.Builder setErrorMessage(LocalizableMessage errorMessage) {
         this.errorMessage = errorMessage;
         return this;
      }

      public DownloadSessionModel.Builder setClientProgress(Long clientProgress) {
         this.clientProgress = clientProgress;
         return this;
      }

      public DownloadSessionModel.Builder setState(DownloadSessionModel.State state) {
         this.state = state;
         return this;
      }

      public DownloadSessionModel.Builder setExpirationTime(Calendar expirationTime) {
         this.expirationTime = expirationTime;
         return this;
      }

      public DownloadSessionModel build() {
         DownloadSessionModel result = new DownloadSessionModel();
         result.setId(this.id);
         result.setLibraryItemId(this.libraryItemId);
         result.setLibraryItemContentVersion(this.libraryItemContentVersion);
         result.setErrorMessage(this.errorMessage);
         result.setClientProgress(this.clientProgress);
         result.setState(this.state);
         result.setExpirationTime(this.expirationTime);
         return result;
      }
   }

   public static final class State extends ApiEnumeration<DownloadSessionModel.State> {
      public static final DownloadSessionModel.State ACTIVE = new DownloadSessionModel.State("ACTIVE");
      public static final DownloadSessionModel.State CANCELED = new DownloadSessionModel.State("CANCELED");
      public static final DownloadSessionModel.State ERROR = new DownloadSessionModel.State("ERROR");
      private static final long serialVersionUID = 1L;
      private static final DownloadSessionModel.State[] $VALUES;
      private static final Map<String, DownloadSessionModel.State> $NAME_TO_VALUE_MAP;

      private State() {
         super(DownloadSessionModel.State.Values._UNKNOWN.name());
      }

      private State(String name) {
         super(name);
      }

      public static DownloadSessionModel.State[] values() {
         return (DownloadSessionModel.State[])$VALUES.clone();
      }

      public static DownloadSessionModel.State valueOf(String name) {
         if (name == null) {
            throw new NullPointerException();
         } else {
            DownloadSessionModel.State predefined = (DownloadSessionModel.State)$NAME_TO_VALUE_MAP.get(name);
            return predefined != null ? predefined : new DownloadSessionModel.State(name);
         }
      }

      public boolean isUnknown() {
         return this.getEnumValue() == DownloadSessionModel.State.Values._UNKNOWN;
      }

      public DownloadSessionModel.State.Values getEnumValue() {
         try {
            return DownloadSessionModel.State.Values.valueOf(this.name());
         } catch (IllegalArgumentException var2) {
            return DownloadSessionModel.State.Values._UNKNOWN;
         }
      }

      private Object readResolve() {
         return valueOf(this.name());
      }

      static {
         $VALUES = new DownloadSessionModel.State[]{ACTIVE, CANCELED, ERROR};
         $NAME_TO_VALUE_MAP = ApiEnumeration.buildNameMap($VALUES);
      }

      public static enum Values {
         ACTIVE,
         CANCELED,
         ERROR,
         _UNKNOWN;
      }
   }
}
