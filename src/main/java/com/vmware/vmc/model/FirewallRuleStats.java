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

public final class FirewallRuleStats implements Serializable, StaticStructure {
   private static final long serialVersionUID = 1L;
   private Long timestamp;
   private Long connectionCount;
   private Long byteCount;
   private Long packetCount;
   protected final StructValue __dynamicStructureFields;

   public FirewallRuleStats() {
      this(createEmptyStructValue());
   }

   protected FirewallRuleStats(StructValue __dynamicStructureFields) {
      Validate.notNull(__dynamicStructureFields);
      this.__dynamicStructureFields = __dynamicStructureFields;
   }

   public Long getTimestamp() {
      return this.timestamp;
   }

   public void setTimestamp(Long timestamp) {
      this.timestamp = timestamp;
   }

   public Long getConnectionCount() {
      return this.connectionCount;
   }

   public void setConnectionCount(Long connectionCount) {
      this.connectionCount = connectionCount;
   }

   public Long getByteCount() {
      return this.byteCount;
   }

   public void setByteCount(Long byteCount) {
      this.byteCount = byteCount;
   }

   public Long getPacketCount() {
      return this.packetCount;
   }

   public void setPacketCount(Long packetCount) {
      this.packetCount = packetCount;
   }

   public StructType _getType() {
      return StructDefinitions.firewallRuleStats;
   }

   public StructValue _getDataValue() {
      StructValue dataValue = this.__dynamicStructureFields.copy();
      this._updateDataValue(dataValue);
      return dataValue;
   }

   protected void _updateDataValue(StructValue structValue) {
      structValue.setField("timestamp", BindingsUtil.toDataValue(this.timestamp, this._getType().getField("timestamp")));
      structValue.setField("connectionCount", BindingsUtil.toDataValue(this.connectionCount, this._getType().getField("connectionCount")));
      structValue.setField("byteCount", BindingsUtil.toDataValue(this.byteCount, this._getType().getField("byteCount")));
      structValue.setField("packetCount", BindingsUtil.toDataValue(this.packetCount, this._getType().getField("packetCount")));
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
      return StructDefinitions.firewallRuleStats;
   }

   public String _getCanonicalName() {
      return this.__dynamicStructureFields.getName();
   }

   public static String _getCanonicalTypeName() {
      return _getClassType().getName();
   }

   public static FirewallRuleStats _newInstance(StructValue structValue) {
      return new FirewallRuleStats(structValue);
   }

   private static StructValue createEmptyStructValue() {
      return new StructValue(StructDefinitions.firewallRuleStats.getName());
   }

   public static final class Builder {
      private Long timestamp;
      private Long connectionCount;
      private Long byteCount;
      private Long packetCount;

      public FirewallRuleStats.Builder setTimestamp(Long timestamp) {
         this.timestamp = timestamp;
         return this;
      }

      public FirewallRuleStats.Builder setConnectionCount(Long connectionCount) {
         this.connectionCount = connectionCount;
         return this;
      }

      public FirewallRuleStats.Builder setByteCount(Long byteCount) {
         this.byteCount = byteCount;
         return this;
      }

      public FirewallRuleStats.Builder setPacketCount(Long packetCount) {
         this.packetCount = packetCount;
         return this;
      }

      public FirewallRuleStats build() {
         FirewallRuleStats result = new FirewallRuleStats();
         result.setTimestamp(this.timestamp);
         result.setConnectionCount(this.connectionCount);
         result.setByteCount(this.byteCount);
         result.setPacketCount(this.packetCount);
         return result;
      }
   }
}
