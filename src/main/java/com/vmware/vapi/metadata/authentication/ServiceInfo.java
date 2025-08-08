package com.vmware.vapi.metadata.authentication;

import com.vmware.vapi.bindings.StaticStructure;
import com.vmware.vapi.bindings.Structure;
import com.vmware.vapi.bindings.type.StructType;
import com.vmware.vapi.client.exception.BindingsException;
import com.vmware.vapi.data.DataValue;
import com.vmware.vapi.data.StructValue;
import com.vmware.vapi.internal.bindings.BindingsUtil;
import java.io.Serializable;
import java.util.List;
import java.util.Map;
import java.util.Set;
import org.apache.commons.lang.Validate;

public final class ServiceInfo implements Serializable, StaticStructure {
   private static final long serialVersionUID = 1L;
   private List<AuthenticationInfo> schemes;
   private Map<String, OperationInfo> operations;
   protected final StructValue __dynamicStructureFields;

   public ServiceInfo() {
      this(createEmptyStructValue());
   }

   protected ServiceInfo(StructValue __dynamicStructureFields) {
      Validate.notNull(__dynamicStructureFields);
      this.__dynamicStructureFields = __dynamicStructureFields;
   }

   public List<AuthenticationInfo> getSchemes() {
      return this.schemes;
   }

   public void setSchemes(List<AuthenticationInfo> schemes) {
      this.schemes = schemes;
   }

   public Map<String, OperationInfo> getOperations() {
      return this.operations;
   }

   public void setOperations(Map<String, OperationInfo> operations) {
      this.operations = operations;
   }

   public StructType _getType() {
      return StructDefinitions.serviceInfo;
   }

   public StructValue _getDataValue() {
      StructValue dataValue = this.__dynamicStructureFields.copy();
      this._updateDataValue(dataValue);
      return dataValue;
   }

   protected void _updateDataValue(StructValue structValue) {
      structValue.setField("schemes", BindingsUtil.toDataValue(this.schemes, this._getType().getField("schemes")));
      structValue.setField("operations", BindingsUtil.toDataValue(this.operations, this._getType().getField("operations")));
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
      return StructDefinitions.serviceInfo;
   }

   public String _getCanonicalName() {
      return this.__dynamicStructureFields.getName();
   }

   public static String _getCanonicalTypeName() {
      return _getClassType().getName();
   }

   public static ServiceInfo _newInstance(StructValue structValue) {
      return new ServiceInfo(structValue);
   }

   private static StructValue createEmptyStructValue() {
      return new StructValue(StructDefinitions.serviceInfo.getName());
   }

   public static final class Builder {
      private List<AuthenticationInfo> schemes;
      private Map<String, OperationInfo> operations;

      public Builder(List<AuthenticationInfo> schemes, Map<String, OperationInfo> operations) {
         this.schemes = schemes;
         this.operations = operations;
      }

      public ServiceInfo build() {
         ServiceInfo result = new ServiceInfo();
         result.setSchemes(this.schemes);
         result.setOperations(this.operations);
         return result;
      }
   }
}
