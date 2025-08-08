package com.vmware.vapi.std.interposition;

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

public final class InvocationRequest implements Serializable, StaticStructure {
   private static final long serialVersionUID = 1L;
   private String serviceId;
   private String operationId;
   private DataValue operationInput;
   private SecurityPrincipal user;
   private List<SecurityPrincipal> groups;
   protected final StructValue __dynamicStructureFields;

   public InvocationRequest(String serviceId, String operationId, DataValue operationInput, SecurityPrincipal user, List<SecurityPrincipal> groups) {
      this(createEmptyStructValue(), serviceId, operationId, operationInput, user, groups);
   }

   public InvocationRequest() {
      this(createEmptyStructValue());
   }

   protected InvocationRequest(StructValue __dynamicStructureFields) {
      Validate.notNull(__dynamicStructureFields);
      this.__dynamicStructureFields = __dynamicStructureFields;
   }

   protected InvocationRequest(StructValue __dynamicStructureFields, String serviceId, String operationId, DataValue operationInput, SecurityPrincipal user, List<SecurityPrincipal> groups) {
      this(__dynamicStructureFields);
      this.serviceId = serviceId;
      this.operationId = operationId;
      this.operationInput = operationInput;
      this.user = user;
      this.groups = groups;
   }

   public String getServiceId() {
      return this.serviceId;
   }

   public void setServiceId(String serviceId) {
      this.serviceId = serviceId;
   }

   public String getOperationId() {
      return this.operationId;
   }

   public void setOperationId(String operationId) {
      this.operationId = operationId;
   }

   public DataValue getOperationInput() {
      return this.operationInput;
   }

   public void setOperationInput(DataValue operationInput) {
      this.operationInput = operationInput;
   }

   public SecurityPrincipal getUser() {
      return this.user;
   }

   public void setUser(SecurityPrincipal user) {
      this.user = user;
   }

   public List<SecurityPrincipal> getGroups() {
      return this.groups;
   }

   public void setGroups(List<SecurityPrincipal> groups) {
      this.groups = groups;
   }

   public StructType _getType() {
      return StructDefinitions.invocationRequest;
   }

   public StructValue _getDataValue() {
      StructValue dataValue = this.__dynamicStructureFields.copy();
      this._updateDataValue(dataValue);
      return dataValue;
   }

   protected void _updateDataValue(StructValue structValue) {
      structValue.setField("service_id", BindingsUtil.toDataValue(this.serviceId, this._getType().getField("service_id")));
      structValue.setField("operation_id", BindingsUtil.toDataValue(this.operationId, this._getType().getField("operation_id")));
      structValue.setField("operation_input", BindingsUtil.toDataValue(this.operationInput, this._getType().getField("operation_input")));
      structValue.setField("user", BindingsUtil.toDataValue(this.user, this._getType().getField("user")));
      structValue.setField("groups", BindingsUtil.toDataValue(this.groups, this._getType().getField("groups")));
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
      return StructDefinitions.invocationRequest;
   }

   public String _getCanonicalName() {
      return this.__dynamicStructureFields.getName();
   }

   public static String _getCanonicalTypeName() {
      return _getClassType().getName();
   }

   public static InvocationRequest _newInstance(StructValue structValue) {
      return new InvocationRequest(structValue);
   }

   private static StructValue createEmptyStructValue() {
      return new StructValue(StructDefinitions.invocationRequest.getName());
   }

   public static final class Builder {
      private String serviceId;
      private String operationId;
      private DataValue operationInput;
      private SecurityPrincipal user;
      private List<SecurityPrincipal> groups;

      public Builder(String serviceId, String operationId, DataValue operationInput, List<SecurityPrincipal> groups) {
         this.serviceId = serviceId;
         this.operationId = operationId;
         this.operationInput = operationInput;
         this.groups = groups;
      }

      public InvocationRequest.Builder setUser(SecurityPrincipal user) {
         this.user = user;
         return this;
      }

      public InvocationRequest build() {
         InvocationRequest result = new InvocationRequest();
         result.setServiceId(this.serviceId);
         result.setOperationId(this.operationId);
         result.setOperationInput(this.operationInput);
         result.setUser(this.user);
         result.setGroups(this.groups);
         return result;
      }
   }
}
