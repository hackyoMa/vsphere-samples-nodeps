package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "VmFaultToleranceTooManyVMsOnHost",
   propOrder = {"hostName", "maxNumFtVms"}
)
public class VmFaultToleranceTooManyVMsOnHost extends InsufficientResourcesFault {
   protected String hostName;
   protected int maxNumFtVms;

   public String getHostName() {
      return this.hostName;
   }

   public void setHostName(String var1) {
      this.hostName = var1;
   }

   public int getMaxNumFtVms() {
      return this.maxNumFtVms;
   }

   public void setMaxNumFtVms(int var1) {
      this.maxNumFtVms = var1;
   }
}
