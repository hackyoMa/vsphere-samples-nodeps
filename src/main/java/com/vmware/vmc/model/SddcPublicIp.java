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

public final class SddcPublicIp implements Serializable, StaticStructure {
   private static final long serialVersionUID = 1L;
   private String publicIp;
   private String name;
   private String allocationId;
   private String dnatRuleId;
   private String associatedPrivateIp;
   private String snatRuleId;
   protected final StructValue __dynamicStructureFields;

   public SddcPublicIp() {
      this(createEmptyStructValue());
   }

   protected SddcPublicIp(StructValue __dynamicStructureFields) {
      Validate.notNull(__dynamicStructureFields);
      this.__dynamicStructureFields = __dynamicStructureFields;
   }

   public String getPublicIp() {
      return this.publicIp;
   }

   public void setPublicIp(String publicIp) {
      this.publicIp = publicIp;
   }

   public String getName() {
      return this.name;
   }

   public void setName(String name) {
      this.name = name;
   }

   public String getAllocationId() {
      return this.allocationId;
   }

   public void setAllocationId(String allocationId) {
      this.allocationId = allocationId;
   }

   public String getDnatRuleId() {
      return this.dnatRuleId;
   }

   public void setDnatRuleId(String dnatRuleId) {
      this.dnatRuleId = dnatRuleId;
   }

   public String getAssociatedPrivateIp() {
      return this.associatedPrivateIp;
   }

   public void setAssociatedPrivateIp(String associatedPrivateIp) {
      this.associatedPrivateIp = associatedPrivateIp;
   }

   public String getSnatRuleId() {
      return this.snatRuleId;
   }

   public void setSnatRuleId(String snatRuleId) {
      this.snatRuleId = snatRuleId;
   }

   public StructType _getType() {
      return StructDefinitions.sddcPublicIp;
   }

   public StructValue _getDataValue() {
      StructValue dataValue = this.__dynamicStructureFields.copy();
      this._updateDataValue(dataValue);
      return dataValue;
   }

   protected void _updateDataValue(StructValue structValue) {
      structValue.setField("public_ip", BindingsUtil.toDataValue(this.publicIp, this._getType().getField("public_ip")));
      structValue.setField("name", BindingsUtil.toDataValue(this.name, this._getType().getField("name")));
      structValue.setField("allocation_id", BindingsUtil.toDataValue(this.allocationId, this._getType().getField("allocation_id")));
      structValue.setField("dnat_rule_id", BindingsUtil.toDataValue(this.dnatRuleId, this._getType().getField("dnat_rule_id")));
      structValue.setField("associated_private_ip", BindingsUtil.toDataValue(this.associatedPrivateIp, this._getType().getField("associated_private_ip")));
      structValue.setField("snat_rule_id", BindingsUtil.toDataValue(this.snatRuleId, this._getType().getField("snat_rule_id")));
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
      return StructDefinitions.sddcPublicIp;
   }

   public String _getCanonicalName() {
      return this.__dynamicStructureFields.getName();
   }

   public static String _getCanonicalTypeName() {
      return _getClassType().getName();
   }

   public static SddcPublicIp _newInstance(StructValue structValue) {
      return new SddcPublicIp(structValue);
   }

   private static StructValue createEmptyStructValue() {
      return new StructValue(StructDefinitions.sddcPublicIp.getName());
   }

   public static final class Builder {
      private String publicIp;
      private String name;
      private String allocationId;
      private String dnatRuleId;
      private String associatedPrivateIp;
      private String snatRuleId;

      public Builder(String publicIp) {
         this.publicIp = publicIp;
      }

      public SddcPublicIp.Builder setName(String name) {
         this.name = name;
         return this;
      }

      public SddcPublicIp.Builder setAllocationId(String allocationId) {
         this.allocationId = allocationId;
         return this;
      }

      public SddcPublicIp.Builder setDnatRuleId(String dnatRuleId) {
         this.dnatRuleId = dnatRuleId;
         return this;
      }

      public SddcPublicIp.Builder setAssociatedPrivateIp(String associatedPrivateIp) {
         this.associatedPrivateIp = associatedPrivateIp;
         return this;
      }

      public SddcPublicIp.Builder setSnatRuleId(String snatRuleId) {
         this.snatRuleId = snatRuleId;
         return this;
      }

      public SddcPublicIp build() {
         SddcPublicIp result = new SddcPublicIp();
         result.setPublicIp(this.publicIp);
         result.setName(this.name);
         result.setAllocationId(this.allocationId);
         result.setDnatRuleId(this.dnatRuleId);
         result.setAssociatedPrivateIp(this.associatedPrivateIp);
         result.setSnatRuleId(this.snatRuleId);
         return result;
      }
   }
}
