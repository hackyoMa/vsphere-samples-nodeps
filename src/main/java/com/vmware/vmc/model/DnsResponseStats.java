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

public final class DnsResponseStats implements Serializable, StaticStructure {
   private static final long serialVersionUID = 1L;
   private Long total;
   private Long formErr;
   private Long nxDomain;
   private Long success;
   private Long serverFail;
   private Long nxrrset;
   private Long others;
   protected final StructValue __dynamicStructureFields;

   public DnsResponseStats() {
      this(createEmptyStructValue());
   }

   protected DnsResponseStats(StructValue __dynamicStructureFields) {
      Validate.notNull(__dynamicStructureFields);
      this.__dynamicStructureFields = __dynamicStructureFields;
   }

   public Long getTotal() {
      return this.total;
   }

   public void setTotal(Long total) {
      this.total = total;
   }

   public Long getFormErr() {
      return this.formErr;
   }

   public void setFormErr(Long formErr) {
      this.formErr = formErr;
   }

   public Long getNxDomain() {
      return this.nxDomain;
   }

   public void setNxDomain(Long nxDomain) {
      this.nxDomain = nxDomain;
   }

   public Long getSuccess() {
      return this.success;
   }

   public void setSuccess(Long success) {
      this.success = success;
   }

   public Long getServerFail() {
      return this.serverFail;
   }

   public void setServerFail(Long serverFail) {
      this.serverFail = serverFail;
   }

   public Long getNxrrset() {
      return this.nxrrset;
   }

   public void setNxrrset(Long nxrrset) {
      this.nxrrset = nxrrset;
   }

   public Long getOthers() {
      return this.others;
   }

   public void setOthers(Long others) {
      this.others = others;
   }

   public StructType _getType() {
      return StructDefinitions.dnsResponseStats;
   }

   public StructValue _getDataValue() {
      StructValue dataValue = this.__dynamicStructureFields.copy();
      this._updateDataValue(dataValue);
      return dataValue;
   }

   protected void _updateDataValue(StructValue structValue) {
      structValue.setField("total", BindingsUtil.toDataValue(this.total, this._getType().getField("total")));
      structValue.setField("formErr", BindingsUtil.toDataValue(this.formErr, this._getType().getField("formErr")));
      structValue.setField("nxDomain", BindingsUtil.toDataValue(this.nxDomain, this._getType().getField("nxDomain")));
      structValue.setField("success", BindingsUtil.toDataValue(this.success, this._getType().getField("success")));
      structValue.setField("serverFail", BindingsUtil.toDataValue(this.serverFail, this._getType().getField("serverFail")));
      structValue.setField("nxrrset", BindingsUtil.toDataValue(this.nxrrset, this._getType().getField("nxrrset")));
      structValue.setField("others", BindingsUtil.toDataValue(this.others, this._getType().getField("others")));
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
      return StructDefinitions.dnsResponseStats;
   }

   public String _getCanonicalName() {
      return this.__dynamicStructureFields.getName();
   }

   public static String _getCanonicalTypeName() {
      return _getClassType().getName();
   }

   public static DnsResponseStats _newInstance(StructValue structValue) {
      return new DnsResponseStats(structValue);
   }

   private static StructValue createEmptyStructValue() {
      return new StructValue(StructDefinitions.dnsResponseStats.getName());
   }

   public static final class Builder {
      private Long total;
      private Long formErr;
      private Long nxDomain;
      private Long success;
      private Long serverFail;
      private Long nxrrset;
      private Long others;

      public DnsResponseStats.Builder setTotal(Long total) {
         this.total = total;
         return this;
      }

      public DnsResponseStats.Builder setFormErr(Long formErr) {
         this.formErr = formErr;
         return this;
      }

      public DnsResponseStats.Builder setNxDomain(Long nxDomain) {
         this.nxDomain = nxDomain;
         return this;
      }

      public DnsResponseStats.Builder setSuccess(Long success) {
         this.success = success;
         return this;
      }

      public DnsResponseStats.Builder setServerFail(Long serverFail) {
         this.serverFail = serverFail;
         return this;
      }

      public DnsResponseStats.Builder setNxrrset(Long nxrrset) {
         this.nxrrset = nxrrset;
         return this;
      }

      public DnsResponseStats.Builder setOthers(Long others) {
         this.others = others;
         return this;
      }

      public DnsResponseStats build() {
         DnsResponseStats result = new DnsResponseStats();
         result.setTotal(this.total);
         result.setFormErr(this.formErr);
         result.setNxDomain(this.nxDomain);
         result.setSuccess(this.success);
         result.setServerFail(this.serverFail);
         result.setNxrrset(this.nxrrset);
         result.setOthers(this.others);
         return result;
      }
   }
}
