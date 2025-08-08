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

public final class IpsecDashboardStats implements Serializable, StaticStructure {
   private static final long serialVersionUID = 1L;
   private List<DashboardStat> ipsecBytesOut;
   private List<DashboardStat> ipsecBytesIn;
   private List<DashboardStat> ipsecTunnels;
   protected final StructValue __dynamicStructureFields;

   public IpsecDashboardStats() {
      this(createEmptyStructValue());
   }

   protected IpsecDashboardStats(StructValue __dynamicStructureFields) {
      Validate.notNull(__dynamicStructureFields);
      this.__dynamicStructureFields = __dynamicStructureFields;
   }

   public List<DashboardStat> getIpsecBytesOut() {
      return this.ipsecBytesOut;
   }

   public void setIpsecBytesOut(List<DashboardStat> ipsecBytesOut) {
      this.ipsecBytesOut = ipsecBytesOut;
   }

   public List<DashboardStat> getIpsecBytesIn() {
      return this.ipsecBytesIn;
   }

   public void setIpsecBytesIn(List<DashboardStat> ipsecBytesIn) {
      this.ipsecBytesIn = ipsecBytesIn;
   }

   public List<DashboardStat> getIpsecTunnels() {
      return this.ipsecTunnels;
   }

   public void setIpsecTunnels(List<DashboardStat> ipsecTunnels) {
      this.ipsecTunnels = ipsecTunnels;
   }

   public StructType _getType() {
      return StructDefinitions.ipsecDashboardStats;
   }

   public StructValue _getDataValue() {
      StructValue dataValue = this.__dynamicStructureFields.copy();
      this._updateDataValue(dataValue);
      return dataValue;
   }

   protected void _updateDataValue(StructValue structValue) {
      structValue.setField("ipsecBytesOut", BindingsUtil.toDataValue(this.ipsecBytesOut, this._getType().getField("ipsecBytesOut")));
      structValue.setField("ipsecBytesIn", BindingsUtil.toDataValue(this.ipsecBytesIn, this._getType().getField("ipsecBytesIn")));
      structValue.setField("ipsecTunnels", BindingsUtil.toDataValue(this.ipsecTunnels, this._getType().getField("ipsecTunnels")));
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
      return StructDefinitions.ipsecDashboardStats;
   }

   public String _getCanonicalName() {
      return this.__dynamicStructureFields.getName();
   }

   public static String _getCanonicalTypeName() {
      return _getClassType().getName();
   }

   public static IpsecDashboardStats _newInstance(StructValue structValue) {
      return new IpsecDashboardStats(structValue);
   }

   private static StructValue createEmptyStructValue() {
      return new StructValue(StructDefinitions.ipsecDashboardStats.getName());
   }

   public static final class Builder {
      private List<DashboardStat> ipsecBytesOut;
      private List<DashboardStat> ipsecBytesIn;
      private List<DashboardStat> ipsecTunnels;

      public IpsecDashboardStats.Builder setIpsecBytesOut(List<DashboardStat> ipsecBytesOut) {
         this.ipsecBytesOut = ipsecBytesOut;
         return this;
      }

      public IpsecDashboardStats.Builder setIpsecBytesIn(List<DashboardStat> ipsecBytesIn) {
         this.ipsecBytesIn = ipsecBytesIn;
         return this;
      }

      public IpsecDashboardStats.Builder setIpsecTunnels(List<DashboardStat> ipsecTunnels) {
         this.ipsecTunnels = ipsecTunnels;
         return this;
      }

      public IpsecDashboardStats build() {
         IpsecDashboardStats result = new IpsecDashboardStats();
         result.setIpsecBytesOut(this.ipsecBytesOut);
         result.setIpsecBytesIn(this.ipsecBytesIn);
         result.setIpsecTunnels(this.ipsecTunnels);
         return result;
      }
   }
}
