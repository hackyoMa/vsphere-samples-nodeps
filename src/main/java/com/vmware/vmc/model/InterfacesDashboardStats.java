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

public final class InterfacesDashboardStats implements Serializable, StaticStructure {
   private static final long serialVersionUID = 1L;
   private List<DashboardStat> vnic7InPkt;
   private List<DashboardStat> vnic0InByte;
   private List<DashboardStat> vnic8OutPkt;
   private List<DashboardStat> vnic5InByte;
   private List<DashboardStat> vnic2InPkt;
   private List<DashboardStat> vnic3InPkt;
   private List<DashboardStat> vnic6OutByte;
   private List<DashboardStat> vnic3InByte;
   private List<DashboardStat> vnic8InPkt;
   private List<DashboardStat> vnic1InByte;
   private List<DashboardStat> vnic1OutPkt;
   private List<DashboardStat> vnic5OutByte;
   private List<DashboardStat> vnic0OutPkt;
   private List<DashboardStat> vnic0OutByte;
   private List<DashboardStat> vnic6OutPkt;
   private List<DashboardStat> vnic3OutByte;
   private List<DashboardStat> vnic7InByte;
   private List<DashboardStat> vnic1OutByte;
   private List<DashboardStat> vnic9OutPkt;
   private List<DashboardStat> vnic9InPkt;
   private List<DashboardStat> vnic4InByte;
   private List<DashboardStat> vnic5OutPkt;
   private List<DashboardStat> vnic2OutPkt;
   private List<DashboardStat> vnic2InByte;
   private List<DashboardStat> vnic5InPkt;
   private List<DashboardStat> vnic7OutPkt;
   private List<DashboardStat> vnic3OutPkt;
   private List<DashboardStat> vnic4OutPkt;
   private List<DashboardStat> vnic4OutByte;
   private List<DashboardStat> vnic1InPkt;
   private List<DashboardStat> vnic2OutByte;
   private List<DashboardStat> vnic6InByte;
   private List<DashboardStat> vnic0InPkt;
   private List<DashboardStat> vnic9InByte;
   private List<DashboardStat> vnic7OutByte;
   private List<DashboardStat> vnic4InPkt;
   private List<DashboardStat> vnic9OutByte;
   private List<DashboardStat> vnic8OutByte;
   private List<DashboardStat> vnic8InByte;
   private List<DashboardStat> vnic6InPkt;
   protected final StructValue __dynamicStructureFields;

   public InterfacesDashboardStats() {
      this(createEmptyStructValue());
   }

   protected InterfacesDashboardStats(StructValue __dynamicStructureFields) {
      Validate.notNull(__dynamicStructureFields);
      this.__dynamicStructureFields = __dynamicStructureFields;
   }

   public List<DashboardStat> getVnic7InPkt() {
      return this.vnic7InPkt;
   }

   public void setVnic7InPkt(List<DashboardStat> vnic7InPkt) {
      this.vnic7InPkt = vnic7InPkt;
   }

   public List<DashboardStat> getVnic0InByte() {
      return this.vnic0InByte;
   }

   public void setVnic0InByte(List<DashboardStat> vnic0InByte) {
      this.vnic0InByte = vnic0InByte;
   }

   public List<DashboardStat> getVnic8OutPkt() {
      return this.vnic8OutPkt;
   }

   public void setVnic8OutPkt(List<DashboardStat> vnic8OutPkt) {
      this.vnic8OutPkt = vnic8OutPkt;
   }

   public List<DashboardStat> getVnic5InByte() {
      return this.vnic5InByte;
   }

   public void setVnic5InByte(List<DashboardStat> vnic5InByte) {
      this.vnic5InByte = vnic5InByte;
   }

   public List<DashboardStat> getVnic2InPkt() {
      return this.vnic2InPkt;
   }

   public void setVnic2InPkt(List<DashboardStat> vnic2InPkt) {
      this.vnic2InPkt = vnic2InPkt;
   }

   public List<DashboardStat> getVnic3InPkt() {
      return this.vnic3InPkt;
   }

