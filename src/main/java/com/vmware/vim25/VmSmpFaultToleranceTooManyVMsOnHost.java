package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "VmSmpFaultToleranceTooManyVMsOnHost",
   propOrder = {"hostName", "maxNumSmpFtVms"}
)
public class VmSmpFaultToleranceTooManyVMsOnHost extends InsufficientResourcesFault {
   protected String hostName;
   protected int maxNumSmpFtVms;

   public String getHostName() {
      return this.hostName;
   }

   public void setHostName(String var1) {
      this.hostName = var1;
   }

   public int getMaxNumSmpFtVms() {
      return this.maxNumSmpFtVms;
   }

   public void setMaxNumSmpFtVms(int var1) {
      this.maxNumSmpFtVms = var1;
   }
}
