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

public final class IpsecSite implements Serializable, StaticStructure {
   private static final long serialVersionUID = 1L;
   private String psk;
   private String localId;
   private Boolean enablePfs;
   private String authenticationMode;
   private Subnets peerSubnets;
   private String dhGroup;
   private String siteId;
   private String description;
   private String peerIp;
   private String name;
   private String certificate;
   private String localIp;
   private String encryptionAlgorithm;
   private Boolean enabled;
   private Long mtu;
   private String extension;
   private String peerId;
   private Subnets localSubnets;
   protected final StructValue __dynamicStructureFields;

   public IpsecSite() {
      this(createEmptyStructValue());
   }

   protected IpsecSite(StructValue __dynamicStructureFields) {
      Validate.notNull(__dynamicStructureFields);
      this.__dynamicStructureFields = __dynamicStructureFields;
   }

   public String getPsk() {
      return this.psk;
   }

   public void setPsk(String psk) {
      this.psk = psk;
   }

   public String getLocalId() {
      return this.localId;
   }

   public void setLocalId(String localId) {
      this.localId = localId;
   }

   public Boolean getEnablePfs() {
      return this.enablePfs;
   }

   public void setEnablePfs(Boolean enablePfs) {
      this.enablePfs = enablePfs;
   }

   public String getAuthenticationMode() {
      return this.authenticationMode;
   }

   public void setAuthenticationMode(String authenticationMode) {
      this.authenticationMode = authenticationMode;
   }

   public Subnets getPeerSubnets() {
      return this.peerSubnets;
   }

   public void setPeerSubnets(Subnets peerSubnets) {
      this.peerSubnets = peerSubnets;
   }

   public String getDhGroup() {
      return this.dhGroup;
   }

   public void setDhGroup(String dhGroup) {
      this.dhGroup = dhGroup;
   }

   public String getSiteId() {
      return this.siteId;
   }

   public void setSiteId(String siteId) {
      this.siteId = siteId;
   }

   public String getDescription() {
      return this.description;
   }

   public void setDescription(String description) {
      this.description = description;
   }

   public String getPeerIp() {
      return this.peerIp;
   }

   public void setPeerIp(String peerIp) {
      this.peerIp = peerIp;
   }

   public String getName() {
      return this.name;
   }

   public void setName(String name) {
      this.name = name;
   }

   public String getCertificate() {
      return this.certificate;
   }

   public void setCertificate(String certificate) {
      this.certificate = certificate;
   }

   public String getLocalIp() {
      return this.localIp;
   }

   public void setLocalIp(String localIp) {
      this.localIp = localIp;
   }

   public String getEncryptionAlgorithm() {
      return this.encryptionAlgorithm;
   }

   public void setEncryptionAlgorithm(String encryptionAlgorithm) {
      this.encryptionAlgorithm = encryptionAlgorithm;
   }

   public Boolean getEnabled() {
      return this.enabled;
   }

   public void setEnabled(Boolean enabled) {
      this.enabled = enabled;
   }

   public Long getMtu() {
      return this.mtu;
   }

   public void setMtu(Long mtu) {
      this.mtu = mtu;
   }

   public String getExtension() {
      return this.extension;
   }

   public void setExtension(String extension) {
      this.extension = extension;
   }

   public String getPeerId() {
      return this.peerId;
   }

   public void setPeerId(String peerId) {
      this.peerId = peerId;
   }

   public Subnets getLocalSubnets() {
      return this.localSubnets;
   }

   public void setLocalSubnets(Subnets localSubnets) {
      this.localSubnets = localSubnets;
   }

   public StructType _getType() {
      return StructDefinitions.ipsecSite;
   }

   public StructValue _getDataValue() {
      StructValue dataValue = this.__dynamicStructureFields.copy();
      this._updateDataValue(dataValue);
      return dataValue;
   }

   protected void _updateDataValue(StructValue structValue) {
      structValue.setField("psk", BindingsUtil.toDataValue(this.psk, this._getType().getField("psk")));
      structValue.setField("localId", BindingsUtil.toDataValue(this.localId, this._getType().getField("localId")));
      structValue.setField("enablePfs", BindingsUtil.toDataValue(this.enablePfs, this._getType().getField("enablePfs")));
      structValue.setField("authenticationMode", BindingsUtil.toDataValue(this.authenticationMode, this._getType().getField("authenticationMode")));
      structValue.setField("peerSubnets", BindingsUtil.toDataValue(this.peerSubnets, this._getType().getField("peerSubnets")));
      structValue.setField("dhGroup", BindingsUtil.toDataValue(this.dhGroup, this._getType().getField("dhGroup")));
      structValue.setField("siteId", BindingsUtil.toDataValue(this.siteId, this._getType().getField("siteId")));
      structValue.setField("description", BindingsUtil.toDataValue(this.description, this._getType().getField("description")));
      structValue.setField("peerIp", BindingsUtil.toDataValue(this.peerIp, this._getType().getField("peerIp")));
      structValue.setField("name", BindingsUtil.toDataValue(this.name, this._getType().getField("name")));
      structValue.setField("certificate", BindingsUtil.toDataValue(this.certificate, this._getType().getField("certificate")));
      structValue.setField("localIp", BindingsUtil.toDataValue(this.localIp, this._getType().getField("localIp")));
      structValue.setField("encryptionAlgorithm", BindingsUtil.toDataValue(this.encryptionAlgorithm, this._getType().getField("encryptionAlgorithm")));
      structValue.setField("enabled", BindingsUtil.toDataValue(this.enabled, this._getType().getField("enabled")));
      structValue.setField("mtu", BindingsUtil.toDataValue(this.mtu, this._getType().getField("mtu")));
      structValue.setField("extension", BindingsUtil.toDataValue(this.extension, this._getType().getField("extension")));
      structValue.setField("peerId", BindingsUtil.toDataValue(this.peerId, this._getType().getField("peerId")));
      structValue.setField("localSubnets", BindingsUtil.toDataValue(this.localSubnets, this._getType().getField("localSubnets")));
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
      return StructDefinitions.ipsecSite;
   }

