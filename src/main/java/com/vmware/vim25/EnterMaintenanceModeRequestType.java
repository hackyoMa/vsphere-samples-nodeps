package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "EnterMaintenanceModeRequestType",
   propOrder = {"_this", "timeout", "evacuatePoweredOffVms", "maintenanceSpec"}
)
public class EnterMaintenanceModeRequestType {
   @XmlElement(
      required = true
   )
   protected ManagedObjectReference _this;
   protected int timeout;
   protected Boolean evacuatePoweredOffVms;
   protected HostMaintenanceSpec maintenanceSpec;

   public ManagedObjectReference getThis() {
      return this._this;
   }

   public void setThis(ManagedObjectReference var1) {
      this._this = var1;
   }

   public int getTimeout() {
      return this.timeout;
   }

   public void setTimeout(int var1) {
      this.timeout = var1;
   }

   public Boolean isEvacuatePoweredOffVms() {
      return this.evacuatePoweredOffVms;
   }

   public void setEvacuatePoweredOffVms(Boolean var1) {
      this.evacuatePoweredOffVms = var1;
   }

   public HostMaintenanceSpec getMaintenanceSpec() {
      return this.maintenanceSpec;
   }

   public void setMaintenanceSpec(HostMaintenanceSpec var1) {
      this.maintenanceSpec = var1;
   }
}
