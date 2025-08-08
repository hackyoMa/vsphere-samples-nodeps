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

public final class SubscriptionDetails implements Serializable, StaticStructure {
   private static final long serialVersionUID = 1L;
   public static final String STATUS_CREATED = "CREATED";
   public static final String STATUS_ACTIVATED = "ACTIVATED";
   public static final String STATUS_FAILED = "FAILED";
   public static final String STATUS_CANCELLED = "CANCELLED";
   public static final String STATUS_EXPIRED = "EXPIRED";
   public static final String STATUS_PENDING_PROVISIONING = "PENDING_PROVISIONING";
   private String status;
   private String anniversaryBillingDate;
   private String endDate;
   private String autoRenewedAllowed;
   private String description;
   private String commitmentTerm;
   private String cspSubscriptionId;
   private String billingSubscriptionId;
   private String commitmentTermUom;
   private String offerVersion;
   private String region;
   private String offerName;
   private OfferType offerType;
   private String startDate;
   private String quantity;
   protected final StructValue __dynamicStructureFields;

   public SubscriptionDetails() {
      this(createEmptyStructValue());
   }

   protected SubscriptionDetails(StructValue __dynamicStructureFields) {
      Validate.notNull(__dynamicStructureFields);
      this.__dynamicStructureFields = __dynamicStructureFields;
   }

   public String getStatus() {
      return this.status;
   }

   public void setStatus(String status) {
      this.status = status;
   }

   public String getAnniversaryBillingDate() {
      return this.anniversaryBillingDate;
   }

   public void setAnniversaryBillingDate(String anniversaryBillingDate) {
      this.anniversaryBillingDate = anniversaryBillingDate;
   }

   public String getEndDate() {
      return this.endDate;
   }

   public void setEndDate(String endDate) {
      this.endDate = endDate;
   }

   public String getAutoRenewedAllowed() {
      return this.autoRenewedAllowed;
   }

   public void setAutoRenewedAllowed(String autoRenewedAllowed) {
      this.autoRenewedAllowed = autoRenewedAllowed;
   }

   public String getDescription() {
      return this.description;
   }

   public void setDescription(String description) {
      this.description = description;
   }

   public String getCommitmentTerm() {
      return this.commitmentTerm;
   }

   public void setCommitmentTerm(String commitmentTerm) {
      this.commitmentTerm = commitmentTerm;
   }

   public String getCspSubscriptionId() {
      return this.cspSubscriptionId;
   }

   public void setCspSubscriptionId(String cspSubscriptionId) {
      this.cspSubscriptionId = cspSubscriptionId;
   }

   public String getBillingSubscriptionId() {
      return this.billingSubscriptionId;
   }

   public void setBillingSubscriptionId(String billingSubscriptionId) {
      this.billingSubscriptionId = billingSubscriptionId;
   }

   public String getCommitmentTermUom() {
      return this.commitmentTermUom;
   }

   public void setCommitmentTermUom(String commitmentTermUom) {
      this.commitmentTermUom = commitmentTermUom;
   }

   public String getOfferVersion() {
      return this.offerVersion;
   }

   public void setOfferVersion(String offerVersion) {
      this.offerVersion = offerVersion;
   }

   public String getRegion() {
      return this.region;
   }

   public void setRegion(String region) {
      this.region = region;
   }

   public String getOfferName() {
      return this.offerName;
   }

   public void setOfferName(String offerName) {
      this.offerName = offerName;
   }

   public OfferType getOfferType() {
      return this.offerType;
   }

   public void setOfferType(OfferType offerType) {
      this.offerType = offerType;
   }

   public String getStartDate() {
      return this.startDate;
   }

   public void setStartDate(String startDate) {
      this.startDate = startDate;
   }

   public String getQuantity() {
      return this.quantity;
   }

   public void setQuantity(String quantity) {
      this.quantity = quantity;
   }

   public StructType _getType() {
      return StructDefinitions.subscriptionDetails;
   }

   public StructValue _getDataValue() {
      StructValue dataValue = this.__dynamicStructureFields.copy();
      this._updateDataValue(dataValue);
      return dataValue;
   }