   public String _getCanonicalName() {
      return this.__dynamicStructureFields.getName();
   }

   public static String _getCanonicalTypeName() {
      return _getClassType().getName();
   }

   public static IpsecSite _newInstance(StructValue structValue) {
      return new IpsecSite(structValue);
   }

   private static StructValue createEmptyStructValue() {
      return new StructValue(StructDefinitions.ipsecSite.getName());
   }

   public static final class Builder {
      private String psk;
      private String localId;
      private Boolean enablePfs;
      private String authenticationMode;
      private Subnets peerSubnets;
      private String dhGroup;
      private String siteId;
      private String description;
      private String peerIp;
      private String name;
      private String certificate;
      private String localIp;
      private String encryptionAlgorithm;
      private Boolean enabled;
      private Long mtu;
      private String extension;
      private String peerId;
      private Subnets localSubnets;

      public IpsecSite.Builder setPsk(String psk) {
         this.psk = psk;
         return this;
      }

      public IpsecSite.Builder setLocalId(String localId) {
         this.localId = localId;
         return this;
      }

      public IpsecSite.Builder setEnablePfs(Boolean enablePfs) {
         this.enablePfs = enablePfs;
         return this;
      }

      public IpsecSite.Builder setAuthenticationMode(String authenticationMode) {
         this.authenticationMode = authenticationMode;
         return this;
      }

      public IpsecSite.Builder setPeerSubnets(Subnets peerSubnets) {
         this.peerSubnets = peerSubnets;
         return this;
      }

      public IpsecSite.Builder setDhGroup(String dhGroup) {
         this.dhGroup = dhGroup;
         return this;
      }

      public IpsecSite.Builder setSiteId(String siteId) {
         this.siteId = siteId;
         return this;
      }

      public IpsecSite.Builder setDescription(String description) {
         this.description = description;
         return this;
      }

      public IpsecSite.Builder setPeerIp(String peerIp) {
         this.peerIp = peerIp;
         return this;
      }

      public IpsecSite.Builder setName(String name) {
         this.name = name;
         return this;
      }

      public IpsecSite.Builder setCertificate(String certificate) {
         this.certificate = certificate;
         return this;
      }

      public IpsecSite.Builder setLocalIp(String localIp) {
         this.localIp = localIp;
         return this;
      }

      public IpsecSite.Builder setEncryptionAlgorithm(String encryptionAlgorithm) {
         this.encryptionAlgorithm = encryptionAlgorithm;
         return this;
      }

      public IpsecSite.Builder setEnabled(Boolean enabled) {
         this.enabled = enabled;
         return this;
      }

      public IpsecSite.Builder setMtu(Long mtu) {
         this.mtu = mtu;
         return this;
      }

      public IpsecSite.Builder setExtension(String extension) {
         this.extension = extension;
         return this;
      }

      public IpsecSite.Builder setPeerId(String peerId) {
         this.peerId = peerId;
         return this;
      }

      public IpsecSite.Builder setLocalSubnets(Subnets localSubnets) {
         this.localSubnets = localSubnets;
         return this;
      }

      public IpsecSite build() {
         IpsecSite result = new IpsecSite();
         result.setPsk(this.psk);
         result.setLocalId(this.localId);
         result.setEnablePfs(this.enablePfs);
         result.setAuthenticationMode(this.authenticationMode);
         result.setPeerSubnets(this.peerSubnets);
         result.setDhGroup(this.dhGroup);
         result.setSiteId(this.siteId);
         result.setDescription(this.description);
         result.setPeerIp(this.peerIp);
         result.setName(this.name);
         result.setCertificate(this.certificate);
         result.setLocalIp(this.localIp);
         result.setEncryptionAlgorithm(this.encryptionAlgorithm);
         result.setEnabled(this.enabled);
         result.setMtu(this.mtu);
         result.setExtension(this.extension);
         result.setPeerId(this.peerId);
         result.setLocalSubnets(this.localSubnets);
         return result;
      }
   }
}
