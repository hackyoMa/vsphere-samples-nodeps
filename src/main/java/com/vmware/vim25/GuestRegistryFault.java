package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlSeeAlso;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "GuestRegistryFault",
   propOrder = {"windowsSystemErrorCode"}
)
@XmlSeeAlso({GuestRegistryValueFault.class, GuestRegistryKeyFault.class})
public class GuestRegistryFault extends GuestOperationsFault {
   protected long windowsSystemErrorCode;

   public long getWindowsSystemErrorCode() {
      return this.windowsSystemErrorCode;
   }

   public void setWindowsSystemErrorCode(long var1) {
      this.windowsSystemErrorCode = var1;
   }
}
