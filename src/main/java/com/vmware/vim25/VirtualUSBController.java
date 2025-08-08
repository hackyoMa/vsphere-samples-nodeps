package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "VirtualUSBController",
   propOrder = {"autoConnectDevices", "ehciEnabled"}
)
public class VirtualUSBController extends VirtualController {
   protected Boolean autoConnectDevices;
   protected Boolean ehciEnabled;

   public Boolean isAutoConnectDevices() {
      return this.autoConnectDevices;
   }

   public void setAutoConnectDevices(Boolean var1) {
      this.autoConnectDevices = var1;
   }

   public Boolean isEhciEnabled() {
      return this.ehciEnabled;
   }

   public void setEhciEnabled(Boolean var1) {
      this.ehciEnabled = var1;
   }
}
