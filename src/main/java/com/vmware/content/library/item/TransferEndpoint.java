package com.vmware.content.library.item;

import com.vmware.vapi.bindings.StaticStructure;
import com.vmware.vapi.bindings.Structure;
import com.vmware.vapi.bindings.type.StructType;
import com.vmware.vapi.client.exception.BindingsException;
import com.vmware.vapi.data.DataValue;
import com.vmware.vapi.data.StructValue;
import com.vmware.vapi.internal.bindings.BindingsUtil;
import java.io.Serializable;
import java.net.URI;
import java.util.Set;
import org.apache.commons.lang.Validate;

public final class TransferEndpoint implements Serializable, StaticStructure {
   private static final long serialVersionUID = 1L;
   private URI uri;
   private String sslCertificateThumbprint;
   protected final StructValue __dynamicStructureFields;

   public TransferEndpoint() {
      this(createEmptyStructValue());
   }

   protected TransferEndpoint(StructValue __dynamicStructureFields) {
      Validate.notNull(__dynamicStructureFields);
      this.__dynamicStructureFields = __dynamicStructureFields;
   }

   public URI getUri() {
      return this.uri;
   }

   public void setUri(URI uri) {
      this.uri = uri;
   }

   public String getSslCertificateThumbprint() {
      return this.sslCertificateThumbprint;
   }

   public void setSslCertificateThumbprint(String sslCertificateThumbprint) {
      this.sslCertificateThumbprint = sslCertificateThumbprint;
   }

   public StructType _getType() {
      return StructDefinitions.transferEndpoint;
   }

   public StructValue _getDataValue() {
      StructValue dataValue = this.__dynamicStructureFields.copy();
      this._updateDataValue(dataValue);
      return dataValue;
   }

   protected void _updateDataValue(StructValue structValue) {
      structValue.setField("uri", BindingsUtil.toDataValue(this.uri, this._getType().getField("uri")));
      structValue.setField("ssl_certificate_thumbprint", BindingsUtil.toDataValue(this.sslCertificateThumbprint, this._getType().getField("ssl_certificate_thumbprint")));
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
      return StructDefinitions.transferEndpoint;
   }

   public String _getCanonicalName() {
      return this.__dynamicStructureFields.getName();
   }

   public static String _getCanonicalTypeName() {
      return _getClassType().getName();
   }

   public static TransferEndpoint _newInstance(StructValue structValue) {
      return new TransferEndpoint(structValue);
   }

   private static StructValue createEmptyStructValue() {
      return new StructValue(StructDefinitions.transferEndpoint.getName());
   }

   public static final class Builder {
      private URI uri;
      private String sslCertificateThumbprint;

      public Builder(URI uri) {
         this.uri = uri;
      }

      public TransferEndpoint.Builder setSslCertificateThumbprint(String sslCertificateThumbprint) {
         this.sslCertificateThumbprint = sslCertificateThumbprint;
         return this;
      }

      public TransferEndpoint build() {
         TransferEndpoint result = new TransferEndpoint();
         result.setUri(this.uri);
         result.setSslCertificateThumbprint(this.sslCertificateThumbprint);
         return result;
      }
   }
}
