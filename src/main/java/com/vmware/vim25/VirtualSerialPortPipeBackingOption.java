package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "VirtualSerialPortPipeBackingOption",
   propOrder = {"endpoint", "noRxLoss"}
)
public class VirtualSerialPortPipeBackingOption extends VirtualDevicePipeBackingOption {
   @XmlElement(
      required = true
   )
   protected ChoiceOption endpoint;
   @XmlElement(
      required = true
   )
   protected BoolOption noRxLoss;

   public ChoiceOption getEndpoint() {
      return this.endpoint;
   }

   public void setEndpoint(ChoiceOption var1) {
      this.endpoint = var1;
   }

   public BoolOption getNoRxLoss() {
      return this.noRxLoss;
   }

   public void setNoRxLoss(BoolOption var1) {
      this.noRxLoss = var1;
   }
}
