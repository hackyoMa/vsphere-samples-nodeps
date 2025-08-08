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

public final class SubscriptionRequest implements Serializable, StaticStructure {
   private static final long serialVersionUID = 1L;
   private String offerVersion;
   private String productType;
   private String region;
   private String commitmentTerm;
   private String offerName;
   private long quantity;
   protected final StructValue __dynamicStructureFields;

   public SubscriptionRequest() {
      this(createEmptyStructValue());
   }

   protected SubscriptionRequest(StructValue __dynamicStructureFields) {
      Validate.notNull(__dynamicStructureFields);
      this.__dynamicStructureFields = __dynamicStructureFields;
   }

   public String getOfferVersion() {
      return this.offerVersion;
   }

   public void setOfferVersion(String offerVersion) {
      this.offerVersion = offerVersion;
   }

   public String getProductType() {
      return this.productType;
   }

   public void setProductType(String productType) {
      this.productType = productType;
   }

   public String getRegion() {
      return this.region;
   }

   public void setRegion(String region) {
      this.region = region;
   }

   public String getCommitmentTerm() {
      return this.commitmentTerm;
   }

   public void setCommitmentTerm(String commitmentTerm) {
      this.commitmentTerm = commitmentTerm;
   }

   public String getOfferName() {
      return this.offerName;
   }

   public void setOfferName(String offerName) {
      this.offerName = offerName;
   }

   public long getQuantity() {
      return this.quantity;
   }

   public void setQuantity(long quantity) {
      this.quantity = quantity;
   }

   public StructType _getType() {
      return StructDefinitions.subscriptionRequest;
   }

   public StructValue _getDataValue() {
      StructValue dataValue = this.__dynamicStructureFields.copy();
      this._updateDataValue(dataValue);
      return dataValue;
   }

   protected void _updateDataValue(StructValue structValue) {
      structValue.setField("offer_version", BindingsUtil.toDataValue(this.offerVersion, this._getType().getField("offer_version")));
      structValue.setField("product_type", BindingsUtil.toDataValue(this.productType, this._getType().getField("product_type")));
      structValue.setField("region", BindingsUtil.toDataValue(this.region, this._getType().getField("region")));
      structValue.setField("commitment_term", BindingsUtil.toDataValue(this.commitmentTerm, this._getType().getField("commitment_term")));
      structValue.setField("offer_name", BindingsUtil.toDataValue(this.offerName, this._getType().getField("offer_name")));
      structValue.setField("quantity", BindingsUtil.toDataValue(this.quantity, this._getType().getField("quantity")));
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
      return StructDefinitions.subscriptionRequest;
   }

   public String _getCanonicalName() {
      return this.__dynamicStructureFields.getName();
   }

   public static String _getCanonicalTypeName() {
      return _getClassType().getName();
   }

   public static SubscriptionRequest _newInstance(StructValue structValue) {
      return new SubscriptionRequest(structValue);
   }

   private static StructValue createEmptyStructValue() {
      return new StructValue(StructDefinitions.subscriptionRequest.getName());
   }

   public static final class Builder {
      private String offerVersion;
      private String productType;
      private String region;
      private String commitmentTerm;
      private String offerName;
      private long quantity;

      public Builder(String offerVersion, String productType, String region, String commitmentTerm, String offerName, long quantity) {
         this.offerVersion = offerVersion;
         this.productType = productType;
         this.region = region;
         this.commitmentTerm = commitmentTerm;
         this.offerName = offerName;
         this.quantity = quantity;
      }

      public SubscriptionRequest build() {
         SubscriptionRequest result = new SubscriptionRequest();
         result.setOfferVersion(this.offerVersion);
         result.setProductType(this.productType);
         result.setRegion(this.region);
         result.setCommitmentTerm(this.commitmentTerm);
         result.setOfferName(this.offerName);
         result.setQuantity(this.quantity);
         return result;
      }
   }
}
