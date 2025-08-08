package com.vmware.vcenter.ovf;

import com.vmware.vapi.bindings.ApiEnumeration;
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

public final class IpAllocationParams implements Serializable, StaticStructure {
   private static final long serialVersionUID = 1L;
   private List<IpAllocationParams.IpAllocationScheme> supportedAllocationScheme;
   private List<IpAllocationParams.IpAllocationPolicy> supportedIpAllocationPolicy;
   private IpAllocationParams.IpAllocationPolicy ipAllocationPolicy;
   private List<IpAllocationParams.IpProtocol> supportedIpProtocol;
   private IpAllocationParams.IpProtocol ipProtocol;
   private String type;
   protected final StructValue __dynamicStructureFields;

   public IpAllocationParams() {
      this(createEmptyStructValue());
   }

   protected IpAllocationParams(StructValue __dynamicStructureFields) {
      Validate.notNull(__dynamicStructureFields);
      this.__dynamicStructureFields = __dynamicStructureFields;
   }

   public List<IpAllocationParams.IpAllocationScheme> getSupportedAllocationScheme() {
      return this.supportedAllocationScheme;
   }

   public void setSupportedAllocationScheme(List<IpAllocationParams.IpAllocationScheme> supportedAllocationScheme) {
      this.supportedAllocationScheme = supportedAllocationScheme;
   }

   public List<IpAllocationParams.IpAllocationPolicy> getSupportedIpAllocationPolicy() {
      return this.supportedIpAllocationPolicy;
   }

   public void setSupportedIpAllocationPolicy(List<IpAllocationParams.IpAllocationPolicy> supportedIpAllocationPolicy) {
      this.supportedIpAllocationPolicy = supportedIpAllocationPolicy;
   }

   public IpAllocationParams.IpAllocationPolicy getIpAllocationPolicy() {
      return this.ipAllocationPolicy;
   }

   public void setIpAllocationPolicy(IpAllocationParams.IpAllocationPolicy ipAllocationPolicy) {
      this.ipAllocationPolicy = ipAllocationPolicy;
   }

   public List<IpAllocationParams.IpProtocol> getSupportedIpProtocol() {
      return this.supportedIpProtocol;
   }

   public void setSupportedIpProtocol(List<IpAllocationParams.IpProtocol> supportedIpProtocol) {
      this.supportedIpProtocol = supportedIpProtocol;
   }

   public IpAllocationParams.IpProtocol getIpProtocol() {
      return this.ipProtocol;
   }

   public void setIpProtocol(IpAllocationParams.IpProtocol ipProtocol) {
      this.ipProtocol = ipProtocol;
   }

   public String getType() {
      return this.type;
   }

   public void setType(String type) {
      this.type = type;
   }

   public StructType _getType() {
      return StructDefinitions.ipAllocationParams;
   }

   public StructValue _getDataValue() {
      StructValue dataValue = this.__dynamicStructureFields.copy();
      this._updateDataValue(dataValue);
      return dataValue;
   }

   protected void _updateDataValue(StructValue structValue) {
      structValue.setField("supported_allocation_scheme", BindingsUtil.toDataValue(this.supportedAllocationScheme, this._getType().getField("supported_allocation_scheme")));
      structValue.setField("supported_ip_allocation_policy", BindingsUtil.toDataValue(this.supportedIpAllocationPolicy, this._getType().getField("supported_ip_allocation_policy")));
      structValue.setField("ip_allocation_policy", BindingsUtil.toDataValue(this.ipAllocationPolicy, this._getType().getField("ip_allocation_policy")));
      structValue.setField("supported_ip_protocol", BindingsUtil.toDataValue(this.supportedIpProtocol, this._getType().getField("supported_ip_protocol")));
      structValue.setField("ip_protocol", BindingsUtil.toDataValue(this.ipProtocol, this._getType().getField("ip_protocol")));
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
      return StructDefinitions.ipAllocationParams;
   }

   public String _getCanonicalName() {
      return this.__dynamicStructureFields.getName();
   }

   public static String _getCanonicalTypeName() {
      return _getClassType().getName();
   }

   public static IpAllocationParams _newInstance(StructValue structValue) {
      return new IpAllocationParams(structValue);
   }

   private static StructValue createEmptyStructValue() {
      return new StructValue(StructDefinitions.ipAllocationParams.getName());
   }

   public static final class Builder {
      private List<IpAllocationParams.IpAllocationScheme> supportedAllocationScheme;
      private List<IpAllocationParams.IpAllocationPolicy> supportedIpAllocationPolicy;
      private IpAllocationParams.IpAllocationPolicy ipAllocationPolicy;
      private List<IpAllocationParams.IpProtocol> supportedIpProtocol;
      private IpAllocationParams.IpProtocol ipProtocol;
      private String type;

