package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "SourceNodeSpec",
   propOrder = {"managementVc", "activeVc"}
)
public class SourceNodeSpec extends DynamicData {
   @XmlElement(
      required = true
   )
   protected ServiceLocator managementVc;
   @XmlElement(
      required = true
   )
   protected ManagedObjectReference activeVc;

   public ServiceLocator getManagementVc() {
      return this.managementVc;
   }

   public void setManagementVc(ServiceLocator var1) {
      this.managementVc = var1;
   }

   public ManagedObjectReference getActiveVc() {
      return this.activeVc;
   }

   public void setActiveVc(ManagedObjectReference var1) {
      this.activeVc = var1;
   }
}
