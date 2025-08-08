package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "EVCAdmissionFailedCPUVendor",
   propOrder = {"clusterCPUVendor", "hostCPUVendor"}
)
public class EVCAdmissionFailedCPUVendor extends EVCAdmissionFailed {
   @XmlElement(
      required = true
   )
   protected String clusterCPUVendor;
   @XmlElement(
      required = true
   )
   protected String hostCPUVendor;

   public String getClusterCPUVendor() {
      return this.clusterCPUVendor;
   }

   public void setClusterCPUVendor(String var1) {
      this.clusterCPUVendor = var1;
   }

   public String getHostCPUVendor() {
      return this.hostCPUVendor;
   }

   public void setHostCPUVendor(String var1) {
      this.hostCPUVendor = var1;
   }
}