   public void setVnic3InPkt(List<DashboardStat> vnic3InPkt) {
      this.vnic3InPkt = vnic3InPkt;
   }

   public List<DashboardStat> getVnic6OutByte() {
      return this.vnic6OutByte;
   }

   public void setVnic6OutByte(List<DashboardStat> vnic6OutByte) {
      this.vnic6OutByte = vnic6OutByte;
   }

   public List<DashboardStat> getVnic3InByte() {
      return this.vnic3InByte;
   }

   public void setVnic3InByte(List<DashboardStat> vnic3InByte) {
      this.vnic3InByte = vnic3InByte;
   }

   public List<DashboardStat> getVnic8InPkt() {
      return this.vnic8InPkt;
   }

   public void setVnic8InPkt(List<DashboardStat> vnic8InPkt) {
      this.vnic8InPkt = vnic8InPkt;
   }

   public List<DashboardStat> getVnic1InByte() {
      return this.vnic1InByte;
   }

   public void setVnic1InByte(List<DashboardStat> vnic1InByte) {
      this.vnic1InByte = vnic1InByte;
   }

   public List<DashboardStat> getVnic1OutPkt() {
      return this.vnic1OutPkt;
   }

   public void setVnic1OutPkt(List<DashboardStat> vnic1OutPkt) {
      this.vnic1OutPkt = vnic1OutPkt;
   }

   public List<DashboardStat> getVnic5OutByte() {
      return this.vnic5OutByte;
   }

   public void setVnic5OutByte(List<DashboardStat> vnic5OutByte) {
      this.vnic5OutByte = vnic5OutByte;
   }

   public List<DashboardStat> getVnic0OutPkt() {
      return this.vnic0OutPkt;
   }

   public void setVnic0OutPkt(List<DashboardStat> vnic0OutPkt) {
      this.vnic0OutPkt = vnic0OutPkt;
   }

   public List<DashboardStat> getVnic0OutByte() {
      return this.vnic0OutByte;
   }

   public void setVnic0OutByte(List<DashboardStat> vnic0OutByte) {
      this.vnic0OutByte = vnic0OutByte;
   }

   public List<DashboardStat> getVnic6OutPkt() {
      return this.vnic6OutPkt;
   }

   public void setVnic6OutPkt(List<DashboardStat> vnic6OutPkt) {
      this.vnic6OutPkt = vnic6OutPkt;
   }

   public List<DashboardStat> getVnic3OutByte() {
      return this.vnic3OutByte;
   }

   public void setVnic3OutByte(List<DashboardStat> vnic3OutByte) {
      this.vnic3OutByte = vnic3OutByte;
   }

   public List<DashboardStat> getVnic7InByte() {
      return this.vnic7InByte;
   }

   public void setVnic7InByte(List<DashboardStat> vnic7InByte) {
      this.vnic7InByte = vnic7InByte;
   }

   public List<DashboardStat> getVnic1OutByte() {
      return this.vnic1OutByte;
   }

   public void setVnic1OutByte(List<DashboardStat> vnic1OutByte) {
      this.vnic1OutByte = vnic1OutByte;
   }

   public List<DashboardStat> getVnic9OutPkt() {
      return this.vnic9OutPkt;
   }

   public void setVnic9OutPkt(List<DashboardStat> vnic9OutPkt) {
      this.vnic9OutPkt = vnic9OutPkt;
   }

   public List<DashboardStat> getVnic9InPkt() {
      return this.vnic9InPkt;
   }

   public void setVnic9InPkt(List<DashboardStat> vnic9InPkt) {
      this.vnic9InPkt = vnic9InPkt;
   }

   public List<DashboardStat> getVnic4InByte() {
      return this.vnic4InByte;
   }

   public void setVnic4InByte(List<DashboardStat> vnic4InByte) {
      this.vnic4InByte = vnic4InByte;
   }

   public List<DashboardStat> getVnic5OutPkt() {
      return this.vnic5OutPkt;
   }

   public void setVnic5OutPkt(List<DashboardStat> vnic5OutPkt) {
      this.vnic5OutPkt = vnic5OutPkt;
   }

