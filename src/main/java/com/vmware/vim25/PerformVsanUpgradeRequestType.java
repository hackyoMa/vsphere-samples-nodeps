package com.vmware.vim25;

import java.util.ArrayList;
import java.util.List;
import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "PerformVsanUpgradeRequestType",
   propOrder = {"_this", "cluster", "performObjectUpgrade", "downgradeFormat", "allowReducedRedundancy", "excludeHosts"}
)
public class PerformVsanUpgradeRequestType {
   @XmlElement(
      required = true
   )
   protected ManagedObjectReference _this;
   @XmlElement(
      required = true
   )
   protected ManagedObjectReference cluster;
   protected Boolean performObjectUpgrade;
   protected Boolean downgradeFormat;
   protected Boolean allowReducedRedundancy;
   protected List<ManagedObjectReference> excludeHosts;

   public ManagedObjectReference getThis() {
      return this._this;
   }

   public void setThis(ManagedObjectReference var1) {
      this._this = var1;
   }

   public ManagedObjectReference getCluster() {
      return this.cluster;
   }

   public void setCluster(ManagedObjectReference var1) {
      this.cluster = var1;
   }

   public Boolean isPerformObjectUpgrade() {
      return this.performObjectUpgrade;
   }

   public void setPerformObjectUpgrade(Boolean var1) {
      this.performObjectUpgrade = var1;
   }

   public Boolean isDowngradeFormat() {
      return this.downgradeFormat;
   }

   public void setDowngradeFormat(Boolean var1) {
      this.downgradeFormat = var1;
   }

   public Boolean isAllowReducedRedundancy() {
      return this.allowReducedRedundancy;
   }

   public void setAllowReducedRedundancy(Boolean var1) {
      this.allowReducedRedundancy = var1;
   }

   public List<ManagedObjectReference> getExcludeHosts() {
      if (this.excludeHosts == null) {
         this.excludeHosts = new ArrayList();
      }

      return this.excludeHosts;
   }
}
