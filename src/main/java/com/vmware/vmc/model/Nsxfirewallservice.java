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

public final class Nsxfirewallservice implements Serializable, StaticStructure {
   private static final long serialVersionUID = 1L;
   private List<String> sourcePort;
   private String protocol;
   private List<String> port;
   private String icmpType;
   protected final StructValue __dynamicStructureFields;

   public Nsxfirewallservice() {
      this(createEmptyStructValue());
   }

   protected Nsxfirewallservice(StructValue __dynamicStructureFields) {
      Validate.notNull(__dynamicStructureFields);
      this.__dynamicStructureFields = __dynamicStructureFields;
   }

   public List<String> getSourcePort() {
      return this.sourcePort;
   }

   public void setSourcePort(List<String> sourcePort) {
      this.sourcePort = sourcePort;
   }

   public String getProtocol() {
      return this.protocol;
   }

   public void setProtocol(String protocol) {
      this.protocol = protocol;
   }

   public List<String> getPort() {
      return this.port;
   }

   public void setPort(List<String> port) {
      this.port = port;
   }

   public String getIcmpType() {
      return this.icmpType;
   }

   public void setIcmpType(String icmpType) {
      this.icmpType = icmpType;
   }

   public StructType _getType() {
      return StructDefinitions.nsxfirewallservice;
   }

   public StructValue _getDataValue() {
      StructValue dataValue = this.__dynamicStructureFields.copy();
      this._updateDataValue(dataValue);
      return dataValue;
   }

   protected void _updateDataValue(StructValue structValue) {
      structValue.setField("sourcePort", BindingsUtil.toDataValue(this.sourcePort, this._getType().getField("sourcePort")));
      structValue.setField("protocol", BindingsUtil.toDataValue(this.protocol, this._getType().getField("protocol")));
      structValue.setField("port", BindingsUtil.toDataValue(this.port, this._getType().getField("port")));
      structValue.setField("icmpType", BindingsUtil.toDataValue(this.icmpType, this._getType().getField("icmpType")));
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
      return StructDefinitions.nsxfirewallservice;
   }

   public String _getCanonicalName() {
      return this.__dynamicStructureFields.getName();
   }

   public static String _getCanonicalTypeName() {
      return _getClassType().getName();
   }

   public static Nsxfirewallservice _newInstance(StructValue structValue) {
      return new Nsxfirewallservice(structValue);
   }

   private static StructValue createEmptyStructValue() {
      return new StructValue(StructDefinitions.nsxfirewallservice.getName());
   }

   public static final class Builder {
      private List<String> sourcePort;
      private String protocol;
      private List<String> port;
      private String icmpType;

      public Nsxfirewallservice.Builder setSourcePort(List<String> sourcePort) {
         this.sourcePort = sourcePort;
         return this;
      }

      public Nsxfirewallservice.Builder setProtocol(String protocol) {
         this.protocol = protocol;
         return this;
      }

      public Nsxfirewallservice.Builder setPort(List<String> port) {
         this.port = port;
         return this;
      }

      public Nsxfirewallservice.Builder setIcmpType(String icmpType) {
         this.icmpType = icmpType;
         return this;
      }

      public Nsxfirewallservice build() {
         Nsxfirewallservice result = new Nsxfirewallservice();
         result.setSourcePort(this.sourcePort);
         result.setProtocol(this.protocol);
         result.setPort(this.port);
         result.setIcmpType(this.icmpType);
         return result;
      }
   }
}
