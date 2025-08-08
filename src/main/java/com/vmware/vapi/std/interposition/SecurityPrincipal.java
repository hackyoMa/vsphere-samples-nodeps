package com.vmware.vapi.std.interposition;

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

public final class SecurityPrincipal implements Serializable, StaticStructure {
   private static final long serialVersionUID = 1L;
   private String name;
   private String domain;
   protected final StructValue __dynamicStructureFields;

   public SecurityPrincipal(String name, String domain) {
      this(createEmptyStructValue(), name, domain);
   }

   public SecurityPrincipal() {
      this(createEmptyStructValue());
   }

   protected SecurityPrincipal(StructValue __dynamicStructureFields) {
      Validate.notNull(__dynamicStructureFields);
      this.__dynamicStructureFields = __dynamicStructureFields;
   }

   protected SecurityPrincipal(StructValue __dynamicStructureFields, String name, String domain) {
      this(__dynamicStructureFields);
      this.name = name;
      this.domain = domain;
   }

   public String getName() {
      return this.name;
   }

   public void setName(String name) {
      this.name = name;
   }

   public String getDomain() {
      return this.domain;
   }

   public void setDomain(String domain) {
      this.domain = domain;
   }

   public StructType _getType() {
      return StructDefinitions.securityPrincipal;
   }

   public StructValue _getDataValue() {
      StructValue dataValue = this.__dynamicStructureFields.copy();
      this._updateDataValue(dataValue);
      return dataValue;
   }

   protected void _updateDataValue(StructValue structValue) {
      structValue.setField("name", BindingsUtil.toDataValue(this.name, this._getType().getField("name")));
      structValue.setField("domain", BindingsUtil.toDataValue(this.domain, this._getType().getField("domain")));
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
      return StructDefinitions.securityPrincipal;
   }

   public String _getCanonicalName() {
      return this.__dynamicStructureFields.getName();
   }

   public static String _getCanonicalTypeName() {
      return _getClassType().getName();
   }

   public static SecurityPrincipal _newInstance(StructValue structValue) {
      return new SecurityPrincipal(structValue);
   }

   private static StructValue createEmptyStructValue() {
      return new StructValue(StructDefinitions.securityPrincipal.getName());
   }

   public static final class Builder {
      private String name;
      private String domain;

      public Builder(String name) {
         this.name = name;
      }

      public SecurityPrincipal.Builder setDomain(String domain) {
         this.domain = domain;
         return this;
      }

      public SecurityPrincipal build() {
         SecurityPrincipal result = new SecurityPrincipal();
         result.setName(this.name);
         result.setDomain(this.domain);
         return result;
      }
   }
}
