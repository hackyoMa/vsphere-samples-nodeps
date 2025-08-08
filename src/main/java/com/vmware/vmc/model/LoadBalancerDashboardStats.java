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

public final class LoadBalancerDashboardStats implements Serializable, StaticStructure {
   private static final long serialVersionUID = 1L;
   private List<DashboardStat> lbBpsIn;
   private List<DashboardStat> lbHttpReqs;
   private List<DashboardStat> lbBpsOut;
   private List<DashboardStat> lbSessions;
   protected final StructValue __dynamicStructureFields;

   public LoadBalancerDashboardStats() {
      this(createEmptyStructValue());
   }

   protected LoadBalancerDashboardStats(StructValue __dynamicStructureFields) {
      Validate.notNull(__dynamicStructureFields);
      this.__dynamicStructureFields = __dynamicStructureFields;
   }

   public List<DashboardStat> getLbBpsIn() {
      return this.lbBpsIn;
   }

   public void setLbBpsIn(List<DashboardStat> lbBpsIn) {
      this.lbBpsIn = lbBpsIn;
   }

   public List<DashboardStat> getLbHttpReqs() {
      return this.lbHttpReqs;
   }

   public void setLbHttpReqs(List<DashboardStat> lbHttpReqs) {
      this.lbHttpReqs = lbHttpReqs;
   }

   public List<DashboardStat> getLbBpsOut() {
      return this.lbBpsOut;
   }

   public void setLbBpsOut(List<DashboardStat> lbBpsOut) {
      this.lbBpsOut = lbBpsOut;
   }

   public List<DashboardStat> getLbSessions() {
      return this.lbSessions;
   }

   public void setLbSessions(List<DashboardStat> lbSessions) {
      this.lbSessions = lbSessions;
   }

   public StructType _getType() {
      return StructDefinitions.loadBalancerDashboardStats;
   }

   public StructValue _getDataValue() {
      StructValue dataValue = this.__dynamicStructureFields.copy();
      this._updateDataValue(dataValue);
      return dataValue;
   }

   protected void _updateDataValue(StructValue structValue) {
      structValue.setField("lbBpsIn", BindingsUtil.toDataValue(this.lbBpsIn, this._getType().getField("lbBpsIn")));
      structValue.setField("lbHttpReqs", BindingsUtil.toDataValue(this.lbHttpReqs, this._getType().getField("lbHttpReqs")));
      structValue.setField("lbBpsOut", BindingsUtil.toDataValue(this.lbBpsOut, this._getType().getField("lbBpsOut")));
      structValue.setField("lbSessions", BindingsUtil.toDataValue(this.lbSessions, this._getType().getField("lbSessions")));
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
      return StructDefinitions.loadBalancerDashboardStats;
   }

   public String _getCanonicalName() {
      return this.__dynamicStructureFields.getName();
   }

   public static String _getCanonicalTypeName() {
      return _getClassType().getName();
   }

   public static LoadBalancerDashboardStats _newInstance(StructValue structValue) {
      return new LoadBalancerDashboardStats(structValue);
   }

   private static StructValue createEmptyStructValue() {
      return new StructValue(StructDefinitions.loadBalancerDashboardStats.getName());
   }

   public static final class Builder {
      private List<DashboardStat> lbBpsIn;
      private List<DashboardStat> lbHttpReqs;
      private List<DashboardStat> lbBpsOut;
      private List<DashboardStat> lbSessions;

      public LoadBalancerDashboardStats.Builder setLbBpsIn(List<DashboardStat> lbBpsIn) {
         this.lbBpsIn = lbBpsIn;
         return this;
      }

      public LoadBalancerDashboardStats.Builder setLbHttpReqs(List<DashboardStat> lbHttpReqs) {
         this.lbHttpReqs = lbHttpReqs;
         return this;
      }

      public LoadBalancerDashboardStats.Builder setLbBpsOut(List<DashboardStat> lbBpsOut) {
         this.lbBpsOut = lbBpsOut;
         return this;
      }

      public LoadBalancerDashboardStats.Builder setLbSessions(List<DashboardStat> lbSessions) {
         this.lbSessions = lbSessions;
         return this;
      }

      public LoadBalancerDashboardStats build() {
         LoadBalancerDashboardStats result = new LoadBalancerDashboardStats();
         result.setLbBpsIn(this.lbBpsIn);
         result.setLbHttpReqs(this.lbHttpReqs);
         result.setLbBpsOut(this.lbBpsOut);
         result.setLbSessions(this.lbSessions);
         return result;
      }
   }
}