   public List<DashboardStat> getVnic2OutPkt() {
      return this.vnic2OutPkt;
   }

   public void setVnic2OutPkt(List<DashboardStat> vnic2OutPkt) {
      this.vnic2OutPkt = vnic2OutPkt;
   }

   public List<DashboardStat> getVnic2InByte() {
      return this.vnic2InByte;
   }

   public void setVnic2InByte(List<DashboardStat> vnic2InByte) {
      this.vnic2InByte = vnic2InByte;
   }

   public List<DashboardStat> getVnic5InPkt() {
      return this.vnic5InPkt;
   }

   public void setVnic5InPkt(List<DashboardStat> vnic5InPkt) {
      this.vnic5InPkt = vnic5InPkt;
   }

   public List<DashboardStat> getVnic7OutPkt() {
      return this.vnic7OutPkt;
   }

   public void setVnic7OutPkt(List<DashboardStat> vnic7OutPkt) {
      this.vnic7OutPkt = vnic7OutPkt;
   }

   public List<DashboardStat> getVnic3OutPkt() {
      return this.vnic3OutPkt;
   }

   public void setVnic3OutPkt(List<DashboardStat> vnic3OutPkt) {
      this.vnic3OutPkt = vnic3OutPkt;
   }

   public List<DashboardStat> getVnic4OutPkt() {
      return this.vnic4OutPkt;
   }

   public void setVnic4OutPkt(List<DashboardStat> vnic4OutPkt) {
      this.vnic4OutPkt = vnic4OutPkt;
   }

   public List<DashboardStat> getVnic4OutByte() {
      return this.vnic4OutByte;
   }

   public void setVnic4OutByte(List<DashboardStat> vnic4OutByte) {
      this.vnic4OutByte = vnic4OutByte;
   }

   public List<DashboardStat> getVnic1InPkt() {
      return this.vnic1InPkt;
   }

   public void setVnic1InPkt(List<DashboardStat> vnic1InPkt) {
      this.vnic1InPkt = vnic1InPkt;
   }

   public List<DashboardStat> getVnic2OutByte() {
      return this.vnic2OutByte;
   }

   public void setVnic2OutByte(List<DashboardStat> vnic2OutByte) {
      this.vnic2OutByte = vnic2OutByte;
   }

   public List<DashboardStat> getVnic6InByte() {
      return this.vnic6InByte;
   }

   public void setVnic6InByte(List<DashboardStat> vnic6InByte) {
      this.vnic6InByte = vnic6InByte;
   }

   public List<DashboardStat> getVnic0InPkt() {
      return this.vnic0InPkt;
   }

   public void setVnic0InPkt(List<DashboardStat> vnic0InPkt) {
      this.vnic0InPkt = vnic0InPkt;
   }

   public List<DashboardStat> getVnic9InByte() {
      return this.vnic9InByte;
   }

   public void setVnic9InByte(List<DashboardStat> vnic9InByte) {
      this.vnic9InByte = vnic9InByte;
   }

   public List<DashboardStat> getVnic7OutByte() {
      return this.vnic7OutByte;
   }

   public void setVnic7OutByte(List<DashboardStat> vnic7OutByte) {
      this.vnic7OutByte = vnic7OutByte;
   }

   public List<DashboardStat> getVnic4InPkt() {
      return this.vnic4InPkt;
   }

   public void setVnic4InPkt(List<DashboardStat> vnic4InPkt) {
      this.vnic4InPkt = vnic4InPkt;
   }

   public List<DashboardStat> getVnic9OutByte() {
      return this.vnic9OutByte;
   }

   public void setVnic9OutByte(List<DashboardStat> vnic9OutByte) {
      this.vnic9OutByte = vnic9OutByte;
   }

   public List<DashboardStat> getVnic8OutByte() {
      return this.vnic8OutByte;
   }

   public void setVnic8OutByte(List<DashboardStat> vnic8OutByte) {
      this.vnic8OutByte = vnic8OutByte;
   }

   public List<DashboardStat> getVnic8InByte() {
      return this.vnic8InByte;
   }

