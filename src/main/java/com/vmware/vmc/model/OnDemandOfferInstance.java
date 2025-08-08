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

public final class OnDemandOfferInstance implements Serializable, StaticStructure {
   private static final long serialVersionUID = 1L;
   private String productType;
   private String name;
   private String currency;
   private String region;
   private String unitPrice;
   private String monthlyCost;
   private String version;
   private String description;
   protected final StructValue __dynamicStructureFields;

   public OnDemandOfferInstance() {
      this(createEmptyStructValue());
   }

   protected OnDemandOfferInstance(StructValue __dynamicStructureFields) {
      Validate.notNull(__dynamicStructureFields);
      this.__dynamicStructureFields = __dynamicStructureFields;
   }

   public String getProductType() {
      return this.productType;
   }

   public void setProductType(String productType) {
      this.productType = productType;
   }

   public String getName() {
      return this.name;
   }

   public void setName(String name) {
      this.name = name;
   }

   public String getCurrency() {
      return this.currency;
   }

   public void setCurrency(String currency) {
      this.currency = currency;
   }

   public String getRegion() {
      return this.region;
   }

   public void setRegion(String region) {
      this.region = region;
   }

   public String getUnitPrice() {
      return this.unitPrice;
   }

   public void setUnitPrice(String unitPrice) {
      this.unitPrice = unitPrice;
   }

   public String getMonthlyCost() {
      return this.monthlyCost;
   }

   public void setMonthlyCost(String monthlyCost) {
      this.monthlyCost = monthlyCost;
   }

   public String getVersion() {
      return this.version;
   }

   public void setVersion(String version) {
      this.version = version;
   }

   public String getDescription() {
      return this.description;
   }

   public void setDescription(String description) {
      this.description = description;
   }

   public StructType _getType() {
      return StructDefinitions.onDemandOfferInstance;
   }

   public StructValue _getDataValue() {
      StructValue dataValue = this.__dynamicStructureFields.copy();
      this._updateDataValue(dataValue);
      return dataValue;
   }

   protected void _updateDataValue(StructValue structValue) {
      structValue.setField("product_type", BindingsUtil.toDataValue(this.productType, this._getType().getField("product_type")));
      structValue.setField("name", BindingsUtil.toDataValue(this.name, this._getType().getField("name")));
      structValue.setField("currency", BindingsUtil.toDataValue(this.currency, this._getType().getField("currency")));
      structValue.setField("region", BindingsUtil.toDataValue(this.region, this._getType().getField("region")));
      structValue.setField("unit_price", BindingsUtil.toDataValue(this.unitPrice, this._getType().getField("unit_price")));
      structValue.setField("monthly_cost", BindingsUtil.toDataValue(this.monthlyCost, this._getType().getField("monthly_cost")));
      structValue.setField("version", BindingsUtil.toDataValue(this.version, this._getType().getField("version")));
      structValue.setField("description", BindingsUtil.toDataValue(this.description, this._getType().getField("description")));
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
      return StructDefinitions.onDemandOfferInstance;
   }

   public String _getCanonicalName() {
      return this.__dynamicStructureFields.getName();
   }

   public static String _getCanonicalTypeName() {
      return _getClassType().getName();
   }

   public static OnDemandOfferInstance _newInstance(StructValue structValue) {
      return new OnDemandOfferInstance(structValue);
   }

   private static StructValue createEmptyStructValue() {
      return new StructValue(StructDefinitions.onDemandOfferInstance.getName());
   }

   public static final class Builder {
      private String productType;
      private String name;
      private String currency;
      private String region;
      private String unitPrice;
      private String monthlyCost;
      private String version;
      private String description;

      public Builder(String productType, String name, String currency, String region, String unitPrice, String monthlyCost, String version, String description) {
         this.productType = productType;
         this.name = name;
         this.currency = currency;
         this.region = region;
         this.unitPrice = unitPrice;
         this.monthlyCost = monthlyCost;
         this.version = version;
         this.description = description;
      }

      public OnDemandOfferInstance build() {
         OnDemandOfferInstance result = new OnDemandOfferInstance();
         result.setProductType(this.productType);
         result.setName(this.name);
         result.setCurrency(this.currency);
         result.setRegion(this.region);
         result.setUnitPrice(this.unitPrice);
         result.setMonthlyCost(this.monthlyCost);
         result.setVersion(this.version);
         result.setDescription(this.description);
         return result;
      }
   }
}
