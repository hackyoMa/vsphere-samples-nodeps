package com.vmware.vcenter.deployment.install.initial_config.remote_psc;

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

public interface ThumbprintTypes {
   public static final class RemoteSpec implements Serializable, StaticStructure {
      private static final long serialVersionUID = 1L;
      private String address;
      private Long httpsPort;
      protected final StructValue __dynamicStructureFields;

      public RemoteSpec() {
         this(createEmptyStructValue());
      }

      protected RemoteSpec(StructValue __dynamicStructureFields) {
         Validate.notNull(__dynamicStructureFields);
         this.__dynamicStructureFields = __dynamicStructureFields;
      }

      public String getAddress() {
         return this.address;
      }

      public void setAddress(String address) {
         this.address = address;
      }

      public Long getHttpsPort() {
         return this.httpsPort;
      }

      public void setHttpsPort(Long httpsPort) {
         this.httpsPort = httpsPort;
      }

      public StructType _getType() {
         return ThumbprintDefinitions.remoteSpec;
      }

      public StructValue _getDataValue() {
         StructValue dataValue = this.__dynamicStructureFields.copy();
         this._updateDataValue(dataValue);
         return dataValue;
      }

      protected void _updateDataValue(StructValue structValue) {
         structValue.setField("address", BindingsUtil.toDataValue(this.address, this._getType().getField("address")));
         structValue.setField("https_port", BindingsUtil.toDataValue(this.httpsPort, this._getType().getField("https_port")));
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
         return ThumbprintDefinitions.remoteSpec;
      }

      public String _getCanonicalName() {
         return this.__dynamicStructureFields.getName();
      }

      public static String _getCanonicalTypeName() {
         return _getClassType().getName();
      }

      public static ThumbprintTypes.RemoteSpec _newInstance(StructValue structValue) {
         return new ThumbprintTypes.RemoteSpec(structValue);
      }

      private static StructValue createEmptyStructValue() {
         return new StructValue(ThumbprintDefinitions.remoteSpec.getName());
      }

      public static final class Builder {
         private String address;
         private Long httpsPort;

         public Builder(String address) {
            this.address = address;
         }

         public ThumbprintTypes.RemoteSpec.Builder setHttpsPort(Long httpsPort) {
            this.httpsPort = httpsPort;
            return this;
         }

         public ThumbprintTypes.RemoteSpec build() {
            ThumbprintTypes.RemoteSpec result = new ThumbprintTypes.RemoteSpec();
            result.setAddress(this.address);
            result.setHttpsPort(this.httpsPort);
            return result;
         }
      }
   }
}