   public void setVnic8InByte(List<DashboardStat> vnic8InByte) {
      this.vnic8InByte = vnic8InByte;
   }

   public List<DashboardStat> getVnic6InPkt() {
      return this.vnic6InPkt;
   }

   public void setVnic6InPkt(List<DashboardStat> vnic6InPkt) {
      this.vnic6InPkt = vnic6InPkt;
   }

   public StructType _getType() {
      return StructDefinitions.interfacesDashboardStats;
   }

   public StructValue _getDataValue() {
      StructValue dataValue = this.__dynamicStructureFields.copy();
      this._updateDataValue(dataValue);
      return dataValue;
   }

   protected void _updateDataValue(StructValue structValue) {
      structValue.setField("vnic_7_in_pkt", BindingsUtil.toDataValue(this.vnic7InPkt, this._getType().getField("vnic_7_in_pkt")));
      structValue.setField("vnic_0_in_byte", BindingsUtil.toDataValue(this.vnic0InByte, this._getType().getField("vnic_0_in_byte")));
      structValue.setField("vnic_8_out_pkt", BindingsUtil.toDataValue(this.vnic8OutPkt, this._getType().getField("vnic_8_out_pkt")));
      structValue.setField("vnic_5_in_byte", BindingsUtil.toDataValue(this.vnic5InByte, this._getType().getField("vnic_5_in_byte")));
      structValue.setField("vnic_2_in_pkt", BindingsUtil.toDataValue(this.vnic2InPkt, this._getType().getField("vnic_2_in_pkt")));
      structValue.setField("vnic_3_in_pkt", BindingsUtil.toDataValue(this.vnic3InPkt, this._getType().getField("vnic_3_in_pkt")));
      structValue.setField("vnic_6_out_byte", BindingsUtil.toDataValue(this.vnic6OutByte, this._getType().getField("vnic_6_out_byte")));
      structValue.setField("vnic_3_in_byte", BindingsUtil.toDataValue(this.vnic3InByte, this._getType().getField("vnic_3_in_byte")));
      structValue.setField("vnic_8_in_pkt", BindingsUtil.toDataValue(this.vnic8InPkt, this._getType().getField("vnic_8_in_pkt")));
      structValue.setField("vnic_1_in_byte", BindingsUtil.toDataValue(this.vnic1InByte, this._getType().getField("vnic_1_in_byte")));
      structValue.setField("vnic_1_out_pkt", BindingsUtil.toDataValue(this.vnic1OutPkt, this._getType().getField("vnic_1_out_pkt")));
      structValue.setField("vnic_5_out_byte", BindingsUtil.toDataValue(this.vnic5OutByte, this._getType().getField("vnic_5_out_byte")));
      structValue.setField("vnic_0_out_pkt", BindingsUtil.toDataValue(this.vnic0OutPkt, this._getType().getField("vnic_0_out_pkt")));
      structValue.setField("vnic_0_out_byte", BindingsUtil.toDataValue(this.vnic0OutByte, this._getType().getField("vnic_0_out_byte")));
      structValue.setField("vnic_6_out_pkt", BindingsUtil.toDataValue(this.vnic6OutPkt, this._getType().getField("vnic_6_out_pkt")));
      structValue.setField("vnic_3_out_byte", BindingsUtil.toDataValue(this.vnic3OutByte, this._getType().getField("vnic_3_out_byte")));
      structValue.setField("vnic_7_in_byte", BindingsUtil.toDataValue(this.vnic7InByte, this._getType().getField("vnic_7_in_byte")));
      structValue.setField("vnic_1_out_byte", BindingsUtil.toDataValue(this.vnic1OutByte, this._getType().getField("vnic_1_out_byte")));
      structValue.setField("vnic_9_out_pkt", BindingsUtil.toDataValue(this.vnic9OutPkt, this._getType().getField("vnic_9_out_pkt")));
      structValue.setField("vnic_9_in_pkt", BindingsUtil.toDataValue(this.vnic9InPkt, this._getType().getField("vnic_9_in_pkt")));
      structValue.setField("vnic_4_in_byte", BindingsUtil.toDataValue(this.vnic4InByte, this._getType().getField("vnic_4_in_byte")));
      structValue.setField("vnic_5_out_pkt", BindingsUtil.toDataValue(this.vnic5OutPkt, this._getType().getField("vnic_5_out_pkt")));
      structValue.setField("vnic_2_out_pkt", BindingsUtil.toDataValue(this.vnic2OutPkt, this._getType().getField("vnic_2_out_pkt")));
      structValue.setField("vnic_2_in_byte", BindingsUtil.toDataValue(this.vnic2InByte, this._getType().getField("vnic_2_in_byte")));
      structValue.setField("vnic_5_in_pkt", BindingsUtil.toDataValue(this.vnic5InPkt, this._getType().getField("vnic_5_in_pkt")));
      structValue.setField("vnic_7_out_pkt", BindingsUtil.toDataValue(this.vnic7OutPkt, this._getType().getField("vnic_7_out_pkt")));
      structValue.setField("vnic_3_out_pkt", BindingsUtil.toDataValue(this.vnic3OutPkt, this._getType().getField("vnic_3_out_pkt")));
      structValue.setField("vnic_4_out_pkt", BindingsUtil.toDataValue(this.vnic4OutPkt, this._getType().getField("vnic_4_out_pkt")));
      structValue.setField("vnic_4_out_byte", BindingsUtil.toDataValue(this.vnic4OutByte, this._getType().getField("vnic_4_out_byte")));
      structValue.setField("vnic_1_in_pkt", BindingsUtil.toDataValue(this.vnic1InPkt, this._getType().getField("vnic_1_in_pkt")));
      structValue.setField("vnic_2_out_byte", BindingsUtil.toDataValue(this.vnic2OutByte, this._getType().getField("vnic_2_out_byte")));
      structValue.setField("vnic_6_in_byte", BindingsUtil.toDataValue(this.vnic6InByte, this._getType().getField("vnic_6_in_byte")));
      structValue.setField("vnic_0_in_pkt", BindingsUtil.toDataValue(this.vnic0InPkt, this._getType().getField("vnic_0_in_pkt")));
      structValue.setField("vnic_9_in_byte", BindingsUtil.toDataValue(this.vnic9InByte, this._getType().getField("vnic_9_in_byte")));
      structValue.setField("vnic_7_out_byte", BindingsUtil.toDataValue(this.vnic7OutByte, this._getType().getField("vnic_7_out_byte")));
      structValue.setField("vnic_4_in_pkt", BindingsUtil.toDataValue(this.vnic4InPkt, this._getType().getField("vnic_4_in_pkt")));
      structValue.setField("vnic_9_out_byte", BindingsUtil.toDataValue(this.vnic9OutByte, this._getType().getField("vnic_9_out_byte")));
      structValue.setField("vnic_8_out_byte", BindingsUtil.toDataValue(this.vnic8OutByte, this._getType().getField("vnic_8_out_byte")));
      structValue.setField("vnic_8_in_byte", BindingsUtil.toDataValue(this.vnic8InByte, this._getType().getField("vnic_8_in_byte")));
      structValue.setField("vnic_6_in_pkt", BindingsUtil.toDataValue(this.vnic6InPkt, this._getType().getField("vnic_6_in_pkt")));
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
      return StructDefinitions.interfacesDashboardStats;
   }

