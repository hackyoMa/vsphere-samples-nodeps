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

public final class Nsxl2vpn implements Serializable, StaticStructure {
   private static final long serialVersionUID = 1L;
   private List<String> listenerIps;
   private Boolean enabled;
   private Sites sites;
   protected final StructValue __dynamicStructureFields;

   public Nsxl2vpn() {
      this(createEmptyStructValue());
   }

   protected Nsxl2vpn(StructValue __dynamicStructureFields) {
      Validate.notNull(__dynamicStructureFields);
      this.__dynamicStructureFields = __dynamicStructureFields;
   }

   public List<String> getListenerIps() {
      return this.listenerIps;
   }

   public void setListenerIps(List<String> listenerIps) {
      this.listenerIps = listenerIps;
   }

   public Boolean getEnabled() {
      return this.enabled;
   }

   public void setEnabled(Boolean enabled) {
      this.enabled = enabled;
   }

   public Sites getSites() {
      return this.sites;
   }

   public void setSites(Sites sites) {
      this.sites = sites;
   }

   public StructType _getType() {
      return StructDefinitions.nsxl2vpn;
   }

   public StructValue _getDataValue() {
      StructValue dataValue = this.__dynamicStructureFields.copy();
      this._updateDataValue(dataValue);
      return dataValue;
   }

   protected void _updateDataValue(StructValue structValue) {
      structValue.setField("listenerIps", BindingsUtil.toDataValue(this.listenerIps, this._getType().getField("listenerIps")));
      structValue.setField("enabled", BindingsUtil.toDataValue(this.enabled, this._getType().getField("enabled")));
      structValue.setField("sites", BindingsUtil.toDataValue(this.sites, this._getType().getField("sites")));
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
      return StructDefinitions.nsxl2vpn;
   }

   public String _getCanonicalName() {
      return this.__dynamicStructureFields.getName();
   }

   public static String _getCanonicalTypeName() {
      return _getClassType().getName();
   }

   public static Nsxl2vpn _newInstance(StructValue structValue) {
      return new Nsxl2vpn(structValue);
   }

   private static StructValue createEmptyStructValue() {
      return new StructValue(StructDefinitions.nsxl2vpn.getName());
   }

   public static final class Builder {
      private List<String> listenerIps;
      private Boolean enabled;
      private Sites sites;

      public Builder(List<String> listenerIps, Sites sites) {
         this.listenerIps = listenerIps;
         this.sites = sites;
      }

      public Nsxl2vpn.Builder setEnabled(Boolean enabled) {
         this.enabled = enabled;
         return this;
      }

      public Nsxl2vpn build() {
         Nsxl2vpn result = new Nsxl2vpn();
         result.setListenerIps(this.listenerIps);
         result.setEnabled(this.enabled);
         result.setSites(this.sites);
         return result;
      }
   }
}
