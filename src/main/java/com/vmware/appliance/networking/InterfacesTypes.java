package com.vmware.appliance.networking;

import com.vmware.appliance.networking.interfaces.Ipv4Types;
import com.vmware.appliance.networking.interfaces.Ipv6Types;
import com.vmware.vapi.bindings.ApiEnumeration;
import com.vmware.vapi.bindings.StaticStructure;
import com.vmware.vapi.bindings.Structure;
import com.vmware.vapi.bindings.type.StructType;
import com.vmware.vapi.client.exception.BindingsException;
import com.vmware.vapi.data.DataValue;
import com.vmware.vapi.data.StructValue;
import com.vmware.vapi.internal.bindings.BindingsUtil;
import java.io.Serializable;
import java.util.Map;
import java.util.Set;
import org.apache.commons.lang.Validate;

public interface InterfacesTypes {
   public static final class InterfaceInfo implements Serializable, StaticStructure {
      private static final long serialVersionUID = 1L;
      private String name;
      private InterfacesTypes.InterfaceStatus status;
      private String mac;
      private Ipv4Types.Info ipv4;
      private Ipv6Types.Info ipv6;
      protected final StructValue __dynamicStructureFields;

      public InterfaceInfo() {
         this(createEmptyStructValue());
      }

      protected InterfaceInfo(StructValue __dynamicStructureFields) {
         Validate.notNull(__dynamicStructureFields);
         this.__dynamicStructureFields = __dynamicStructureFields;
      }

      public String getName() {
         return this.name;
      }

      public void setName(String name) {
         this.name = name;
      }

      public InterfacesTypes.InterfaceStatus getStatus() {
         return this.status;
      }

      public void setStatus(InterfacesTypes.InterfaceStatus status) {
         this.status = status;
      }

      public String getMac() {
         return this.mac;
      }

      public void setMac(String mac) {
         this.mac = mac;
      }

      public Ipv4Types.Info getIpv4() {
         return this.ipv4;
      }

      public void setIpv4(Ipv4Types.Info ipv4) {
         this.ipv4 = ipv4;
      }

      public Ipv6Types.Info getIpv6() {
         return this.ipv6;
      }

      public void setIpv6(Ipv6Types.Info ipv6) {
         this.ipv6 = ipv6;
      }

      public StructType _getType() {
         return InterfacesDefinitions.interfaceInfo;
      }

      public StructValue _getDataValue() {
         StructValue dataValue = this.__dynamicStructureFields.copy();
         this._updateDataValue(dataValue);
         return dataValue;
      }

      protected void _updateDataValue(StructValue structValue) {
         structValue.setField("name", BindingsUtil.toDataValue(this.name, this._getType().getField("name")));
         structValue.setField("status", BindingsUtil.toDataValue(this.status, this._getType().getField("status")));
         structValue.setField("mac", BindingsUtil.toDataValue(this.mac, this._getType().getField("mac")));
         structValue.setField("ipv4", BindingsUtil.toDataValue(this.ipv4, this._getType().getField("ipv4")));
         structValue.setField("ipv6", BindingsUtil.toDataValue(this.ipv6, this._getType().getField("ipv6")));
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
         return InterfacesDefinitions.interfaceInfo;
      }

      public String _getCanonicalName() {
         return this.__dynamicStructureFields.getName();
      }

      public static String _getCanonicalTypeName() {
         return _getClassType().getName();
      }

      public static InterfacesTypes.InterfaceInfo _newInstance(StructValue structValue) {
         return new InterfacesTypes.InterfaceInfo(structValue);
      }

      private static StructValue createEmptyStructValue() {
         return new StructValue(InterfacesDefinitions.interfaceInfo.getName());
      }

      public static final class Builder {
         private String name;
         private InterfacesTypes.InterfaceStatus status;
         private String mac;
         private Ipv4Types.Info ipv4;
         private Ipv6Types.Info ipv6;

         public Builder(String name, InterfacesTypes.InterfaceStatus status, String mac) {
            this.name = name;
            this.status = status;
            this.mac = mac;
         }

         public InterfacesTypes.InterfaceInfo.Builder setIpv4(Ipv4Types.Info ipv4) {
            this.ipv4 = ipv4;
            return this;
         }

         public InterfacesTypes.InterfaceInfo.Builder setIpv6(Ipv6Types.Info ipv6) {
            this.ipv6 = ipv6;
            return this;
         }

         public InterfacesTypes.InterfaceInfo build() {
            InterfacesTypes.InterfaceInfo result = new InterfacesTypes.InterfaceInfo();
            result.setName(this.name);
            result.setStatus(this.status);
            result.setMac(this.mac);
            result.setIpv4(this.ipv4);
            result.setIpv6(this.ipv6);
            return result;
         }
      }
   }

   public static final class InterfaceStatus extends ApiEnumeration<InterfacesTypes.InterfaceStatus> {
      public static final InterfacesTypes.InterfaceStatus down = new InterfacesTypes.InterfaceStatus("down");
      public static final InterfacesTypes.InterfaceStatus up = new InterfacesTypes.InterfaceStatus("up");
      private static final long serialVersionUID = 1L;
      private static final InterfacesTypes.InterfaceStatus[] $VALUES;
      private static final Map<String, InterfacesTypes.InterfaceStatus> $NAME_TO_VALUE_MAP;

      private InterfaceStatus() {
         super(InterfacesTypes.InterfaceStatus.Values._UNKNOWN.name());
      }

      private InterfaceStatus(String name) {
         super(name);
      }

      public static InterfacesTypes.InterfaceStatus[] values() {
         return (InterfacesTypes.InterfaceStatus[])$VALUES.clone();
      }

      public static InterfacesTypes.InterfaceStatus valueOf(String name) {
         if (name == null) {
            throw new NullPointerException();
         } else {
            InterfacesTypes.InterfaceStatus predefined = (InterfacesTypes.InterfaceStatus)$NAME_TO_VALUE_MAP.get(name);
            return predefined != null ? predefined : new InterfacesTypes.InterfaceStatus(name);
         }
      }

      public boolean isUnknown() {
         return this.getEnumValue() == InterfacesTypes.InterfaceStatus.Values._UNKNOWN;
      }

      public InterfacesTypes.InterfaceStatus.Values getEnumValue() {
         try {
            return InterfacesTypes.InterfaceStatus.Values.valueOf(this.name());
         } catch (IllegalArgumentException var2) {
            return InterfacesTypes.InterfaceStatus.Values._UNKNOWN;
         }
      }

      private Object readResolve() {
         return valueOf(this.name());
      }

      static {
         $VALUES = new InterfacesTypes.InterfaceStatus[]{down, up};
         $NAME_TO_VALUE_MAP = ApiEnumeration.buildNameMap($VALUES);
      }

      public static enum Values {
         down,
         up,
         _UNKNOWN;
      }
   }
}