   public String _getCanonicalName() {
      return this.__dynamicStructureFields.getName();
   }

   public static String _getCanonicalTypeName() {
      return _getClassType().getName();
   }

   public static InterfacesDashboardStats _newInstance(StructValue structValue) {
      return new InterfacesDashboardStats(structValue);
   }

   private static StructValue createEmptyStructValue() {
      return new StructValue(StructDefinitions.interfacesDashboardStats.getName());
   }

   public static final class Builder {
      private List<DashboardStat> vnic7InPkt;
      private List<DashboardStat> vnic0InByte;
      private List<DashboardStat> vnic8OutPkt;
      private List<DashboardStat> vnic5InByte;
      private List<DashboardStat> vnic2InPkt;
      private List<DashboardStat> vnic3InPkt;
      private List<DashboardStat> vnic6OutByte;
      private List<DashboardStat> vnic3InByte;
      private List<DashboardStat> vnic8InPkt;
      private List<DashboardStat> vnic1InByte;
      private List<DashboardStat> vnic1OutPkt;
      private List<DashboardStat> vnic5OutByte;
      private List<DashboardStat> vnic0OutPkt;
      private List<DashboardStat> vnic0OutByte;
      private List<DashboardStat> vnic6OutPkt;
      private List<DashboardStat> vnic3OutByte;
      private List<DashboardStat> vnic7InByte;
      private List<DashboardStat> vnic1OutByte;
      private List<DashboardStat> vnic9OutPkt;
      private List<DashboardStat> vnic9InPkt;
      private List<DashboardStat> vnic4InByte;
      private List<DashboardStat> vnic5OutPkt;
      private List<DashboardStat> vnic2OutPkt;
      private List<DashboardStat> vnic2InByte;
      private List<DashboardStat> vnic5InPkt;
      private List<DashboardStat> vnic7OutPkt;
      private List<DashboardStat> vnic3OutPkt;
      private List<DashboardStat> vnic4OutPkt;
      private List<DashboardStat> vnic4OutByte;
      private List<DashboardStat> vnic1InPkt;
      private List<DashboardStat> vnic2OutByte;
      private List<DashboardStat> vnic6InByte;
      private List<DashboardStat> vnic0InPkt;
      private List<DashboardStat> vnic9InByte;
      private List<DashboardStat> vnic7OutByte;
      private List<DashboardStat> vnic4InPkt;
      private List<DashboardStat> vnic9OutByte;
      private List<DashboardStat> vnic8OutByte;
      private List<DashboardStat> vnic8InByte;
      private List<DashboardStat> vnic6InPkt;

