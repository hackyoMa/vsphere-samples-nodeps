package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "VirtualSerialPortPipeBackingInfo",
   propOrder = {"endpoint", "noRxLoss"}
)
public class VirtualSerialPortPipeBackingInfo extends VirtualDevicePipeBackingInfo {
   @XmlElement(
      required = true
   )
   protected String endpoint;
   protected Boolean noRxLoss;

   public String getEndpoint() {
      return this.endpoint;
   }

   public void setEndpoint(String var1) {
      this.endpoint = var1;
   }

   public Boolean isNoRxLoss() {
      return this.noRxLoss;
   }

   public void setNoRxLoss(Boolean var1) {
      this.noRxLoss = var1;
   }
}
