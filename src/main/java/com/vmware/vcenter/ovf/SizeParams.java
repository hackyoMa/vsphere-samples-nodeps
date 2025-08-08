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

public final class SizeParams implements Serializable, StaticStructure {
   private static final long serialVersionUID = 1L;
   private Long approximateDownloadSize;
   private Long approximateFlatDeploymentSize;
   private Long approximateSparseDeploymentSize;
   private Boolean variableDiskSize;
   private String type;
   protected final StructValue __dynamicStructureFields;

   public SizeParams() {
      this(createEmptyStructValue());
   }

   protected SizeParams(StructValue __dynamicStructureFields) {
      Validate.notNull(__dynamicStructureFields);
      this.__dynamicStructureFields = __dynamicStructureFields;
   }

   public Long getApproximateDownloadSize() {
      return this.approximateDownloadSize;
   }

   public void setApproximateDownloadSize(Long approximateDownloadSize) {
      this.approximateDownloadSize = approximateDownloadSize;
   }

   public Long getApproximateFlatDeploymentSize() {
      return this.approximateFlatDeploymentSize;
   }

   public void setApproximateFlatDeploymentSize(Long approximateFlatDeploymentSize) {
      this.approximateFlatDeploymentSize = approximateFlatDeploymentSize;
   }

   public Long getApproximateSparseDeploymentSize() {
      return this.approximateSparseDeploymentSize;
   }

   public void setApproximateSparseDeploymentSize(Long approximateSparseDeploymentSize) {
      this.approximateSparseDeploymentSize = approximateSparseDeploymentSize;
   }

   public Boolean getVariableDiskSize() {
      return this.variableDiskSize;
   }

   public void setVariableDiskSize(Boolean variableDiskSize) {
      this.variableDiskSize = variableDiskSize;
   }

   public String getType() {
      return this.type;
   }

   public void setType(String type) {
      this.type = type;
   }

   public StructType _getType() {
      return StructDefinitions.sizeParams;
   }

   public StructValue _getDataValue() {
      StructValue dataValue = this.__dynamicStructureFields.copy();
      this._updateDataValue(dataValue);
      return dataValue;
   }

   protected void _updateDataValue(StructValue structValue) {
      structValue.setField("approximate_download_size", BindingsUtil.toDataValue(this.approximateDownloadSize, this._getType().getField("approximate_download_size")));
      structValue.setField("approximate_flat_deployment_size", BindingsUtil.toDataValue(this.approximateFlatDeploymentSize, this._getType().getField("approximate_flat_deployment_size")));
      structValue.setField("approximate_sparse_deployment_size", BindingsUtil.toDataValue(this.approximateSparseDeploymentSize, this._getType().getField("approximate_sparse_deployment_size")));
      structValue.setField("variable_disk_size", BindingsUtil.toDataValue(this.variableDiskSize, this._getType().getField("variable_disk_size")));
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
      return StructDefinitions.sizeParams;
   }

   public String _getCanonicalName() {
      return this.__dynamicStructureFields.getName();
   }

   public static String _getCanonicalTypeName() {
      return _getClassType().getName();
   }

   public static SizeParams _newInstance(StructValue structValue) {
      return new SizeParams(structValue);
   }

   private static StructValue createEmptyStructValue() {
      return new StructValue(StructDefinitions.sizeParams.getName());
   }

   public static final class Builder {
      private Long approximateDownloadSize;
      private Long approximateFlatDeploymentSize;
      private Long approximateSparseDeploymentSize;
      private Boolean variableDiskSize;
      private String type;

      public SizeParams.Builder setApproximateDownloadSize(Long approximateDownloadSize) {
         this.approximateDownloadSize = approximateDownloadSize;
         return this;
      }

      public SizeParams.Builder setApproximateFlatDeploymentSize(Long approximateFlatDeploymentSize) {
         this.approximateFlatDeploymentSize = approximateFlatDeploymentSize;
         return this;
      }

      public SizeParams.Builder setApproximateSparseDeploymentSize(Long approximateSparseDeploymentSize) {
         this.approximateSparseDeploymentSize = approximateSparseDeploymentSize;
         return this;
      }

      public SizeParams.Builder setVariableDiskSize(Boolean variableDiskSize) {
         this.variableDiskSize = variableDiskSize;
         return this;
      }

      public SizeParams.Builder setType(String type) {
         this.type = type;
         return this;
      }

      public SizeParams build() {
         SizeParams result = new SizeParams();
         result.setApproximateDownloadSize(this.approximateDownloadSize);
         result.setApproximateFlatDeploymentSize(this.approximateFlatDeploymentSize);
         result.setApproximateSparseDeploymentSize(this.approximateSparseDeploymentSize);
         result.setVariableDiskSize(this.variableDiskSize);
         result.setType(this.type);
         return result;
      }
   }
}