      public InterfacesDashboardStats.Builder setVnic7InPkt(List<DashboardStat> vnic7InPkt) {
         this.vnic7InPkt = vnic7InPkt;
         return this;
      }

      public InterfacesDashboardStats.Builder setVnic0InByte(List<DashboardStat> vnic0InByte) {
         this.vnic0InByte = vnic0InByte;
         return this;
      }

      public InterfacesDashboardStats.Builder setVnic8OutPkt(List<DashboardStat> vnic8OutPkt) {
         this.vnic8OutPkt = vnic8OutPkt;
         return this;
      }

      public InterfacesDashboardStats.Builder setVnic5InByte(List<DashboardStat> vnic5InByte) {
         this.vnic5InByte = vnic5InByte;
         return this;
      }

      public InterfacesDashboardStats.Builder setVnic2InPkt(List<DashboardStat> vnic2InPkt) {
         this.vnic2InPkt = vnic2InPkt;
         return this;
      }

      public InterfacesDashboardStats.Builder setVnic3InPkt(List<DashboardStat> vnic3InPkt) {
         this.vnic3InPkt = vnic3InPkt;
         return this;
      }

      public InterfacesDashboardStats.Builder setVnic6OutByte(List<DashboardStat> vnic6OutByte) {
         this.vnic6OutByte = vnic6OutByte;
         return this;
      }

      public InterfacesDashboardStats.Builder setVnic3InByte(List<DashboardStat> vnic3InByte) {
         this.vnic3InByte = vnic3InByte;
         return this;
      }

      public InterfacesDashboardStats.Builder setVnic8InPkt(List<DashboardStat> vnic8InPkt) {
         this.vnic8InPkt = vnic8InPkt;
         return this;
      }

      public InterfacesDashboardStats.Builder setVnic1InByte(List<DashboardStat> vnic1InByte) {
         this.vnic1InByte = vnic1InByte;
         return this;
      }

      public InterfacesDashboardStats.Builder setVnic1OutPkt(List<DashboardStat> vnic1OutPkt) {
         this.vnic1OutPkt = vnic1OutPkt;
         return this;
      }

      public InterfacesDashboardStats.Builder setVnic5OutByte(List<DashboardStat> vnic5OutByte) {
         this.vnic5OutByte = vnic5OutByte;
         return this;
      }

