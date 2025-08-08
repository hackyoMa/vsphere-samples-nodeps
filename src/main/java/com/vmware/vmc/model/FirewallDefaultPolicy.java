package com.vmware.vmc.model;

import com.vmware.vapi.bindings.StaticStructure;
import com.vmware.vapi.bindings.Structure;
import com.vmware.vapi.bindings.type.StructType;
import com.vmware.vapi.client.exception.BindingsException;
import com.vmware.vapi.data.DataValue;
import com.vmware.vapi.data.StructValue;
import com.vmware.vapi.internal.bindings.BindingsUtil;
import java.io.Serializable;
import java.util.Set;
import org.apache.commons.lang.Validate;

public final class FirewallDefaultPolicy implements Serializable, StaticStructure {
   private static final long serialVersionUID = 1L;
   private String action;
   private Boolean loggingEnabled;
   protected final StructValue __dynamicStructureFields;

   public FirewallDefaultPolicy() {
      this(createEmptyStructValue());
   }

   protected FirewallDefaultPolicy(StructValue __dynamicStructureFields) {
      Validate.notNull(__dynamicStructureFields);
      this.__dynamicStructureFields = __dynamicStructureFields;
   }

   public String getAction() {
      return this.action;
   }

   public void setAction(String action) {
      this.action = action;
   }

   public Boolean getLoggingEnabled() {
      return this.loggingEnabled;
   }

   public void setLoggingEnabled(Boolean loggingEnabled) {
      this.loggingEnabled = loggingEnabled;
   }

   public StructType _getType() {
      return StructDefinitions.firewallDefaultPolicy;
   }

   public StructValue _getDataValue() {
      StructValue dataValue = this.__dynamicStructureFields.copy();
      this._updateDataValue(dataValue);
      return dataValue;
   }

   protected void _updateDataValue(StructValue structValue) {
      structValue.setField("action", BindingsUtil.toDataValue(this.action, this._getType().getField("action")));
      structValue.setField("loggingEnabled", BindingsUtil.toDataValue(this.loggingEnabled, this._getType().getField("loggingEnabled")));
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
      return StructDefinitions.firewallDefaultPolicy;
   }

   public String _getCanonicalName() {
      return this.__dynamicStructureFields.getName();
   }

   public static String _getCanonicalTypeName() {
      return _getClassType().getName();
   }

   public static FirewallDefaultPolicy _newInstance(StructValue structValue) {
      return new FirewallDefaultPolicy(structValue);
   }

   private static StructValue createEmptyStructValue() {
      return new StructValue(StructDefinitions.firewallDefaultPolicy.getName());
   }

   public static final class Builder {
      private String action;
      private Boolean loggingEnabled;

      public FirewallDefaultPolicy.Builder setAction(String action) {
         this.action = action;
         return this;
      }

      public FirewallDefaultPolicy.Builder setLoggingEnabled(Boolean loggingEnabled) {
         this.loggingEnabled = loggingEnabled;
         return this;
      }

      public FirewallDefaultPolicy build() {
         FirewallDefaultPolicy result = new FirewallDefaultPolicy();
         result.setAction(this.action);
         result.setLoggingEnabled(this.loggingEnabled);
         return result;
      }
   }
}