      public IpAllocationParams.Builder setSupportedAllocationScheme(List<IpAllocationParams.IpAllocationScheme> supportedAllocationScheme) {
         this.supportedAllocationScheme = supportedAllocationScheme;
         return this;
      }

      public IpAllocationParams.Builder setSupportedIpAllocationPolicy(List<IpAllocationParams.IpAllocationPolicy> supportedIpAllocationPolicy) {
         this.supportedIpAllocationPolicy = supportedIpAllocationPolicy;
         return this;
      }

      public IpAllocationParams.Builder setIpAllocationPolicy(IpAllocationParams.IpAllocationPolicy ipAllocationPolicy) {
         this.ipAllocationPolicy = ipAllocationPolicy;
         return this;
      }

      public IpAllocationParams.Builder setSupportedIpProtocol(List<IpAllocationParams.IpProtocol> supportedIpProtocol) {
         this.supportedIpProtocol = supportedIpProtocol;
         return this;
      }

      public IpAllocationParams.Builder setIpProtocol(IpAllocationParams.IpProtocol ipProtocol) {
         this.ipProtocol = ipProtocol;
         return this;
      }

      public IpAllocationParams.Builder setType(String type) {
         this.type = type;
         return this;
      }

      public IpAllocationParams build() {
         IpAllocationParams result = new IpAllocationParams();
         result.setSupportedAllocationScheme(this.supportedAllocationScheme);
         result.setSupportedIpAllocationPolicy(this.supportedIpAllocationPolicy);
         result.setIpAllocationPolicy(this.ipAllocationPolicy);
         result.setSupportedIpProtocol(this.supportedIpProtocol);
         result.setIpProtocol(this.ipProtocol);
         result.setType(this.type);
         return result;
      }
   }

   public static final class IpProtocol extends ApiEnumeration<IpAllocationParams.IpProtocol> {
      public static final IpAllocationParams.IpProtocol IPV4 = new IpAllocationParams.IpProtocol("IPV4");
      public static final IpAllocationParams.IpProtocol IPV6 = new IpAllocationParams.IpProtocol("IPV6");
      private static final long serialVersionUID = 1L;
      private static final IpAllocationParams.IpProtocol[] $VALUES;
      private static final Map<String, IpAllocationParams.IpProtocol> $NAME_TO_VALUE_MAP;

      private IpProtocol() {
         super(IpAllocationParams.IpProtocol.Values._UNKNOWN.name());
      }

      private IpProtocol(String name) {
         super(name);
      }

      public static IpAllocationParams.IpProtocol[] values() {
         return (IpAllocationParams.IpProtocol[])$VALUES.clone();
      }

      public static IpAllocationParams.IpProtocol valueOf(String name) {
         if (name == null) {
            throw new NullPointerException();
         } else {
            IpAllocationParams.IpProtocol predefined = (IpAllocationParams.IpProtocol)$NAME_TO_VALUE_MAP.get(name);
            return predefined != null ? predefined : new IpAllocationParams.IpProtocol(name);
         }
      }

      public boolean isUnknown() {
         return this.getEnumValue() == IpAllocationParams.IpProtocol.Values._UNKNOWN;
      }

      public IpAllocationParams.IpProtocol.Values getEnumValue() {
         try {
            return IpAllocationParams.IpProtocol.Values.valueOf(this.name());
         } catch (IllegalArgumentException var2) {
            return IpAllocationParams.IpProtocol.Values._UNKNOWN;
         }
      }

      private Object readResolve() {
         return valueOf(this.name());
      }

      static {
         $VALUES = new IpAllocationParams.IpProtocol[]{IPV4, IPV6};
         $NAME_TO_VALUE_MAP = ApiEnumeration.buildNameMap($VALUES);
      }

      public static enum Values {
         IPV4,
         IPV6,
         _UNKNOWN;
      }
   }

   public static final class IpAllocationScheme extends ApiEnumeration<IpAllocationParams.IpAllocationScheme> {
      public static final IpAllocationParams.IpAllocationScheme DHCP = new IpAllocationParams.IpAllocationScheme("DHCP");
      public static final IpAllocationParams.IpAllocationScheme OVF_ENVIRONMENT = new IpAllocationParams.IpAllocationScheme("OVF_ENVIRONMENT");
      private static final long serialVersionUID = 1L;
      private static final IpAllocationParams.IpAllocationScheme[] $VALUES;
      private static final Map<String, IpAllocationParams.IpAllocationScheme> $NAME_TO_VALUE_MAP;

