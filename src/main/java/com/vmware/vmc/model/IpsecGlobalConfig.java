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

public final class IpsecGlobalConfig implements Serializable, StaticStructure {
   private static final long serialVersionUID = 1L;
   private String psk;
   private CaCertificates caCertificates;
   private String serviceCertificate;
   private CrlCertificates crlCertificates;
   private String extension;
   protected final StructValue __dynamicStructureFields;

   public IpsecGlobalConfig() {
      this(createEmptyStructValue());
   }

   protected IpsecGlobalConfig(StructValue __dynamicStructureFields) {
      Validate.notNull(__dynamicStructureFields);
      this.__dynamicStructureFields = __dynamicStructureFields;
   }

   public String getPsk() {
      return this.psk;
   }

   public void setPsk(String psk) {
      this.psk = psk;
   }

   public CaCertificates getCaCertificates() {
      return this.caCertificates;
   }

   public void setCaCertificates(CaCertificates caCertificates) {
      this.caCertificates = caCertificates;
   }

   public String getServiceCertificate() {
      return this.serviceCertificate;
   }

   public void setServiceCertificate(String serviceCertificate) {
      this.serviceCertificate = serviceCertificate;
   }

   public CrlCertificates getCrlCertificates() {
      return this.crlCertificates;
   }

   public void setCrlCertificates(CrlCertificates crlCertificates) {
      this.crlCertificates = crlCertificates;
   }

   public String getExtension() {
      return this.extension;
   }

   public void setExtension(String extension) {
      this.extension = extension;
   }

   public StructType _getType() {
      return StructDefinitions.ipsecGlobalConfig;
   }

   public StructValue _getDataValue() {
      StructValue dataValue = this.__dynamicStructureFields.copy();
      this._updateDataValue(dataValue);
      return dataValue;
   }

   protected void _updateDataValue(StructValue structValue) {
      structValue.setField("psk", BindingsUtil.toDataValue(this.psk, this._getType().getField("psk")));
      structValue.setField("caCertificates", BindingsUtil.toDataValue(this.caCertificates, this._getType().getField("caCertificates")));
      structValue.setField("serviceCertificate", BindingsUtil.toDataValue(this.serviceCertificate, this._getType().getField("serviceCertificate")));
      structValue.setField("crlCertificates", BindingsUtil.toDataValue(this.crlCertificates, this._getType().getField("crlCertificates")));
      structValue.setField("extension", BindingsUtil.toDataValue(this.extension, this._getType().getField("extension")));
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
      return StructDefinitions.ipsecGlobalConfig;
   }

   public String _getCanonicalName() {
      return this.__dynamicStructureFields.getName();
   }

   public static String _getCanonicalTypeName() {
      return _getClassType().getName();
   }

   public static IpsecGlobalConfig _newInstance(StructValue structValue) {
      return new IpsecGlobalConfig(structValue);
   }

   private static StructValue createEmptyStructValue() {
      return new StructValue(StructDefinitions.ipsecGlobalConfig.getName());
   }

   public static final class Builder {
      private String psk;
      private CaCertificates caCertificates;
      private String serviceCertificate;
      private CrlCertificates crlCertificates;
      private String extension;

      public IpsecGlobalConfig.Builder setPsk(String psk) {
         this.psk = psk;
         return this;
      }

      public IpsecGlobalConfig.Builder setCaCertificates(CaCertificates caCertificates) {
         this.caCertificates = caCertificates;
         return this;
      }

      public IpsecGlobalConfig.Builder setServiceCertificate(String serviceCertificate) {
         this.serviceCertificate = serviceCertificate;
         return this;
      }

      public IpsecGlobalConfig.Builder setCrlCertificates(CrlCertificates crlCertificates) {
         this.crlCertificates = crlCertificates;
         return this;
      }

      public IpsecGlobalConfig.Builder setExtension(String extension) {
         this.extension = extension;
         return this;
      }

      public IpsecGlobalConfig build() {
         IpsecGlobalConfig result = new IpsecGlobalConfig();
         result.setPsk(this.psk);
         result.setCaCertificates(this.caCertificates);
         result.setServiceCertificate(this.serviceCertificate);
         result.setCrlCertificates(this.crlCertificates);
         result.setExtension(this.extension);
         return result;
      }
   }
}
