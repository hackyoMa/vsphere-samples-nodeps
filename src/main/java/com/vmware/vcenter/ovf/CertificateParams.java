package com.vmware.vcenter.ovf;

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

public final class CertificateParams implements Serializable, StaticStructure {
   private static final long serialVersionUID = 1L;
   private String issuer;
   private String subject;
   private Boolean isValid;
   private Boolean isSelfSigned;
   private String x509;
   private String type;
   protected final StructValue __dynamicStructureFields;

   public CertificateParams() {
      this(createEmptyStructValue());
   }

   protected CertificateParams(StructValue __dynamicStructureFields) {
      Validate.notNull(__dynamicStructureFields);
      this.__dynamicStructureFields = __dynamicStructureFields;
   }

   public String getIssuer() {
      return this.issuer;
   }

   public void setIssuer(String issuer) {
      this.issuer = issuer;
   }

   public String getSubject() {
      return this.subject;
   }

   public void setSubject(String subject) {
      this.subject = subject;
   }

   public Boolean getIsValid() {
      return this.isValid;
   }

   public void setIsValid(Boolean isValid) {
      this.isValid = isValid;
   }

   public Boolean getIsSelfSigned() {
      return this.isSelfSigned;
   }

   public void setIsSelfSigned(Boolean isSelfSigned) {
      this.isSelfSigned = isSelfSigned;
   }

   public String getX509() {
      return this.x509;
   }

   public void setX509(String x509) {
      this.x509 = x509;
   }

   public String getType() {
      return this.type;
   }

   public void setType(String type) {
      this.type = type;
   }

   public StructType _getType() {
      return StructDefinitions.certificateParams;
   }

   public StructValue _getDataValue() {
      StructValue dataValue = this.__dynamicStructureFields.copy();
      this._updateDataValue(dataValue);
      return dataValue;
   }

   protected void _updateDataValue(StructValue structValue) {
      structValue.setField("issuer", BindingsUtil.toDataValue(this.issuer, this._getType().getField("issuer")));
      structValue.setField("subject", BindingsUtil.toDataValue(this.subject, this._getType().getField("subject")));
      structValue.setField("is_valid", BindingsUtil.toDataValue(this.isValid, this._getType().getField("is_valid")));
      structValue.setField("is_self_signed", BindingsUtil.toDataValue(this.isSelfSigned, this._getType().getField("is_self_signed")));
      structValue.setField("x509", BindingsUtil.toDataValue(this.x509, this._getType().getField("x509")));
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
      return StructDefinitions.certificateParams;
   }

   public String _getCanonicalName() {
      return this.__dynamicStructureFields.getName();
   }

   public static String _getCanonicalTypeName() {
      return _getClassType().getName();
   }

   public static CertificateParams _newInstance(StructValue structValue) {
      return new CertificateParams(structValue);
   }

   private static StructValue createEmptyStructValue() {
      return new StructValue(StructDefinitions.certificateParams.getName());
   }

   public static final class Builder {
      private String issuer;
      private String subject;
      private Boolean isValid;
      private Boolean isSelfSigned;
      private String x509;
      private String type;

      public CertificateParams.Builder setIssuer(String issuer) {
         this.issuer = issuer;
         return this;
      }

      public CertificateParams.Builder setSubject(String subject) {
         this.subject = subject;
         return this;
      }

      public CertificateParams.Builder setIsValid(Boolean isValid) {
         this.isValid = isValid;
         return this;
      }

      public CertificateParams.Builder setIsSelfSigned(Boolean isSelfSigned) {
         this.isSelfSigned = isSelfSigned;
         return this;
      }

      public CertificateParams.Builder setX509(String x509) {
         this.x509 = x509;
         return this;
      }

      public CertificateParams.Builder setType(String type) {
         this.type = type;
         return this;
      }

      public CertificateParams build() {
         CertificateParams result = new CertificateParams();
         result.setIssuer(this.issuer);
         result.setSubject(this.subject);
         result.setIsValid(this.isValid);
         result.setIsSelfSigned(this.isSelfSigned);
         result.setX509(this.x509);
         result.setType(this.type);
         return result;
      }
   }
}
