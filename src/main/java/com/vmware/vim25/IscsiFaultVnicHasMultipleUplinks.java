package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "IscsiFaultVnicHasMultipleUplinks",
   propOrder = {"vnicDevice"}
)
public class IscsiFaultVnicHasMultipleUplinks extends IscsiFault {
   @XmlElement(
      required = true
   )
   protected String vnicDevice;

   public String getVnicDevice() {
      return this.vnicDevice;
   }

   public void setVnicDevice(String var1) {
      this.vnicDevice = var1;
   }
}
