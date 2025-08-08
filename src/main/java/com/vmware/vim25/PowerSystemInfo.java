package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "PowerSystemInfo",
   propOrder = {"currentPolicy"}
)
public class PowerSystemInfo extends DynamicData {
   @XmlElement(
      required = true
   )
   protected HostPowerPolicy currentPolicy;

   public HostPowerPolicy getCurrentPolicy() {
      return this.currentPolicy;
   }

   public void setCurrentPolicy(HostPowerPolicy var1) {
      this.currentPolicy = var1;
   }
}
