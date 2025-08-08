package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "PerformVsanUpgradePreflightCheckRequestType",
   propOrder = {"_this", "cluster", "downgradeFormat"}
)
public class PerformVsanUpgradePreflightCheckRequestType {
   @XmlElement(
      required = true
   )
   protected ManagedObjectReference _this;
   @XmlElement(
      required = true
   )
   protected ManagedObjectReference cluster;
   protected Boolean downgradeFormat;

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

   public Boolean isDowngradeFormat() {
      return this.downgradeFormat;
   }

   public void setDowngradeFormat(Boolean var1) {
      this.downgradeFormat = var1;
   }
}
