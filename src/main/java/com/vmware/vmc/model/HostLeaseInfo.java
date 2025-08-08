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

public final class HostLeaseInfo implements Serializable, StaticStructure {
   private static final long serialVersionUID = 1L;
   private String macAddress;
   private String ends;
   private String abandoned;
   private String cltt;
   private String clientHostname;
   private String starts;
   private String bindingState;
   private String hardwareType;
   private String tsfp;
   private String uid;
   private String nextBindingState;
   private String ipAddress;
   private String tstp;
   protected final StructValue __dynamicStructureFields;

   public HostLeaseInfo() {
      this(createEmptyStructValue());
   }

   protected HostLeaseInfo(StructValue __dynamicStructureFields) {
      Validate.notNull(__dynamicStructureFields);
      this.__dynamicStructureFields = __dynamicStructureFields;
   }

   public String getMacAddress() {
      return this.macAddress;
   }

   public void setMacAddress(String macAddress) {
      this.macAddress = macAddress;
   }

   public String getEnds() {
      return this.ends;
   }

   public void setEnds(String ends) {
      this.ends = ends;
   }

   public String getAbandoned() {
      return this.abandoned;
   }

   public void setAbandoned(String abandoned) {
      this.abandoned = abandoned;
   }

   public String getCltt() {
      return this.cltt;
   }

   public void setCltt(String cltt) {
      this.cltt = cltt;
   }

   public String getClientHostname() {
      return this.clientHostname;
   }

   public void setClientHostname(String clientHostname) {
      this.clientHostname = clientHostname;
   }

   public String getStarts() {
      return this.starts;
   }

   public void setStarts(String starts) {
      this.starts = starts;
   }

   public String getBindingState() {
      return this.bindingState;
   }

   public void setBindingState(String bindingState) {
      this.bindingState = bindingState;
   }

   public String getHardwareType() {
      return this.hardwareType;
   }

   public void setHardwareType(String hardwareType) {
      this.hardwareType = hardwareType;
   }

   public String getTsfp() {
      return this.tsfp;
   }

   public void setTsfp(String tsfp) {
      this.tsfp = tsfp;
   }

   public String getUid() {
      return this.uid;
   }

   public void setUid(String uid) {
      this.uid = uid;
   }

   public String getNextBindingState() {
      return this.nextBindingState;
   }

   public void setNextBindingState(String nextBindingState) {
      this.nextBindingState = nextBindingState;
   }

   public String getIpAddress() {
      return this.ipAddress;
   }

   public void setIpAddress(String ipAddress) {
      this.ipAddress = ipAddress;
   }

   public String getTstp() {
      return this.tstp;
   }

   public void setTstp(String tstp) {
      this.tstp = tstp;
   }

   public StructType _getType() {
      return StructDefinitions.hostLeaseInfo;
   }

   public StructValue _getDataValue() {
      StructValue dataValue = this.__dynamicStructureFields.copy();
      this._updateDataValue(dataValue);
      return dataValue;
   }

   protected void _updateDataValue(StructValue structValue) {
      structValue.setField("macAddress", BindingsUtil.toDataValue(this.macAddress, this._getType().getField("macAddress")));
      structValue.setField("ends", BindingsUtil.toDataValue(this.ends, this._getType().getField("ends")));
      structValue.setField("abandoned", BindingsUtil.toDataValue(this.abandoned, this._getType().getField("abandoned")));
      structValue.setField("cltt", BindingsUtil.toDataValue(this.cltt, this._getType().getField("cltt")));
      structValue.setField("clientHostname", BindingsUtil.toDataValue(this.clientHostname, this._getType().getField("clientHostname")));
      structValue.setField("starts", BindingsUtil.toDataValue(this.starts, this._getType().getField("starts")));
      structValue.setField("bindingState", BindingsUtil.toDataValue(this.bindingState, this._getType().getField("bindingState")));
      structValue.setField("hardwareType", BindingsUtil.toDataValue(this.hardwareType, this._getType().getField("hardwareType")));
      structValue.setField("tsfp", BindingsUtil.toDataValue(this.tsfp, this._getType().getField("tsfp")));
      structValue.setField("uid", BindingsUtil.toDataValue(this.uid, this._getType().getField("uid")));
      structValue.setField("nextBindingState", BindingsUtil.toDataValue(this.nextBindingState, this._getType().getField("nextBindingState")));
      structValue.setField("ipAddress", BindingsUtil.toDataValue(this.ipAddress, this._getType().getField("ipAddress")));
      structValue.setField("tstp", BindingsUtil.toDataValue(this.tstp, this._getType().getField("tstp")));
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
      return StructDefinitions.hostLeaseInfo;
   }

