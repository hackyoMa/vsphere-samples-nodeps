package com.vmware.vcenter.system_config;

import com.vmware.vapi.bindings.StaticStructure;
import com.vmware.vapi.bindings.Structure;
import com.vmware.vapi.bindings.type.StructType;
import com.vmware.vapi.client.exception.BindingsException;
import com.vmware.vapi.data.DataValue;
import com.vmware.vapi.data.StructValue;
import com.vmware.vapi.internal.bindings.BindingsUtil;
import com.vmware.vcenter.deployment.ApplianceType;
import com.vmware.vcenter.deployment.RemotePscSpec;
import java.io.Serializable;
import java.util.Set;
import org.apache.commons.lang.Validate;

public interface DeploymentTypeTypes {
   public static final class ReconfigureSpec implements Serializable, StaticStructure {
      private static final long serialVersionUID = 1L;
      private ApplianceType type;
      private RemotePscSpec remotePsc;
      protected final StructValue __dynamicStructureFields;

      public ReconfigureSpec() {
         this(createEmptyStructValue());
      }

      protected ReconfigureSpec(StructValue __dynamicStructureFields) {
         Validate.notNull(__dynamicStructureFields);
         this.__dynamicStructureFields = __dynamicStructureFields;
      }

      public ApplianceType getType() {
         return this.type;
      }

      public void setType(ApplianceType type) {
         this.type = type;
      }

      public RemotePscSpec getRemotePsc() {
         return this.remotePsc;
      }

      public void setRemotePsc(RemotePscSpec remotePsc) {
         this.remotePsc = remotePsc;
      }

      public StructType _getType() {
         return DeploymentTypeDefinitions.reconfigureSpec;
      }

      public StructValue _getDataValue() {
         StructValue dataValue = this.__dynamicStructureFields.copy();
         this._updateDataValue(dataValue);
         return dataValue;
      }

      protected void _updateDataValue(StructValue structValue) {
         structValue.setField("type", BindingsUtil.toDataValue(this.type, this._getType().getField("type")));
         structValue.setField("remote_psc", BindingsUtil.toDataValue(this.remotePsc, this._getType().getField("remote_psc")));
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
         return DeploymentTypeDefinitions.reconfigureSpec;
      }

      public String _getCanonicalName() {
         return this.__dynamicStructureFields.getName();
      }

      public static String _getCanonicalTypeName() {
         return _getClassType().getName();
      }

      public static DeploymentTypeTypes.ReconfigureSpec _newInstance(StructValue structValue) {
         return new DeploymentTypeTypes.ReconfigureSpec(structValue);
      }

      private static StructValue createEmptyStructValue() {
         return new StructValue(DeploymentTypeDefinitions.reconfigureSpec.getName());
      }

      public static final class Builder {
         private ApplianceType type;
         private RemotePscSpec remotePsc;

         public Builder(ApplianceType type) {
            this.type = type;
         }

         public DeploymentTypeTypes.ReconfigureSpec.Builder setRemotePsc(RemotePscSpec remotePsc) {
            this.remotePsc = remotePsc;
            return this;
         }

         public DeploymentTypeTypes.ReconfigureSpec build() {
            DeploymentTypeTypes.ReconfigureSpec result = new DeploymentTypeTypes.ReconfigureSpec();
            result.setType(this.type);
            result.setRemotePsc(this.remotePsc);
            return result;
         }
      }
   }

   public static final class Info implements Serializable, StaticStructure {
      private static final long serialVersionUID = 1L;
      private ApplianceType type;
      protected final StructValue __dynamicStructureFields;

      public Info() {
         this(createEmptyStructValue());
      }

      protected Info(StructValue __dynamicStructureFields) {
         Validate.notNull(__dynamicStructureFields);
         this.__dynamicStructureFields = __dynamicStructureFields;
      }

      public ApplianceType getType() {
         return this.type;
      }

      public void setType(ApplianceType type) {
         this.type = type;
      }

      public StructType _getType() {
         return DeploymentTypeDefinitions.info;
      }

      public StructValue _getDataValue() {
         StructValue dataValue = this.__dynamicStructureFields.copy();
         this._updateDataValue(dataValue);
         return dataValue;
      }

      protected void _updateDataValue(StructValue structValue) {
         structValue.setField("type", BindingsUtil.toDataValue(this.type, this._getType().getField("type")));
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
         return DeploymentTypeDefinitions.info;
      }

      public String _getCanonicalName() {
         return this.__dynamicStructureFields.getName();
      }

      public static String _getCanonicalTypeName() {
         return _getClassType().getName();
      }

      public static DeploymentTypeTypes.Info _newInstance(StructValue structValue) {
         return new DeploymentTypeTypes.Info(structValue);
      }

      private static StructValue createEmptyStructValue() {
         return new StructValue(DeploymentTypeDefinitions.info.getName());
      }

      public static final class Builder {
         private ApplianceType type;

         public Builder(ApplianceType type) {
            this.type = type;
         }

         public DeploymentTypeTypes.Info build() {
            DeploymentTypeTypes.Info result = new DeploymentTypeTypes.Info();
            result.setType(this.type);
            return result;
         }
      }
   }
}
