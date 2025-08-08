package com.vmware.vim25;

import java.util.ArrayList;
import java.util.List;
import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "DVSCapability",
   propOrder = {"dvsOperationSupported", "dvPortGroupOperationSupported", "dvPortOperationSupported", "compatibleHostComponentProductInfo", "featuresSupported"}
)
public class DVSCapability extends DynamicData {
   protected Boolean dvsOperationSupported;
   protected Boolean dvPortGroupOperationSupported;
   protected Boolean dvPortOperationSupported;
   protected List<DistributedVirtualSwitchHostProductSpec> compatibleHostComponentProductInfo;
   protected DVSFeatureCapability featuresSupported;

   public Boolean isDvsOperationSupported() {
      return this.dvsOperationSupported;
   }

   public void setDvsOperationSupported(Boolean var1) {
      this.dvsOperationSupported = var1;
   }

   public Boolean isDvPortGroupOperationSupported() {
      return this.dvPortGroupOperationSupported;
   }

   public void setDvPortGroupOperationSupported(Boolean var1) {
      this.dvPortGroupOperationSupported = var1;
   }

   public Boolean isDvPortOperationSupported() {
      return this.dvPortOperationSupported;
   }

   public void setDvPortOperationSupported(Boolean var1) {
      this.dvPortOperationSupported = var1;
   }

   public List<DistributedVirtualSwitchHostProductSpec> getCompatibleHostComponentProductInfo() {
      if (this.compatibleHostComponentProductInfo == null) {
         this.compatibleHostComponentProductInfo = new ArrayList();
      }

      return this.compatibleHostComponentProductInfo;
   }

   public DVSFeatureCapability getFeaturesSupported() {
      return this.featuresSupported;
   }

   public void setFeaturesSupported(DVSFeatureCapability var1) {
      this.featuresSupported = var1;
   }
}