   public String _getCanonicalName() {
      return this.__dynamicStructureFields.getName();
   }

   public static String _getCanonicalTypeName() {
      return _getClassType().getName();
   }

   public static HostLeaseInfo _newInstance(StructValue structValue) {
      return new HostLeaseInfo(structValue);
   }

   private static StructValue createEmptyStructValue() {
      return new StructValue(StructDefinitions.hostLeaseInfo.getName());
   }

   public static final class Builder {
      private String macAddress;
      private String ends;
      private String abandoned;
      private String cltt;
      private String clientHostname;
      private String starts;
      private String bindingState;
      private String hardwareType;
      private String tsfp;
      private String uid;
      private String nextBindingState;
      private String ipAddress;
      private String tstp;

      public HostLeaseInfo.Builder setMacAddress(String macAddress) {
         this.macAddress = macAddress;
         return this;
      }

      public HostLeaseInfo.Builder setEnds(String ends) {
         this.ends = ends;
         return this;
      }

      public HostLeaseInfo.Builder setAbandoned(String abandoned) {
         this.abandoned = abandoned;
         return this;
      }

      public HostLeaseInfo.Builder setCltt(String cltt) {
         this.cltt = cltt;
         return this;
      }

      public HostLeaseInfo.Builder setClientHostname(String clientHostname) {
         this.clientHostname = clientHostname;
         return this;
      }

      public HostLeaseInfo.Builder setStarts(String starts) {
         this.starts = starts;
         return this;
      }

      public HostLeaseInfo.Builder setBindingState(String bindingState) {
         this.bindingState = bindingState;
         return this;
      }

      public HostLeaseInfo.Builder setHardwareType(String hardwareType) {
         this.hardwareType = hardwareType;
         return this;
      }

      public HostLeaseInfo.Builder setTsfp(String tsfp) {
         this.tsfp = tsfp;
         return this;
      }

      public HostLeaseInfo.Builder setUid(String uid) {
         this.uid = uid;
         return this;
      }

      public HostLeaseInfo.Builder setNextBindingState(String nextBindingState) {
         this.nextBindingState = nextBindingState;
         return this;
      }

      public HostLeaseInfo.Builder setIpAddress(String ipAddress) {
         this.ipAddress = ipAddress;
         return this;
      }

      public HostLeaseInfo.Builder setTstp(String tstp) {
         this.tstp = tstp;
         return this;
      }

      public HostLeaseInfo build() {
         HostLeaseInfo result = new HostLeaseInfo();
         result.setMacAddress(this.macAddress);
         result.setEnds(this.ends);
         result.setAbandoned(this.abandoned);
         result.setCltt(this.cltt);
         result.setClientHostname(this.clientHostname);
         result.setStarts(this.starts);
         result.setBindingState(this.bindingState);
         result.setHardwareType(this.hardwareType);
         result.setTsfp(this.tsfp);
         result.setUid(this.uid);
         result.setNextBindingState(this.nextBindingState);
         result.setIpAddress(this.ipAddress);
         result.setTstp(this.tstp);
         return result;
      }
   }
}
