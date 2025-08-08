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

public final class DnsListeners implements Serializable, StaticStructure {
   private static final long serialVersionUID = 1L;
   private List<String> ipAddress;
   private List<String> vnic;
   private String type;
   protected final StructValue __dynamicStructureFields;

   public DnsListeners() {
      this(createEmptyStructValue());
   }

   protected DnsListeners(StructValue __dynamicStructureFields) {
      Validate.notNull(__dynamicStructureFields);
      this.__dynamicStructureFields = __dynamicStructureFields;
   }

   public List<String> getIpAddress() {
      return this.ipAddress;
   }

   public void setIpAddress(List<String> ipAddress) {
      this.ipAddress = ipAddress;
   }

   public List<String> getVnic() {
      return this.vnic;
   }

   public void setVnic(List<String> vnic) {
      this.vnic = vnic;
   }

   public String getType() {
      return this.type;
   }

   public void setType(String type) {
      this.type = type;
   }

   public StructType _getType() {
      return StructDefinitions.dnsListeners;
   }

   public StructValue _getDataValue() {
      StructValue dataValue = this.__dynamicStructureFields.copy();
      this._updateDataValue(dataValue);
      return dataValue;
   }

   protected void _updateDataValue(StructValue structValue) {
      structValue.setField("ipAddress", BindingsUtil.toDataValue(this.ipAddress, this._getType().getField("ipAddress")));
      structValue.setField("vnic", BindingsUtil.toDataValue(this.vnic, this._getType().getField("vnic")));
      structValue.setField("type", BindingsUtil.toDataValue(this.type, this._getType().getField("type")));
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
      return StructDefinitions.dnsListeners;
   }

   public String _getCanonicalName() {
      return this.__dynamicStructureFields.getName();
   }

   public static String _getCanonicalTypeName() {
      return _getClassType().getName();
   }

   public static DnsListeners _newInstance(StructValue structValue) {
      return new DnsListeners(structValue);
   }

   private static StructValue createEmptyStructValue() {
      return new StructValue(StructDefinitions.dnsListeners.getName());
   }

   public static final class Builder {
      private List<String> ipAddress;
      private List<String> vnic;
      private String type;

      public DnsListeners.Builder setIpAddress(List<String> ipAddress) {
         this.ipAddress = ipAddress;
         return this;
      }

      public DnsListeners.Builder setVnic(List<String> vnic) {
         this.vnic = vnic;
         return this;
      }

      public DnsListeners.Builder setType(String type) {
         this.type = type;
         return this;
      }

      public DnsListeners build() {
         DnsListeners result = new DnsListeners();
         result.setIpAddress(this.ipAddress);
         result.setVnic(this.vnic);
         result.setType(this.type);
         return result;
      }
   }
}
