package com.vmware.vmc.model;

import com.vmware.vapi.bindings.StaticStructure;
import com.vmware.vapi.bindings.Structure;
import com.vmware.vapi.bindings.type.StructType;
import com.vmware.vapi.client.exception.BindingsException;
import com.vmware.vapi.data.DataValue;
import com.vmware.vapi.data.StructValue;
import com.vmware.vapi.internal.bindings.BindingsUtil;
import java.io.Serializable;
import java.util.List;
import java.util.Set;
import org.apache.commons.lang.Validate;

public final class AccountLinkSddcConfig implements Serializable, StaticStructure {
   private static final long serialVersionUID = 1L;
   private List<String> customerSubnetIds;
   private String connectedAccountId;
   protected final StructValue __dynamicStructureFields;

   public AccountLinkSddcConfig() {
      this(createEmptyStructValue());
   }

   protected AccountLinkSddcConfig(StructValue __dynamicStructureFields) {
      Validate.notNull(__dynamicStructureFields);
      this.__dynamicStructureFields = __dynamicStructureFields;
   }

   public List<String> getCustomerSubnetIds() {
      return this.customerSubnetIds;
   }

   public void setCustomerSubnetIds(List<String> customerSubnetIds) {
      this.customerSubnetIds = customerSubnetIds;
   }

   public String getConnectedAccountId() {
      return this.connectedAccountId;
   }

   public void setConnectedAccountId(String connectedAccountId) {
      this.connectedAccountId = connectedAccountId;
   }

   public StructType _getType() {
      return StructDefinitions.accountLinkSddcConfig;
   }

   public StructValue _getDataValue() {
      StructValue dataValue = this.__dynamicStructureFields.copy();
      this._updateDataValue(dataValue);
      return dataValue;
   }

   protected void _updateDataValue(StructValue structValue) {
      structValue.setField("customer_subnet_ids", BindingsUtil.toDataValue(this.customerSubnetIds, this._getType().getField("customer_subnet_ids")));
      structValue.setField("connected_account_id", BindingsUtil.toDataValue(this.connectedAccountId, this._getType().getField("connected_account_id")));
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
      return StructDefinitions.accountLinkSddcConfig;
   }

   public String _getCanonicalName() {
      return this.__dynamicStructureFields.getName();
   }

   public static String _getCanonicalTypeName() {
      return _getClassType().getName();
   }

   public static AccountLinkSddcConfig _newInstance(StructValue structValue) {
      return new AccountLinkSddcConfig(structValue);
   }

   private static StructValue createEmptyStructValue() {
      return new StructValue(StructDefinitions.accountLinkSddcConfig.getName());
   }

   public static final class Builder {
      private List<String> customerSubnetIds;
      private String connectedAccountId;

      public AccountLinkSddcConfig.Builder setCustomerSubnetIds(List<String> customerSubnetIds) {
         this.customerSubnetIds = customerSubnetIds;
         return this;
      }

      public AccountLinkSddcConfig.Builder setConnectedAccountId(String connectedAccountId) {
         this.connectedAccountId = connectedAccountId;
         return this;
      }

      public AccountLinkSddcConfig build() {
         AccountLinkSddcConfig result = new AccountLinkSddcConfig();
         result.setCustomerSubnetIds(this.customerSubnetIds);
         result.setConnectedAccountId(this.connectedAccountId);
         return result;
      }
   }
}
