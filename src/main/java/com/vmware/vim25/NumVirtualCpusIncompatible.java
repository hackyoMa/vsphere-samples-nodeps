package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "NumVirtualCpusIncompatible",
   propOrder = {"reason", "numCpu"}
)
public class NumVirtualCpusIncompatible extends VmConfigFault {
   @XmlElement(
      required = true
   )
   protected String reason;
   protected int numCpu;

   public String getReason() {
      return this.reason;
   }

   public void setReason(String var1) {
      this.reason = var1;
   }

   public int getNumCpu() {
      return this.numCpu;
   }

   public void setNumCpu(int var1) {
      this.numCpu = var1;
   }
}
