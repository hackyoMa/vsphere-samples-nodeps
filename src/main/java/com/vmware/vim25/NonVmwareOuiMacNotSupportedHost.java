package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "NonVmwareOuiMacNotSupportedHost",
   propOrder = {"hostName"}
)
public class NonVmwareOuiMacNotSupportedHost extends NotSupportedHost {
   @XmlElement(
      required = true
   )
   protected String hostName;

   public String getHostName() {
      return this.hostName;
   }

   public void setHostName(String var1) {
      this.hostName = var1;
   }
}
