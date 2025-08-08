package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "EvacuateVsanNodeRequestType",
   propOrder = {"_this", "maintenanceSpec", "timeout"}
)
public class EvacuateVsanNodeRequestType {
   @XmlElement(
      required = true
   )
   protected ManagedObjectReference _this;
   @XmlElement(
      required = true
   )
   protected HostMaintenanceSpec maintenanceSpec;
   protected int timeout;

   public ManagedObjectReference getThis() {
      return this._this;
   }

   public void setThis(ManagedObjectReference var1) {
      this._this = var1;
   }

   public HostMaintenanceSpec getMaintenanceSpec() {
      return this.maintenanceSpec;
   }

   public void setMaintenanceSpec(HostMaintenanceSpec var1) {
      this.maintenanceSpec = var1;
   }

   public int getTimeout() {
      return this.timeout;
   }

   public void setTimeout(int var1) {
      this.timeout = var1;
   }
}
