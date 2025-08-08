package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "VirtualCdromRemotePassthroughBackingOption",
   propOrder = {"exclusive"}
)
public class VirtualCdromRemotePassthroughBackingOption extends VirtualDeviceRemoteDeviceBackingOption {
   @XmlElement(
      required = true
   )
   protected BoolOption exclusive;

   public BoolOption getExclusive() {
      return this.exclusive;
   }

   public void setExclusive(BoolOption var1) {
      this.exclusive = var1;
   }
}
