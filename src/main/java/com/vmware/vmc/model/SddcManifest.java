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

public final class SddcManifest implements Serializable, StaticStructure {
   private static final long serialVersionUID = 1L;
   private String vmcVersion;
   private GlcmBundle glcmBundle;
   private PopInfo popInfo;
   private String vmcInternalVersion;
   private AmiInfo esxAmi;
   private Metadata metadata;
   protected final StructValue __dynamicStructureFields;

   public SddcManifest() {
      this(createEmptyStructValue());
   }

   protected SddcManifest(StructValue __dynamicStructureFields) {
      Validate.notNull(__dynamicStructureFields);
      this.__dynamicStructureFields = __dynamicStructureFields;
   }

   public String getVmcVersion() {
      return this.vmcVersion;
   }

   public void setVmcVersion(String vmcVersion) {
      this.vmcVersion = vmcVersion;
   }

   public GlcmBundle getGlcmBundle() {
      return this.glcmBundle;
   }

   public void setGlcmBundle(GlcmBundle glcmBundle) {
      this.glcmBundle = glcmBundle;
   }

   public PopInfo getPopInfo() {
      return this.popInfo;
   }

   public void setPopInfo(PopInfo popInfo) {
      this.popInfo = popInfo;
   }

   public String getVmcInternalVersion() {
      return this.vmcInternalVersion;
   }

   public void setVmcInternalVersion(String vmcInternalVersion) {
      this.vmcInternalVersion = vmcInternalVersion;
   }

   public AmiInfo getEsxAmi() {
      return this.esxAmi;
   }

   public void setEsxAmi(AmiInfo esxAmi) {
      this.esxAmi = esxAmi;
   }

   public Metadata getMetadata() {
      return this.metadata;
   }

   public void setMetadata(Metadata metadata) {
      this.metadata = metadata;
   }

   public StructType _getType() {
      return StructDefinitions.sddcManifest;
   }

   public StructValue _getDataValue() {
      StructValue dataValue = this.__dynamicStructureFields.copy();
      this._updateDataValue(dataValue);
      return dataValue;
   }

   protected void _updateDataValue(StructValue structValue) {
      structValue.setField("vmc_version", BindingsUtil.toDataValue(this.vmcVersion, this._getType().getField("vmc_version")));
      structValue.setField("glcm_bundle", BindingsUtil.toDataValue(this.glcmBundle, this._getType().getField("glcm_bundle")));
      structValue.setField("pop_info", BindingsUtil.toDataValue(this.popInfo, this._getType().getField("pop_info")));
      structValue.setField("vmc_internal_version", BindingsUtil.toDataValue(this.vmcInternalVersion, this._getType().getField("vmc_internal_version")));
      structValue.setField("esx_ami", BindingsUtil.toDataValue(this.esxAmi, this._getType().getField("esx_ami")));
      structValue.setField("metadata", BindingsUtil.toDataValue(this.metadata, this._getType().getField("metadata")));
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
      return StructDefinitions.sddcManifest;
   }

   public String _getCanonicalName() {
      return this.__dynamicStructureFields.getName();
   }

   public static String _getCanonicalTypeName() {
      return _getClassType().getName();
   }

   public static SddcManifest _newInstance(StructValue structValue) {
      return new SddcManifest(structValue);
   }

   private static StructValue createEmptyStructValue() {
      return new StructValue(StructDefinitions.sddcManifest.getName());
   }

   public static final class Builder {
      private String vmcVersion;
      private GlcmBundle glcmBundle;
      private PopInfo popInfo;
      private String vmcInternalVersion;
      private AmiInfo esxAmi;
      private Metadata metadata;

      public SddcManifest.Builder setVmcVersion(String vmcVersion) {
         this.vmcVersion = vmcVersion;
         return this;
      }

      public SddcManifest.Builder setGlcmBundle(GlcmBundle glcmBundle) {
         this.glcmBundle = glcmBundle;
         return this;
      }

      public SddcManifest.Builder setPopInfo(PopInfo popInfo) {
         this.popInfo = popInfo;
         return this;
      }

      public SddcManifest.Builder setVmcInternalVersion(String vmcInternalVersion) {
         this.vmcInternalVersion = vmcInternalVersion;
         return this;
      }

      public SddcManifest.Builder setEsxAmi(AmiInfo esxAmi) {
         this.esxAmi = esxAmi;
         return this;
      }

      public SddcManifest.Builder setMetadata(Metadata metadata) {
         this.metadata = metadata;
         return this;
      }

      public SddcManifest build() {
         SddcManifest result = new SddcManifest();
         result.setVmcVersion(this.vmcVersion);
         result.setGlcmBundle(this.glcmBundle);
         result.setPopInfo(this.popInfo);
         result.setVmcInternalVersion(this.vmcInternalVersion);
         result.setEsxAmi(this.esxAmi);
         result.setMetadata(this.metadata);
         return result;
      }
   }
}