      private IpAllocationScheme() {
         super(IpAllocationParams.IpAllocationScheme.Values._UNKNOWN.name());
      }

      private IpAllocationScheme(String name) {
         super(name);
      }

      public static IpAllocationParams.IpAllocationScheme[] values() {
         return (IpAllocationParams.IpAllocationScheme[])$VALUES.clone();
      }

      public static IpAllocationParams.IpAllocationScheme valueOf(String name) {
         if (name == null) {
            throw new NullPointerException();
         } else {
            IpAllocationParams.IpAllocationScheme predefined = (IpAllocationParams.IpAllocationScheme)$NAME_TO_VALUE_MAP.get(name);
            return predefined != null ? predefined : new IpAllocationParams.IpAllocationScheme(name);
         }
      }

      public boolean isUnknown() {
         return this.getEnumValue() == IpAllocationParams.IpAllocationScheme.Values._UNKNOWN;
      }

      public IpAllocationParams.IpAllocationScheme.Values getEnumValue() {
         try {
            return IpAllocationParams.IpAllocationScheme.Values.valueOf(this.name());
         } catch (IllegalArgumentException var2) {
            return IpAllocationParams.IpAllocationScheme.Values._UNKNOWN;
         }
      }

      private Object readResolve() {
         return valueOf(this.name());
      }

      static {
         $VALUES = new IpAllocationParams.IpAllocationScheme[]{DHCP, OVF_ENVIRONMENT};
         $NAME_TO_VALUE_MAP = ApiEnumeration.buildNameMap($VALUES);
      }

      public static enum Values {
         DHCP,
         OVF_ENVIRONMENT,
         _UNKNOWN;
      }
   }

   public static final class IpAllocationPolicy extends ApiEnumeration<IpAllocationParams.IpAllocationPolicy> {
      public static final IpAllocationParams.IpAllocationPolicy DHCP = new IpAllocationParams.IpAllocationPolicy("DHCP");
      public static final IpAllocationParams.IpAllocationPolicy TRANSIENT_IPPOOL = new IpAllocationParams.IpAllocationPolicy("TRANSIENT_IPPOOL");
      public static final IpAllocationParams.IpAllocationPolicy STATIC_MANUAL = new IpAllocationParams.IpAllocationPolicy("STATIC_MANUAL");
      public static final IpAllocationParams.IpAllocationPolicy STATIC_IPPOOL = new IpAllocationParams.IpAllocationPolicy("STATIC_IPPOOL");
      private static final long serialVersionUID = 1L;
      private static final IpAllocationParams.IpAllocationPolicy[] $VALUES;
      private static final Map<String, IpAllocationParams.IpAllocationPolicy> $NAME_TO_VALUE_MAP;

      private IpAllocationPolicy() {
         super(IpAllocationParams.IpAllocationPolicy.Values._UNKNOWN.name());
      }

      private IpAllocationPolicy(String name) {
         super(name);
      }

      public static IpAllocationParams.IpAllocationPolicy[] values() {
         return (IpAllocationParams.IpAllocationPolicy[])$VALUES.clone();
      }

      public static IpAllocationParams.IpAllocationPolicy valueOf(String name) {
         if (name == null) {
            throw new NullPointerException();
         } else {
            IpAllocationParams.IpAllocationPolicy predefined = (IpAllocationParams.IpAllocationPolicy)$NAME_TO_VALUE_MAP.get(name);
            return predefined != null ? predefined : new IpAllocationParams.IpAllocationPolicy(name);
         }
      }

      public boolean isUnknown() {
         return this.getEnumValue() == IpAllocationParams.IpAllocationPolicy.Values._UNKNOWN;
      }

      public IpAllocationParams.IpAllocationPolicy.Values getEnumValue() {
         try {
            return IpAllocationParams.IpAllocationPolicy.Values.valueOf(this.name());
         } catch (IllegalArgumentException var2) {
            return IpAllocationParams.IpAllocationPolicy.Values._UNKNOWN;
         }
      }

      private Object readResolve() {
         return valueOf(this.name());
      }

      static {
         $VALUES = new IpAllocationParams.IpAllocationPolicy[]{DHCP, TRANSIENT_IPPOOL, STATIC_MANUAL, STATIC_IPPOOL};
         $NAME_TO_VALUE_MAP = ApiEnumeration.buildNameMap($VALUES);
      }

      public static enum Values {
         DHCP,
         TRANSIENT_IPPOOL,
         STATIC_MANUAL,
         STATIC_IPPOOL,
         _UNKNOWN;
      }
   }
}