   protected void _updateDataValue(StructValue structValue) {
      structValue.setField("status", BindingsUtil.toDataValue(this.status, this._getType().getField("status")));
      structValue.setField("anniversary_billing_date", BindingsUtil.toDataValue(this.anniversaryBillingDate, this._getType().getField("anniversary_billing_date")));
      structValue.setField("end_date", BindingsUtil.toDataValue(this.endDate, this._getType().getField("end_date")));
      structValue.setField("auto_renewed_allowed", BindingsUtil.toDataValue(this.autoRenewedAllowed, this._getType().getField("auto_renewed_allowed")));
      structValue.setField("description", BindingsUtil.toDataValue(this.description, this._getType().getField("description")));
      structValue.setField("commitment_term", BindingsUtil.toDataValue(this.commitmentTerm, this._getType().getField("commitment_term")));
      structValue.setField("csp_subscription_id", BindingsUtil.toDataValue(this.cspSubscriptionId, this._getType().getField("csp_subscription_id")));
      structValue.setField("billing_subscription_id", BindingsUtil.toDataValue(this.billingSubscriptionId, this._getType().getField("billing_subscription_id")));
      structValue.setField("commitment_term_uom", BindingsUtil.toDataValue(this.commitmentTermUom, this._getType().getField("commitment_term_uom")));
      structValue.setField("offer_version", BindingsUtil.toDataValue(this.offerVersion, this._getType().getField("offer_version")));
      structValue.setField("region", BindingsUtil.toDataValue(this.region, this._getType().getField("region")));
      structValue.setField("offer_name", BindingsUtil.toDataValue(this.offerName, this._getType().getField("offer_name")));
      structValue.setField("offer_type", BindingsUtil.toDataValue(this.offerType, this._getType().getField("offer_type")));
      structValue.setField("start_date", BindingsUtil.toDataValue(this.startDate, this._getType().getField("start_date")));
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
      return StructDefinitions.subscriptionDetails;
   }

   public String _getCanonicalName() {
      return this.__dynamicStructureFields.getName();
   }

   public static String _getCanonicalTypeName() {
      return _getClassType().getName();
   }

   public static SubscriptionDetails _newInstance(StructValue structValue) {
      return new SubscriptionDetails(structValue);
   }

   private static StructValue createEmptyStructValue() {
      return new StructValue(StructDefinitions.subscriptionDetails.getName());
   }

   public static final class Builder {
      private String status;
      private String anniversaryBillingDate;
      private String endDate;
      private String autoRenewedAllowed;
      private String description;
      private String commitmentTerm;
      private String cspSubscriptionId;
      private String billingSubscriptionId;
      private String commitmentTermUom;
      private String offerVersion;
      private String region;
      private String offerName;
      private OfferType offerType;
      private String startDate;
      private String quantity;

      public SubscriptionDetails.Builder setStatus(String status) {
         this.status = status;
         return this;
      }

      public SubscriptionDetails.Builder setAnniversaryBillingDate(String anniversaryBillingDate) {
         this.anniversaryBillingDate = anniversaryBillingDate;
         return this;
      }

      public SubscriptionDetails.Builder setEndDate(String endDate) {
         this.endDate = endDate;
         return this;
      }

      public SubscriptionDetails.Builder setAutoRenewedAllowed(String autoRenewedAllowed) {
         this.autoRenewedAllowed = autoRenewedAllowed;
         return this;
      }

      public SubscriptionDetails.Builder setDescription(String description) {
         this.description = description;
         return this;
      }

      public SubscriptionDetails.Builder setCommitmentTerm(String commitmentTerm) {
         this.commitmentTerm = commitmentTerm;
         return this;
      }

      public SubscriptionDetails.Builder setCspSubscriptionId(String cspSubscriptionId) {
         this.cspSubscriptionId = cspSubscriptionId;
         return this;
      }

      public SubscriptionDetails.Builder setBillingSubscriptionId(String billingSubscriptionId) {
         this.billingSubscriptionId = billingSubscriptionId;
         return this;
      }

      public SubscriptionDetails.Builder setCommitmentTermUom(String commitmentTermUom) {
         this.commitmentTermUom = commitmentTermUom;
         return this;
      }

      public SubscriptionDetails.Builder setOfferVersion(String offerVersion) {
         this.offerVersion = offerVersion;
         return this;
      }

      public SubscriptionDetails.Builder setRegion(String region) {
         this.region = region;
         return this;
      }

      public SubscriptionDetails.Builder setOfferName(String offerName) {
         this.offerName = offerName;
         return this;
      }

      public SubscriptionDetails.Builder setOfferType(OfferType offerType) {
         this.offerType = offerType;
         return this;
      }

      public SubscriptionDetails.Builder setStartDate(String startDate) {
         this.startDate = startDate;
         return this;
      }

      public SubscriptionDetails.Builder setQuantity(String quantity) {
         this.quantity = quantity;
         return this;
      }

      public SubscriptionDetails build() {
         SubscriptionDetails result = new SubscriptionDetails();
         result.setStatus(this.status);
         result.setAnniversaryBillingDate(this.anniversaryBillingDate);
         result.setEndDate(this.endDate);
         result.setAutoRenewedAllowed(this.autoRenewedAllowed);
         result.setDescription(this.description);
         result.setCommitmentTerm(this.commitmentTerm);
         result.setCspSubscriptionId(this.cspSubscriptionId);
         result.setBillingSubscriptionId(this.billingSubscriptionId);
         result.setCommitmentTermUom(this.commitmentTermUom);
         result.setOfferVersion(this.offerVersion);
         result.setRegion(this.region);
         result.setOfferName(this.offerName);
         result.setOfferType(this.offerType);
         result.setStartDate(this.startDate);
         result.setQuantity(this.quantity);
         return result;
      }
   }
}
