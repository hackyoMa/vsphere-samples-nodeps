package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "IncompatibleHostForVmReplication",
   propOrder = {"vmName", "hostName", "reason"}
)
public class IncompatibleHostForVmReplication extends ReplicationFault {
   @XmlElement(
      required = true
   )
   protected String vmName;
   @XmlElement(
      required = true
   )
   protected String hostName;
   @XmlElement(
      required = true
   )
   protected String reason;

   public String getVmName() {
      return this.vmName;
   }

   public void setVmName(String var1) {
      this.vmName = var1;
   }

   public String getHostName() {
      return this.hostName;
   }

   public void setHostName(String var1) {
      this.hostName = var1;
   }

   public String getReason() {
      return this.reason;
   }

   public void setReason(String var1) {
      this.reason = var1;
   }
}
