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

public final class DhcpLeases implements Serializable, StaticStructure {
   private static final long serialVersionUID = 1L;
   private Long timeStamp;
   private DhcpLeaseInfo hostLeaseInfosDto;
   protected final StructValue __dynamicStructureFields;

   public DhcpLeases() {
      this(createEmptyStructValue());
   }

   protected DhcpLeases(StructValue __dynamicStructureFields) {
      Validate.notNull(__dynamicStructureFields);
      this.__dynamicStructureFields = __dynamicStructureFields;
   }

   public Long getTimeStamp() {
      return this.timeStamp;
   }

   public void setTimeStamp(Long timeStamp) {
      this.timeStamp = timeStamp;
   }

   public DhcpLeaseInfo getHostLeaseInfosDto() {
      return this.hostLeaseInfosDto;
   }

   public void setHostLeaseInfosDto(DhcpLeaseInfo hostLeaseInfosDto) {
      this.hostLeaseInfosDto = hostLeaseInfosDto;
   }

   public StructType _getType() {
      return StructDefinitions.dhcpLeases;
   }

   public StructValue _getDataValue() {
      StructValue dataValue = this.__dynamicStructureFields.copy();
      this._updateDataValue(dataValue);
      return dataValue;
   }

   protected void _updateDataValue(StructValue structValue) {
      structValue.setField("timeStamp", BindingsUtil.toDataValue(this.timeStamp, this._getType().getField("timeStamp")));
      structValue.setField("hostLeaseInfosDto", BindingsUtil.toDataValue(this.hostLeaseInfosDto, this._getType().getField("hostLeaseInfosDto")));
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
      return StructDefinitions.dhcpLeases;
   }

   public String _getCanonicalName() {
      return this.__dynamicStructureFields.getName();
   }

   public static String _getCanonicalTypeName() {
      return _getClassType().getName();
   }

   public static DhcpLeases _newInstance(StructValue structValue) {
      return new DhcpLeases(structValue);
   }

   private static StructValue createEmptyStructValue() {
      return new StructValue(StructDefinitions.dhcpLeases.getName());
   }

   public static final class Builder {
      private Long timeStamp;
      private DhcpLeaseInfo hostLeaseInfosDto;

      public DhcpLeases.Builder setTimeStamp(Long timeStamp) {
         this.timeStamp = timeStamp;
         return this;
      }

      public DhcpLeases.Builder setHostLeaseInfosDto(DhcpLeaseInfo hostLeaseInfosDto) {
         this.hostLeaseInfosDto = hostLeaseInfosDto;
         return this;
      }

      public DhcpLeases build() {
         DhcpLeases result = new DhcpLeases();
         result.setTimeStamp(this.timeStamp);
         result.setHostLeaseInfosDto(this.hostLeaseInfosDto);
         return result;
      }
   }
}
