package com.vmware.vmc.model;

import com.vmware.vapi.bindings.StaticStructure;
import com.vmware.vapi.bindings.Structure;
import com.vmware.vapi.bindings.type.StructType;
import com.vmware.vapi.client.exception.BindingsException;
import com.vmware.vapi.data.DataValue;
import com.vmware.vapi.data.StructValue;
import com.vmware.vapi.internal.bindings.BindingsUtil;
import java.io.Serializable;
import java.util.Calendar;
import java.util.Set;
import org.apache.commons.lang.Validate;

public final class AbstractEntity implements Serializable, StaticStructure {
   private static final long serialVersionUID = 1L;
   private Calendar updated;
   private String userId;
   private String updatedByUserId;
   private Calendar created;
   private long version;
   private String updatedByUserName;
   private String userName;
   private String id;
   protected final StructValue __dynamicStructureFields;

   public AbstractEntity() {
      this(createEmptyStructValue());
   }

   protected AbstractEntity(StructValue __dynamicStructureFields) {
      Validate.notNull(__dynamicStructureFields);
      this.__dynamicStructureFields = __dynamicStructureFields;
   }

   public Calendar getUpdated() {
      return this.updated;
   }

   public void setUpdated(Calendar updated) {
      this.updated = updated;
   }

   public String getUserId() {
      return this.userId;
   }

   public void setUserId(String userId) {
      this.userId = userId;
   }

   public String getUpdatedByUserId() {
      return this.updatedByUserId;
   }

   public void setUpdatedByUserId(String updatedByUserId) {
      this.updatedByUserId = updatedByUserId;
   }

   public Calendar getCreated() {
      return this.created;
   }

   public void setCreated(Calendar created) {
      this.created = created;
   }

   public long getVersion() {
      return this.version;
   }

   public void setVersion(long version) {
      this.version = version;
   }

   public String getUpdatedByUserName() {
      return this.updatedByUserName;
   }

   public void setUpdatedByUserName(String updatedByUserName) {
      this.updatedByUserName = updatedByUserName;
   }

   public String getUserName() {
      return this.userName;
   }

   public void setUserName(String userName) {
      this.userName = userName;
   }

   public String getId() {
      return this.id;
   }

   public void setId(String id) {
      this.id = id;
   }

   public StructType _getType() {
      return StructDefinitions.abstractEntity;
   }

   public StructValue _getDataValue() {
      StructValue dataValue = this.__dynamicStructureFields.copy();
      this._updateDataValue(dataValue);
      return dataValue;
   }

   protected void _updateDataValue(StructValue structValue) {
      structValue.setField("updated", BindingsUtil.toDataValue(this.updated, this._getType().getField("updated")));
      structValue.setField("user_id", BindingsUtil.toDataValue(this.userId, this._getType().getField("user_id")));
      structValue.setField("updated_by_user_id", BindingsUtil.toDataValue(this.updatedByUserId, this._getType().getField("updated_by_user_id")));
      structValue.setField("created", BindingsUtil.toDataValue(this.created, this._getType().getField("created")));
      structValue.setField("version", BindingsUtil.toDataValue(this.version, this._getType().getField("version")));
      structValue.setField("updated_by_user_name", BindingsUtil.toDataValue(this.updatedByUserName, this._getType().getField("updated_by_user_name")));
      structValue.setField("user_name", BindingsUtil.toDataValue(this.userName, this._getType().getField("user_name")));
      structValue.setField("id", BindingsUtil.toDataValue(this.id, this._getType().getField("id")));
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
      return StructDefinitions.abstractEntity;
   }

   public String _getCanonicalName() {
      return this.__dynamicStructureFields.getName();
   }

   public static String _getCanonicalTypeName() {
      return _getClassType().getName();
   }

   public static AbstractEntity _newInstance(StructValue structValue) {
      return new AbstractEntity(structValue);
   }

   private static StructValue createEmptyStructValue() {
      return new StructValue(StructDefinitions.abstractEntity.getName());
   }

   public static final class Builder {
      private Calendar updated;
      private String userId;
      private String updatedByUserId;
      private Calendar created;
      private long version;
      private String updatedByUserName;
      private String userName;
      private String id;

      public Builder(Calendar updated, String userId, String updatedByUserId, Calendar created, long version, String userName, String id) {
         this.updated = updated;
         this.userId = userId;
         this.updatedByUserId = updatedByUserId;
         this.created = created;
         this.version = version;
         this.userName = userName;
         this.id = id;
      }

      public AbstractEntity.Builder setUpdatedByUserName(String updatedByUserName) {
         this.updatedByUserName = updatedByUserName;
         return this;
      }

      public AbstractEntity build() {
         AbstractEntity result = new AbstractEntity();
         result.setUpdated(this.updated);
         result.setUserId(this.userId);
         result.setUpdatedByUserId(this.updatedByUserId);
         result.setCreated(this.created);
         result.setVersion(this.version);
         result.setUpdatedByUserName(this.updatedByUserName);
         result.setUserName(this.userName);
         result.setId(this.id);
         return result;
      }
   }
}
