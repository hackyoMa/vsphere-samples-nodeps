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

public final class DnsViewMatch implements Serializable, StaticStructure {
   private static final long serialVersionUID = 1L;
   private List<String> vnic;
   private List<String> ipSet;
   private List<String> ipAddress;
   protected final StructValue __dynamicStructureFields;

   public DnsViewMatch() {
      this(createEmptyStructValue());
   }

   protected DnsViewMatch(StructValue __dynamicStructureFields) {
      Validate.notNull(__dynamicStructureFields);
      this.__dynamicStructureFields = __dynamicStructureFields;
   }

   public List<String> getVnic() {
      return this.vnic;
   }

   public void setVnic(List<String> vnic) {
      this.vnic = vnic;
   }

   public List<String> getIpSet() {
      return this.ipSet;
   }

   public void setIpSet(List<String> ipSet) {
      this.ipSet = ipSet;
   }

   public List<String> getIpAddress() {
      return this.ipAddress;
   }

   public void setIpAddress(List<String> ipAddress) {
      this.ipAddress = ipAddress;
   }

   public StructType _getType() {
      return StructDefinitions.dnsViewMatch;
   }

   public StructValue _getDataValue() {
      StructValue dataValue = this.__dynamicStructureFields.copy();
      this._updateDataValue(dataValue);
      return dataValue;
   }

   protected void _updateDataValue(StructValue structValue) {
      structValue.setField("vnic", BindingsUtil.toDataValue(this.vnic, this._getType().getField("vnic")));
      structValue.setField("ipSet", BindingsUtil.toDataValue(this.ipSet, this._getType().getField("ipSet")));
      structValue.setField("ipAddress", BindingsUtil.toDataValue(this.ipAddress, this._getType().getField("ipAddress")));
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
      return StructDefinitions.dnsViewMatch;
   }

   public String _getCanonicalName() {
      return this.__dynamicStructureFields.getName();
   }

   public static String _getCanonicalTypeName() {
      return _getClassType().getName();
   }

   public static DnsViewMatch _newInstance(StructValue structValue) {
      return new DnsViewMatch(structValue);
   }

   private static StructValue createEmptyStructValue() {
      return new StructValue(StructDefinitions.dnsViewMatch.getName());
   }

   public static final class Builder {
      private List<String> vnic;
      private List<String> ipSet;
      private List<String> ipAddress;

      public DnsViewMatch.Builder setVnic(List<String> vnic) {
         this.vnic = vnic;
         return this;
      }

      public DnsViewMatch.Builder setIpSet(List<String> ipSet) {
         this.ipSet = ipSet;
         return this;
      }

      public DnsViewMatch.Builder setIpAddress(List<String> ipAddress) {
         this.ipAddress = ipAddress;
         return this;
      }

      public DnsViewMatch build() {
         DnsViewMatch result = new DnsViewMatch();
         result.setVnic(this.vnic);
         result.setIpSet(this.ipSet);
         result.setIpAddress(this.ipAddress);
         return result;
      }
   }
}
