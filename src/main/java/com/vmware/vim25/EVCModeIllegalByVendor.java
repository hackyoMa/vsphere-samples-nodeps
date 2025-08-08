package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "EVCModeIllegalByVendor",
   propOrder = {"clusterCPUVendor", "modeCPUVendor"}
)
public class EVCModeIllegalByVendor extends EVCConfigFault {
   @XmlElement(
      required = true
   )
   protected String clusterCPUVendor;
   @XmlElement(
      required = true
   )
   protected String modeCPUVendor;

   public String getClusterCPUVendor() {
      return this.clusterCPUVendor;
   }

   public void setClusterCPUVendor(String var1) {
      this.clusterCPUVendor = var1;
   }

   public String getModeCPUVendor() {
      return this.modeCPUVendor;
   }

   public void setModeCPUVendor(String var1) {
      this.modeCPUVendor = var1;
   }
}
