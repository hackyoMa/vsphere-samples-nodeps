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

public final class DnsStatusAndStats implements Serializable, StaticStructure {
   private static final long serialVersionUID = 1L;
   private Long timeStamp;
   private Requests requests;
   private DnsResponseStats responses;
   private Long cachedDBRRSet;
   protected final StructValue __dynamicStructureFields;

   public DnsStatusAndStats() {
      this(createEmptyStructValue());
   }

   protected DnsStatusAndStats(StructValue __dynamicStructureFields) {
      Validate.notNull(__dynamicStructureFields);
      this.__dynamicStructureFields = __dynamicStructureFields;
   }

   public Long getTimeStamp() {
      return this.timeStamp;
   }

   public void setTimeStamp(Long timeStamp) {
      this.timeStamp = timeStamp;
   }

   public Requests getRequests() {
      return this.requests;
   }

   public void setRequests(Requests requests) {
      this.requests = requests;
   }

   public DnsResponseStats getResponses() {
      return this.responses;
   }

   public void setResponses(DnsResponseStats responses) {
      this.responses = responses;
   }

   public Long getCachedDBRRSet() {
      return this.cachedDBRRSet;
   }

   public void setCachedDBRRSet(Long cachedDBRRSet) {
      this.cachedDBRRSet = cachedDBRRSet;
   }

   public StructType _getType() {
      return StructDefinitions.dnsStatusAndStats;
   }

   public StructValue _getDataValue() {
      StructValue dataValue = this.__dynamicStructureFields.copy();
      this._updateDataValue(dataValue);
      return dataValue;
   }

   protected void _updateDataValue(StructValue structValue) {
      structValue.setField("timeStamp", BindingsUtil.toDataValue(this.timeStamp, this._getType().getField("timeStamp")));
      structValue.setField("requests", BindingsUtil.toDataValue(this.requests, this._getType().getField("requests")));
      structValue.setField("responses", BindingsUtil.toDataValue(this.responses, this._getType().getField("responses")));
      structValue.setField("cachedDBRRSet", BindingsUtil.toDataValue(this.cachedDBRRSet, this._getType().getField("cachedDBRRSet")));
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
      return StructDefinitions.dnsStatusAndStats;
   }

   public String _getCanonicalName() {
      return this.__dynamicStructureFields.getName();
   }

   public static String _getCanonicalTypeName() {
      return _getClassType().getName();
   }

   public static DnsStatusAndStats _newInstance(StructValue structValue) {
      return new DnsStatusAndStats(structValue);
   }

   private static StructValue createEmptyStructValue() {
      return new StructValue(StructDefinitions.dnsStatusAndStats.getName());
   }

   public static final class Builder {
      private Long timeStamp;
      private Requests requests;
      private DnsResponseStats responses;
      private Long cachedDBRRSet;

      public DnsStatusAndStats.Builder setTimeStamp(Long timeStamp) {
         this.timeStamp = timeStamp;
         return this;
      }

      public DnsStatusAndStats.Builder setRequests(Requests requests) {
         this.requests = requests;
         return this;
      }

      public DnsStatusAndStats.Builder setResponses(DnsResponseStats responses) {
         this.responses = responses;
         return this;
      }

      public DnsStatusAndStats.Builder setCachedDBRRSet(Long cachedDBRRSet) {
         this.cachedDBRRSet = cachedDBRRSet;
         return this;
      }

      public DnsStatusAndStats build() {
         DnsStatusAndStats result = new DnsStatusAndStats();
         result.setTimeStamp(this.timeStamp);
         result.setRequests(this.requests);
         result.setResponses(this.responses);
         result.setCachedDBRRSet(this.cachedDBRRSet);
         return result;
      }
   }
}
