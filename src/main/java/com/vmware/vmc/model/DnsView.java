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

public final class DnsView implements Serializable, StaticStructure {
   private static final long serialVersionUID = 1L;
   private String name;
   private DnsViewMatch viewMatch;
   private Boolean recursion;
   private String viewId;
   private DnsForwarders forwarders;
   private Boolean enabled;
   protected final StructValue __dynamicStructureFields;

   public DnsView() {
      this(createEmptyStructValue());
   }

   protected DnsView(StructValue __dynamicStructureFields) {
      Validate.notNull(__dynamicStructureFields);
      this.__dynamicStructureFields = __dynamicStructureFields;
   }

   public String getName() {
      return this.name;
   }

   public void setName(String name) {
      this.name = name;
   }

   public DnsViewMatch getViewMatch() {
      return this.viewMatch;
   }

   public void setViewMatch(DnsViewMatch viewMatch) {
      this.viewMatch = viewMatch;
   }

   public Boolean getRecursion() {
      return this.recursion;
   }

   public void setRecursion(Boolean recursion) {
      this.recursion = recursion;
   }

   public String getViewId() {
      return this.viewId;
   }

   public void setViewId(String viewId) {
      this.viewId = viewId;
   }

   public DnsForwarders getForwarders() {
      return this.forwarders;
   }

   public void setForwarders(DnsForwarders forwarders) {
      this.forwarders = forwarders;
   }

   public Boolean getEnabled() {
      return this.enabled;
   }

   public void setEnabled(Boolean enabled) {
      this.enabled = enabled;
   }

   public StructType _getType() {
      return StructDefinitions.dnsView;
   }

   public StructValue _getDataValue() {
      StructValue dataValue = this.__dynamicStructureFields.copy();
      this._updateDataValue(dataValue);
      return dataValue;
   }

   protected void _updateDataValue(StructValue structValue) {
      structValue.setField("name", BindingsUtil.toDataValue(this.name, this._getType().getField("name")));
      structValue.setField("viewMatch", BindingsUtil.toDataValue(this.viewMatch, this._getType().getField("viewMatch")));
      structValue.setField("recursion", BindingsUtil.toDataValue(this.recursion, this._getType().getField("recursion")));
      structValue.setField("viewId", BindingsUtil.toDataValue(this.viewId, this._getType().getField("viewId")));
      structValue.setField("forwarders", BindingsUtil.toDataValue(this.forwarders, this._getType().getField("forwarders")));
      structValue.setField("enabled", BindingsUtil.toDataValue(this.enabled, this._getType().getField("enabled")));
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
      return StructDefinitions.dnsView;
   }

   public String _getCanonicalName() {
      return this.__dynamicStructureFields.getName();
   }

   public static String _getCanonicalTypeName() {
      return _getClassType().getName();
   }

   public static DnsView _newInstance(StructValue structValue) {
      return new DnsView(structValue);
   }

   private static StructValue createEmptyStructValue() {
      return new StructValue(StructDefinitions.dnsView.getName());
   }

   public static final class Builder {
      private String name;
      private DnsViewMatch viewMatch;
      private Boolean recursion;
      private String viewId;
      private DnsForwarders forwarders;
      private Boolean enabled;

      public Builder(String name) {
         this.name = name;
      }

      public DnsView.Builder setViewMatch(DnsViewMatch viewMatch) {
         this.viewMatch = viewMatch;
         return this;
      }

      public DnsView.Builder setRecursion(Boolean recursion) {
         this.recursion = recursion;
         return this;
      }

      public DnsView.Builder setViewId(String viewId) {
         this.viewId = viewId;
         return this;
      }

      public DnsView.Builder setForwarders(DnsForwarders forwarders) {
         this.forwarders = forwarders;
         return this;
      }

      public DnsView.Builder setEnabled(Boolean enabled) {
         this.enabled = enabled;
         return this;
      }

      public DnsView build() {
         DnsView result = new DnsView();
         result.setName(this.name);
         result.setViewMatch(this.viewMatch);
         result.setRecursion(this.recursion);
         result.setViewId(this.viewId);
         result.setForwarders(this.forwarders);
         result.setEnabled(this.enabled);
         return result;
      }
   }
}
