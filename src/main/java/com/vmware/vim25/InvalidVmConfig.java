package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlSeeAlso;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "InvalidVmConfig",
   propOrder = {"property"}
)
@XmlSeeAlso({TooManyDevices.class, UnsupportedGuest.class, VmWwnConflict.class, InvalidDeviceSpec.class, SwapPlacementOverrideNotSupported.class})
public class InvalidVmConfig extends VmConfigFault {
   protected String property;

   public String getProperty() {
      return this.property;
   }

   public void setProperty(String var1) {
      this.property = var1;
   }
}
