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

public final class UpdateSessionModel implements Serializable, StaticStructure {
   private static final long serialVersionUID = 1L;
   private String id;
   private String libraryItemId;
   private String libraryItemContentVersion;
   private LocalizableMessage errorMessage;
   private Long clientProgress;
   private UpdateSessionModel.State state;
   private Calendar expirationTime;
   protected final StructValue __dynamicStructureFields;

   public UpdateSessionModel() {
      this(createEmptyStructValue());
   }

   protected UpdateSessionModel(StructValue __dynamicStructureFields) {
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

   public UpdateSessionModel.State getState() {
      return this.state;
   }

   public void setState(UpdateSessionModel.State state) {
      this.state = state;
   }

   public Calendar getExpirationTime() {
      return this.expirationTime;
   }

   public void setExpirationTime(Calendar expirationTime) {
      this.expirationTime = expirationTime;
   }

   public StructType _getType() {
      return StructDefinitions.updateSessionModel;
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
      return StructDefinitions.updateSessionModel;
   }

   public String _getCanonicalName() {
      return this.__dynamicStructureFields.getName();
   }

   public static String _getCanonicalTypeName() {
      return _getClassType().getName();
   }

   public static UpdateSessionModel _newInstance(StructValue structValue) {
      return new UpdateSessionModel(structValue);
   }

   private static StructValue createEmptyStructValue() {
      return new StructValue(StructDefinitions.updateSessionModel.getName());
   }

   public static final class Builder {
      private String id;
      private String libraryItemId;
      private String libraryItemContentVersion;
      private LocalizableMessage errorMessage;
      private Long clientProgress;
      private UpdateSessionModel.State state;
      private Calendar expirationTime;

      public UpdateSessionModel.Builder setId(String id) {
         this.id = id;
         return this;
      }

      public UpdateSessionModel.Builder setLibraryItemId(String libraryItemId) {
         this.libraryItemId = libraryItemId;
         return this;
      }

      public UpdateSessionModel.Builder setLibraryItemContentVersion(String libraryItemContentVersion) {
         this.libraryItemContentVersion = libraryItemContentVersion;
         return this;
      }

      public UpdateSessionModel.Builder setErrorMessage(LocalizableMessage errorMessage) {
         this.errorMessage = errorMessage;
         return this;
      }

      public UpdateSessionModel.Builder setClientProgress(Long clientProgress) {
         this.clientProgress = clientProgress;
         return this;
      }

      public UpdateSessionModel.Builder setState(UpdateSessionModel.State state) {
         this.state = state;
         return this;
      }

      public UpdateSessionModel.Builder setExpirationTime(Calendar expirationTime) {
         this.expirationTime = expirationTime;
         return this;
      }

      public UpdateSessionModel build() {
         UpdateSessionModel result = new UpdateSessionModel();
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

   public static final class State extends ApiEnumeration<UpdateSessionModel.State> {
      public static final UpdateSessionModel.State ACTIVE = new UpdateSessionModel.State("ACTIVE");
      public static final UpdateSessionModel.State DONE = new UpdateSessionModel.State("DONE");
      public static final UpdateSessionModel.State ERROR = new UpdateSessionModel.State("ERROR");
      public static final UpdateSessionModel.State CANCELED = new UpdateSessionModel.State("CANCELED");
      private static final long serialVersionUID = 1L;
      private static final UpdateSessionModel.State[] $VALUES;
      private static final Map<String, UpdateSessionModel.State> $NAME_TO_VALUE_MAP;

      private State() {
         super(UpdateSessionModel.State.Values._UNKNOWN.name());
      }

      private State(String name) {
         super(name);
      }

      public static UpdateSessionModel.State[] values() {
         return (UpdateSessionModel.State[])$VALUES.clone();
      }

      public static UpdateSessionModel.State valueOf(String name) {
         if (name == null) {
            throw new NullPointerException();
         } else {
            UpdateSessionModel.State predefined = (UpdateSessionModel.State)$NAME_TO_VALUE_MAP.get(name);
            return predefined != null ? predefined : new UpdateSessionModel.State(name);
         }
      }

      public boolean isUnknown() {
         return this.getEnumValue() == UpdateSessionModel.State.Values._UNKNOWN;
      }

      public UpdateSessionModel.State.Values getEnumValue() {
         try {
            return UpdateSessionModel.State.Values.valueOf(this.name());
         } catch (IllegalArgumentException var2) {
            return UpdateSessionModel.State.Values._UNKNOWN;
         }
      }

      private Object readResolve() {
         return valueOf(this.name());
      }

      static {
         $VALUES = new UpdateSessionModel.State[]{ACTIVE, DONE, ERROR, CANCELED};
         $NAME_TO_VALUE_MAP = ApiEnumeration.buildNameMap($VALUES);
      }

      public static enum Values {
         ACTIVE,
         DONE,
         ERROR,
         CANCELED,
         _UNKNOWN;
      }
   }
}
