package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "HostHyperThreadScheduleInfo",
   propOrder = {"available", "active", "config"}
)
public class HostHyperThreadScheduleInfo extends DynamicData {
   protected boolean available;
   protected boolean active;
   protected boolean config;

   public boolean isAvailable() {
      return this.available;
   }

   public void setAvailable(boolean var1) {
      this.available = var1;
   }

   public boolean isActive() {
      return this.active;
   }

   public void setActive(boolean var1) {
      this.active = var1;
   }

   public boolean isConfig() {
      return this.config;
   }

   public void setConfig(boolean var1) {
      this.config = var1;
   }
}
