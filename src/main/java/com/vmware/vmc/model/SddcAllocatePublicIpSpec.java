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

public final class SddcAllocatePublicIpSpec implements Serializable, StaticStructure {
   private static final long serialVersionUID = 1L;
   private long count;
   private List<String> privateIps;
   private List<String> names;
   protected final StructValue __dynamicStructureFields;

   public SddcAllocatePublicIpSpec() {
      this(createEmptyStructValue());
   }

   protected SddcAllocatePublicIpSpec(StructValue __dynamicStructureFields) {
      Validate.notNull(__dynamicStructureFields);
      this.__dynamicStructureFields = __dynamicStructureFields;
   }

   public long getCount() {
      return this.count;
   }

   public void setCount(long count) {
      this.count = count;
   }

   public List<String> getPrivateIps() {
      return this.privateIps;
   }

   public void setPrivateIps(List<String> privateIps) {
      this.privateIps = privateIps;
   }

   public List<String> getNames() {
      return this.names;
   }

   public void setNames(List<String> names) {
      this.names = names;
   }

   public StructType _getType() {
      return StructDefinitions.sddcAllocatePublicIpSpec;
   }

   public StructValue _getDataValue() {
      StructValue dataValue = this.__dynamicStructureFields.copy();
      this._updateDataValue(dataValue);
      return dataValue;
   }

   protected void _updateDataValue(StructValue structValue) {
      structValue.setField("count", BindingsUtil.toDataValue(this.count, this._getType().getField("count")));
      structValue.setField("private_ips", BindingsUtil.toDataValue(this.privateIps, this._getType().getField("private_ips")));
      structValue.setField("names", BindingsUtil.toDataValue(this.names, this._getType().getField("names")));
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
      return StructDefinitions.sddcAllocatePublicIpSpec;
   }

   public String _getCanonicalName() {
      return this.__dynamicStructureFields.getName();
   }

   public static String _getCanonicalTypeName() {
      return _getClassType().getName();
   }

   public static SddcAllocatePublicIpSpec _newInstance(StructValue structValue) {
      return new SddcAllocatePublicIpSpec(structValue);
   }

   private static StructValue createEmptyStructValue() {
      return new StructValue(StructDefinitions.sddcAllocatePublicIpSpec.getName());
   }

   public static final class Builder {
      private long count;
      private List<String> privateIps;
      private List<String> names;

      public Builder(long count) {
         this.count = count;
      }

      public SddcAllocatePublicIpSpec.Builder setPrivateIps(List<String> privateIps) {
         this.privateIps = privateIps;
         return this;
      }

      public SddcAllocatePublicIpSpec.Builder setNames(List<String> names) {
         this.names = names;
         return this;
      }

      public SddcAllocatePublicIpSpec build() {
         SddcAllocatePublicIpSpec result = new SddcAllocatePublicIpSpec();
         result.setCount(this.count);
         result.setPrivateIps(this.privateIps);
         result.setNames(this.names);
         return result;
      }
   }
}
