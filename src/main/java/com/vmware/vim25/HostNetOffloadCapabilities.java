package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "HostNetOffloadCapabilities",
   propOrder = {"csumOffload", "tcpSegmentation", "zeroCopyXmit"}
)
public class HostNetOffloadCapabilities extends DynamicData {
   protected Boolean csumOffload;
   protected Boolean tcpSegmentation;
   protected Boolean zeroCopyXmit;

   public Boolean isCsumOffload() {
      return this.csumOffload;
   }

   public void setCsumOffload(Boolean var1) {
      this.csumOffload = var1;
   }

   public Boolean isTcpSegmentation() {
      return this.tcpSegmentation;
   }

   public void setTcpSegmentation(Boolean var1) {
      this.tcpSegmentation = var1;
   }

   public Boolean isZeroCopyXmit() {
      return this.zeroCopyXmit;
   }

   public void setZeroCopyXmit(Boolean var1) {
      this.zeroCopyXmit = var1;
   }
}
