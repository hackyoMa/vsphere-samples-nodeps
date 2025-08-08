package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "VirtualCdromRemotePassthroughBackingInfo",
   propOrder = {"exclusive"}
)
public class VirtualCdromRemotePassthroughBackingInfo extends VirtualDeviceRemoteDeviceBackingInfo {
   protected boolean exclusive;

   public boolean isExclusive() {
      return this.exclusive;
   }

   public void setExclusive(boolean var1) {
      this.exclusive = var1;
   }
}