      public InterfacesDashboardStats.Builder setVnic0OutPkt(List<DashboardStat> vnic0OutPkt) {
         this.vnic0OutPkt = vnic0OutPkt;
         return this;
      }

      public InterfacesDashboardStats.Builder setVnic0OutByte(List<DashboardStat> vnic0OutByte) {
         this.vnic0OutByte = vnic0OutByte;
         return this;
      }

      public InterfacesDashboardStats.Builder setVnic6OutPkt(List<DashboardStat> vnic6OutPkt) {
         this.vnic6OutPkt = vnic6OutPkt;
         return this;
      }

      public InterfacesDashboardStats.Builder setVnic3OutByte(List<DashboardStat> vnic3OutByte) {
         this.vnic3OutByte = vnic3OutByte;
         return this;
      }

      public InterfacesDashboardStats.Builder setVnic7InByte(List<DashboardStat> vnic7InByte) {
         this.vnic7InByte = vnic7InByte;
         return this;
      }

      public InterfacesDashboardStats.Builder setVnic1OutByte(List<DashboardStat> vnic1OutByte) {
         this.vnic1OutByte = vnic1OutByte;
         return this;
      }

      public InterfacesDashboardStats.Builder setVnic9OutPkt(List<DashboardStat> vnic9OutPkt) {
         this.vnic9OutPkt = vnic9OutPkt;
         return this;
      }

      public InterfacesDashboardStats.Builder setVnic9InPkt(List<DashboardStat> vnic9InPkt) {
         this.vnic9InPkt = vnic9InPkt;
         return this;
      }

      public InterfacesDashboardStats.Builder setVnic4InByte(List<DashboardStat> vnic4InByte) {
         this.vnic4InByte = vnic4InByte;
         return this;
      }

      public InterfacesDashboardStats.Builder setVnic5OutPkt(List<DashboardStat> vnic5OutPkt) {
         this.vnic5OutPkt = vnic5OutPkt;
         return this;
      }

      public InterfacesDashboardStats.Builder setVnic2OutPkt(List<DashboardStat> vnic2OutPkt) {
         this.vnic2OutPkt = vnic2OutPkt;
         return this;
      }

      public InterfacesDashboardStats.Builder setVnic2InByte(List<DashboardStat> vnic2InByte) {
         this.vnic2InByte = vnic2InByte;
         return this;
      }

      public InterfacesDashboardStats.Builder setVnic5InPkt(List<DashboardStat> vnic5InPkt) {
         this.vnic5InPkt = vnic5InPkt;
         return this;
      }

      public InterfacesDashboardStats.Builder setVnic7OutPkt(List<DashboardStat> vnic7OutPkt) {
         this.vnic7OutPkt = vnic7OutPkt;
         return this;
      }

      public InterfacesDashboardStats.Builder setVnic3OutPkt(List<DashboardStat> vnic3OutPkt) {
         this.vnic3OutPkt = vnic3OutPkt;
         return this;
      }

      public InterfacesDashboardStats.Builder setVnic4OutPkt(List<DashboardStat> vnic4OutPkt) {
         this.vnic4OutPkt = vnic4OutPkt;
         return this;
      }

      public InterfacesDashboardStats.Builder setVnic4OutByte(List<DashboardStat> vnic4OutByte) {
         this.vnic4OutByte = vnic4OutByte;
         return this;
      }

      public InterfacesDashboardStats.Builder setVnic1InPkt(List<DashboardStat> vnic1InPkt) {
         this.vnic1InPkt = vnic1InPkt;
         return this;
      }

      public InterfacesDashboardStats.Builder setVnic2OutByte(List<DashboardStat> vnic2OutByte) {
         this.vnic2OutByte = vnic2OutByte;
         return this;
      }

      public InterfacesDashboardStats.Builder setVnic6InByte(List<DashboardStat> vnic6InByte) {
         this.vnic6InByte = vnic6InByte;
         return this;
      }

      public InterfacesDashboardStats.Builder setVnic0InPkt(List<DashboardStat> vnic0InPkt) {
         this.vnic0InPkt = vnic0InPkt;
         return this;
      }

