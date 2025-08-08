package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "VirtualAppSummary",
   propOrder = {"product", "vAppState", "suspended", "installBootRequired", "instanceUuid"}
)
public class VirtualAppSummary extends ResourcePoolSummary {
   protected VAppProductInfo product;
   protected VirtualAppVAppState vAppState;
   protected Boolean suspended;
   protected Boolean installBootRequired;
   protected String instanceUuid;

   public VAppProductInfo getProduct() {
      return this.product;
   }

   public void setProduct(VAppProductInfo var1) {
      this.product = var1;
   }

   public VirtualAppVAppState getVAppState() {
      return this.vAppState;
   }

   public void setVAppState(VirtualAppVAppState var1) {
      this.vAppState = var1;
   }

   public Boolean isSuspended() {
      return this.suspended;
   }

   public void setSuspended(Boolean var1) {
      this.suspended = var1;
   }

   public Boolean isInstallBootRequired() {
      return this.installBootRequired;
   }

   public void setInstallBootRequired(Boolean var1) {
      this.installBootRequired = var1;
   }

   public String getInstanceUuid() {
      return this.instanceUuid;
   }

   public void setInstanceUuid(String var1) {
      this.instanceUuid = var1;
   }
}
