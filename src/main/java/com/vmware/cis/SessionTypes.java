package com.vmware.cis;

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

public interface SessionTypes {
   public static final class Info implements Serializable, StaticStructure {
      private static final long serialVersionUID = 1L;
      private String user;
      private Calendar createdTime;
      private Calendar lastAccessedTime;
      protected final StructValue __dynamicStructureFields;

      public Info() {
         this(createEmptyStructValue());
      }

      protected Info(StructValue __dynamicStructureFields) {
         Validate.notNull(__dynamicStructureFields);
         this.__dynamicStructureFields = __dynamicStructureFields;
      }

      public String getUser() {
         return this.user;
      }

      public void setUser(String user) {
         this.user = user;
      }

      public Calendar getCreatedTime() {
         return this.createdTime;
      }

      public void setCreatedTime(Calendar createdTime) {
         this.createdTime = createdTime;
      }

      public Calendar getLastAccessedTime() {
         return this.lastAccessedTime;
      }

      public void setLastAccessedTime(Calendar lastAccessedTime) {
         this.lastAccessedTime = lastAccessedTime;
      }

      public StructType _getType() {
         return SessionDefinitions.info;
      }

      public StructValue _getDataValue() {
         StructValue dataValue = this.__dynamicStructureFields.copy();
         this._updateDataValue(dataValue);
         return dataValue;
      }

      protected void _updateDataValue(StructValue structValue) {
         structValue.setField("user", BindingsUtil.toDataValue(this.user, this._getType().getField("user")));
         structValue.setField("created_time", BindingsUtil.toDataValue(this.createdTime, this._getType().getField("created_time")));
         structValue.setField("last_accessed_time", BindingsUtil.toDataValue(this.lastAccessedTime, this._getType().getField("last_accessed_time")));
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
         return SessionDefinitions.info;
      }

      public String _getCanonicalName() {
         return this.__dynamicStructureFields.getName();
      }

      public static String _getCanonicalTypeName() {
         return _getClassType().getName();
      }

      public static SessionTypes.Info _newInstance(StructValue structValue) {
         return new SessionTypes.Info(structValue);
      }

      private static StructValue createEmptyStructValue() {
         return new StructValue(SessionDefinitions.info.getName());
      }

      public static final class Builder {
         private String user;
         private Calendar createdTime;
         private Calendar lastAccessedTime;

         public Builder(String user, Calendar createdTime, Calendar lastAccessedTime) {
            this.user = user;
            this.createdTime = createdTime;
            this.lastAccessedTime = lastAccessedTime;
         }

         public SessionTypes.Info build() {
            SessionTypes.Info result = new SessionTypes.Info();
            result.setUser(this.user);
            result.setCreatedTime(this.createdTime);
            result.setLastAccessedTime(this.lastAccessedTime);
            return result;
         }
      }
   }
}
