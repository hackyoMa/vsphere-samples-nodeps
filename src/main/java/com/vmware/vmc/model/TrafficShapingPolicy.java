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

public final class TrafficShapingPolicy implements Serializable, StaticStructure {
   private static final long serialVersionUID = 1L;
   private Long burstSize;
   private Long averageBandwidth;
   private Long peakBandwidth;
   private Boolean enabled;
   private Boolean inherited;
   protected final StructValue __dynamicStructureFields;

   public TrafficShapingPolicy() {
      this(createEmptyStructValue());
   }

   protected TrafficShapingPolicy(StructValue __dynamicStructureFields) {
      Validate.notNull(__dynamicStructureFields);
      this.__dynamicStructureFields = __dynamicStructureFields;
   }

   public Long getBurstSize() {
      return this.burstSize;
   }

   public void setBurstSize(Long burstSize) {
      this.burstSize = burstSize;
   }

   public Long getAverageBandwidth() {
      return this.averageBandwidth;
   }

   public void setAverageBandwidth(Long averageBandwidth) {
      this.averageBandwidth = averageBandwidth;
   }

   public Long getPeakBandwidth() {
      return this.peakBandwidth;
   }

   public void setPeakBandwidth(Long peakBandwidth) {
      this.peakBandwidth = peakBandwidth;
   }

   public Boolean getEnabled() {
      return this.enabled;
   }

   public void setEnabled(Boolean enabled) {
      this.enabled = enabled;
   }

   public Boolean getInherited() {
      return this.inherited;
   }

   public void setInherited(Boolean inherited) {
      this.inherited = inherited;
   }

   public StructType _getType() {
      return StructDefinitions.trafficShapingPolicy;
   }

   public StructValue _getDataValue() {
      StructValue dataValue = this.__dynamicStructureFields.copy();
      this._updateDataValue(dataValue);
      return dataValue;
   }

   protected void _updateDataValue(StructValue structValue) {
      structValue.setField("burstSize", BindingsUtil.toDataValue(this.burstSize, this._getType().getField("burstSize")));
      structValue.setField("averageBandwidth", BindingsUtil.toDataValue(this.averageBandwidth, this._getType().getField("averageBandwidth")));
      structValue.setField("peakBandwidth", BindingsUtil.toDataValue(this.peakBandwidth, this._getType().getField("peakBandwidth")));
      structValue.setField("enabled", BindingsUtil.toDataValue(this.enabled, this._getType().getField("enabled")));
      structValue.setField("inherited", BindingsUtil.toDataValue(this.inherited, this._getType().getField("inherited")));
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
      return StructDefinitions.trafficShapingPolicy;
   }

   public String _getCanonicalName() {
      return this.__dynamicStructureFields.getName();
   }

   public static String _getCanonicalTypeName() {
      return _getClassType().getName();
   }

   public static TrafficShapingPolicy _newInstance(StructValue structValue) {
      return new TrafficShapingPolicy(structValue);
   }

   private static StructValue createEmptyStructValue() {
      return new StructValue(StructDefinitions.trafficShapingPolicy.getName());
   }

   public static final class Builder {
      private Long burstSize;
      private Long averageBandwidth;
      private Long peakBandwidth;
      private Boolean enabled;
      private Boolean inherited;

      public TrafficShapingPolicy.Builder setBurstSize(Long burstSize) {
         this.burstSize = burstSize;
         return this;
      }

      public TrafficShapingPolicy.Builder setAverageBandwidth(Long averageBandwidth) {
         this.averageBandwidth = averageBandwidth;
         return this;
      }

      public TrafficShapingPolicy.Builder setPeakBandwidth(Long peakBandwidth) {
         this.peakBandwidth = peakBandwidth;
         return this;
      }

      public TrafficShapingPolicy.Builder setEnabled(Boolean enabled) {
         this.enabled = enabled;
         return this;
      }

      public TrafficShapingPolicy.Builder setInherited(Boolean inherited) {
         this.inherited = inherited;
         return this;
      }

      public TrafficShapingPolicy build() {
         TrafficShapingPolicy result = new TrafficShapingPolicy();
         result.setBurstSize(this.burstSize);
         result.setAverageBandwidth(this.averageBandwidth);
         result.setPeakBandwidth(this.peakBandwidth);
         result.setEnabled(this.enabled);
         result.setInherited(this.inherited);
         return result;
      }
   }
}
