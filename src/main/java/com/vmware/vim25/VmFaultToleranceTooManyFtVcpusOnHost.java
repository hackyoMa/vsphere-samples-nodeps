package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "VmFaultToleranceTooManyFtVcpusOnHost",
   propOrder = {"hostName", "maxNumFtVcpus"}
)
public class VmFaultToleranceTooManyFtVcpusOnHost extends InsufficientResourcesFault {
   protected String hostName;
   protected int maxNumFtVcpus;

   public String getHostName() {
      return this.hostName;
   }

   public void setHostName(String var1) {
      this.hostName = var1;
   }

   public int getMaxNumFtVcpus() {
      return this.maxNumFtVcpus;
   }

   public void setMaxNumFtVcpus(int var1) {
      this.maxNumFtVcpus = var1;
   }
}
