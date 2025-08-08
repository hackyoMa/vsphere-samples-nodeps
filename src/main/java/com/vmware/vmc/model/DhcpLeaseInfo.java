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

public final class DhcpLeaseInfo implements Serializable, StaticStructure {
   private static final long serialVersionUID = 1L;
   private List<HostLeaseInfo> hostLeaseInfoDtos;
   protected final StructValue __dynamicStructureFields;

   public DhcpLeaseInfo() {
      this(createEmptyStructValue());
   }

   protected DhcpLeaseInfo(StructValue __dynamicStructureFields) {
      Validate.notNull(__dynamicStructureFields);
      this.__dynamicStructureFields = __dynamicStructureFields;
   }

   public List<HostLeaseInfo> getHostLeaseInfoDtos() {
      return this.hostLeaseInfoDtos;
   }

   public void setHostLeaseInfoDtos(List<HostLeaseInfo> hostLeaseInfoDtos) {
      this.hostLeaseInfoDtos = hostLeaseInfoDtos;
   }

   public StructType _getType() {
      return StructDefinitions.dhcpLeaseInfo;
   }

   public StructValue _getDataValue() {
      StructValue dataValue = this.__dynamicStructureFields.copy();
      this._updateDataValue(dataValue);
      return dataValue;
   }

   protected void _updateDataValue(StructValue structValue) {
      structValue.setField("hostLeaseInfoDtos", BindingsUtil.toDataValue(this.hostLeaseInfoDtos, this._getType().getField("hostLeaseInfoDtos")));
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
      return StructDefinitions.dhcpLeaseInfo;
   }

   public String _getCanonicalName() {
      return this.__dynamicStructureFields.getName();
   }

   public static String _getCanonicalTypeName() {
      return _getClassType().getName();
   }

   public static DhcpLeaseInfo _newInstance(StructValue structValue) {
      return new DhcpLeaseInfo(structValue);
   }

   private static StructValue createEmptyStructValue() {
      return new StructValue(StructDefinitions.dhcpLeaseInfo.getName());
   }

   public static final class Builder {
      private List<HostLeaseInfo> hostLeaseInfoDtos;

      public DhcpLeaseInfo.Builder setHostLeaseInfoDtos(List<HostLeaseInfo> hostLeaseInfoDtos) {
         this.hostLeaseInfoDtos = hostLeaseInfoDtos;
         return this;
      }

      public DhcpLeaseInfo build() {
         DhcpLeaseInfo result = new DhcpLeaseInfo();
         result.setHostLeaseInfoDtos(this.hostLeaseInfoDtos);
         return result;
      }
   }
}