      public InterfacesDashboardStats.Builder setVnic9InByte(List<DashboardStat> vnic9InByte) {
         this.vnic9InByte = vnic9InByte;
         return this;
      }

      public InterfacesDashboardStats.Builder setVnic7OutByte(List<DashboardStat> vnic7OutByte) {
         this.vnic7OutByte = vnic7OutByte;
         return this;
      }

      public InterfacesDashboardStats.Builder setVnic4InPkt(List<DashboardStat> vnic4InPkt) {
         this.vnic4InPkt = vnic4InPkt;
         return this;
      }

      public InterfacesDashboardStats.Builder setVnic9OutByte(List<DashboardStat> vnic9OutByte) {
         this.vnic9OutByte = vnic9OutByte;
         return this;
      }

      public InterfacesDashboardStats.Builder setVnic8OutByte(List<DashboardStat> vnic8OutByte) {
         this.vnic8OutByte = vnic8OutByte;
         return this;
      }

      public InterfacesDashboardStats.Builder setVnic8InByte(List<DashboardStat> vnic8InByte) {
         this.vnic8InByte = vnic8InByte;
         return this;
      }

      public InterfacesDashboardStats.Builder setVnic6InPkt(List<DashboardStat> vnic6InPkt) {
         this.vnic6InPkt = vnic6InPkt;
         return this;
      }

      public InterfacesDashboardStats build() {
         InterfacesDashboardStats result = new InterfacesDashboardStats();
         result.setVnic7InPkt(this.vnic7InPkt);
         result.setVnic0InByte(this.vnic0InByte);
         result.setVnic8OutPkt(this.vnic8OutPkt);
         result.setVnic5InByte(this.vnic5InByte);
         result.setVnic2InPkt(this.vnic2InPkt);
         result.setVnic3InPkt(this.vnic3InPkt);
         result.setVnic6OutByte(this.vnic6OutByte);
         result.setVnic3InByte(this.vnic3InByte);
         result.setVnic8InPkt(this.vnic8InPkt);
         result.setVnic1InByte(this.vnic1InByte);
         result.setVnic1OutPkt(this.vnic1OutPkt);
         result.setVnic5OutByte(this.vnic5OutByte);
         result.setVnic0OutPkt(this.vnic0OutPkt);
         result.setVnic0OutByte(this.vnic0OutByte);
         result.setVnic6OutPkt(this.vnic6OutPkt);
         result.setVnic3OutByte(this.vnic3OutByte);
         result.setVnic7InByte(this.vnic7InByte);
         result.setVnic1OutByte(this.vnic1OutByte);
         result.setVnic9OutPkt(this.vnic9OutPkt);
         result.setVnic9InPkt(this.vnic9InPkt);
         result.setVnic4InByte(this.vnic4InByte);
         result.setVnic5OutPkt(this.vnic5OutPkt);
         result.setVnic2OutPkt(this.vnic2OutPkt);
         result.setVnic2InByte(this.vnic2InByte);
         result.setVnic5InPkt(this.vnic5InPkt);
         result.setVnic7OutPkt(this.vnic7OutPkt);
         result.setVnic3OutPkt(this.vnic3OutPkt);
         result.setVnic4OutPkt(this.vnic4OutPkt);
         result.setVnic4OutByte(this.vnic4OutByte);
         result.setVnic1InPkt(this.vnic1InPkt);
         result.setVnic2OutByte(this.vnic2OutByte);
         result.setVnic6InByte(this.vnic6InByte);
         result.setVnic0InPkt(this.vnic0InPkt);
         result.setVnic9InByte(this.vnic9InByte);
         result.setVnic7OutByte(this.vnic7OutByte);
         result.setVnic4InPkt(this.vnic4InPkt);
         result.setVnic9OutByte(this.vnic9OutByte);
         result.setVnic8OutByte(this.vnic8OutByte);
         result.setVnic8InByte(this.vnic8InByte);
         result.setVnic6InPkt(this.vnic6InPkt);
         return result;
      }
   }
}
