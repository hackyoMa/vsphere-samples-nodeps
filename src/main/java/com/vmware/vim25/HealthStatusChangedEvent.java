package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "HealthStatusChangedEvent",
   propOrder = {"componentId", "oldStatus", "newStatus", "componentName", "serviceId"}
)
public class HealthStatusChangedEvent extends Event {
   @XmlElement(
      required = true
   )
   protected String componentId;
   @XmlElement(
      required = true
   )
   protected String oldStatus;
   @XmlElement(
      required = true
   )
   protected String newStatus;
   @XmlElement(
      required = true
   )
   protected String componentName;
   protected String serviceId;

   public String getComponentId() {
      return this.componentId;
   }

   public void setComponentId(String var1) {
      this.componentId = var1;
   }

   public String getOldStatus() {
      return this.oldStatus;
   }

   public void setOldStatus(String var1) {
      this.oldStatus = var1;
   }

   public String getNewStatus() {
      return this.newStatus;
   }

   public void setNewStatus(String var1) {
      this.newStatus = var1;
   }

   public String getComponentName() {
      return this.componentName;
   }

   public void setComponentName(String var1) {
      this.componentName = var1;
   }

   public String getServiceId() {
      return this.serviceId;
   }

   public void setServiceId(String var1) {
      this.serviceId = var1;
   }
}
