package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "ExtExtendedProductInfo",
   propOrder = {"companyUrl", "productUrl", "managementUrl", "self"}
)
public class ExtExtendedProductInfo extends DynamicData {
   protected String companyUrl;
   protected String productUrl;
   protected String managementUrl;
   protected ManagedObjectReference self;

   public String getCompanyUrl() {
      return this.companyUrl;
   }

   public void setCompanyUrl(String var1) {
      this.companyUrl = var1;
   }

   public String getProductUrl() {
      return this.productUrl;
   }

   public void setProductUrl(String var1) {
      this.productUrl = var1;
   }

   public String getManagementUrl() {
      return this.managementUrl;
   }

   public void setManagementUrl(String var1) {
      this.managementUrl = var1;
   }

   public ManagedObjectReference getSelf() {
      return this.self;
   }

   public void setSelf(ManagedObjectReference var1) {
      this.self = var1;
   }
}
