package com.vmware.vcenter.vm.guest;

import com.vmware.vapi.bindings.StaticStructure;
import com.vmware.vapi.bindings.Structure;
import com.vmware.vapi.bindings.type.StructType;
import com.vmware.vapi.client.exception.BindingsException;
import com.vmware.vapi.data.DataValue;
import com.vmware.vapi.data.StructValue;
import com.vmware.vapi.internal.bindings.BindingsUtil;
import com.vmware.vapi.std.LocalizableMessage;
import com.vmware.vcenter.vm.GuestOS;
import com.vmware.vcenter.vm.GuestOSFamily;
import java.io.Serializable;
import java.util.Set;
import org.apache.commons.lang.Validate;

public interface IdentityTypes {
   public static final class Info implements Serializable, StaticStructure {
      private static final long serialVersionUID = 1L;
      private GuestOS name;
      private GuestOSFamily family;
      private LocalizableMessage fullName;
      private String hostName;
      private String ipAddress;
      protected final StructValue __dynamicStructureFields;

      public Info() {
         this(createEmptyStructValue());
      }

      protected Info(StructValue __dynamicStructureFields) {
         Validate.notNull(__dynamicStructureFields);
         this.__dynamicStructureFields = __dynamicStructureFields;
      }

      public GuestOS getName() {
         return this.name;
      }

      public void setName(GuestOS name) {
         this.name = name;
      }

      public GuestOSFamily getFamily() {
         return this.family;
      }

      public void setFamily(GuestOSFamily family) {
         this.family = family;
      }

      public LocalizableMessage getFullName() {
         return this.fullName;
      }

      public void setFullName(LocalizableMessage fullName) {
         this.fullName = fullName;
      }

      public String getHostName() {
         return this.hostName;
      }

      public void setHostName(String hostName) {
         this.hostName = hostName;
      }

      public String getIpAddress() {
         return this.ipAddress;
      }

      public void setIpAddress(String ipAddress) {
         this.ipAddress = ipAddress;
      }

      public StructType _getType() {
         return IdentityDefinitions.info;
      }

      public StructValue _getDataValue() {
         StructValue dataValue = this.__dynamicStructureFields.copy();
         this._updateDataValue(dataValue);
         return dataValue;
      }

      protected void _updateDataValue(StructValue structValue) {
         structValue.setField("name", BindingsUtil.toDataValue(this.name, this._getType().getField("name")));
         structValue.setField("family", BindingsUtil.toDataValue(this.family, this._getType().getField("family")));
         structValue.setField("full_name", BindingsUtil.toDataValue(this.fullName, this._getType().getField("full_name")));
         structValue.setField("host_name", BindingsUtil.toDataValue(this.hostName, this._getType().getField("host_name")));
         structValue.setField("ip_address", BindingsUtil.toDataValue(this.ipAddress, this._getType().getField("ip_address")));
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
         return IdentityDefinitions.info;
      }

      public String _getCanonicalName() {
         return this.__dynamicStructureFields.getName();
      }

      public static String _getCanonicalTypeName() {
         return _getClassType().getName();
      }

      public static IdentityTypes.Info _newInstance(StructValue structValue) {
         return new IdentityTypes.Info(structValue);
      }

      private static StructValue createEmptyStructValue() {
         return new StructValue(IdentityDefinitions.info.getName());
      }

      public static final class Builder {
         private GuestOS name;
         private GuestOSFamily family;
         private LocalizableMessage fullName;
         private String hostName;
         private String ipAddress;

         public Builder(GuestOS name, GuestOSFamily family, LocalizableMessage fullName, String hostName) {
            this.name = name;
            this.family = family;
            this.fullName = fullName;
            this.hostName = hostName;
         }

         public IdentityTypes.Info.Builder setIpAddress(String ipAddress) {
            this.ipAddress = ipAddress;
            return this;
         }

         public IdentityTypes.Info build() {
            IdentityTypes.Info result = new IdentityTypes.Info();
            result.setName(this.name);
            result.setFamily(this.family);
            result.setFullName(this.fullName);
            result.setHostName(this.hostName);
            result.setIpAddress(this.ipAddress);
            return result;
         }
      }
   }
}
