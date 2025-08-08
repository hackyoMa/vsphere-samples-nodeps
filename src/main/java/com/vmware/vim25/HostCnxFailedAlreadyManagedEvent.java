package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "HostCnxFailedAlreadyManagedEvent",
   propOrder = {"serverName"}
)
public class HostCnxFailedAlreadyManagedEvent extends HostEvent {
   @XmlElement(
      required = true
   )
   protected String serverName;

   public String getServerName() {
      return this.serverName;
   }

   public void setServerName(String var1) {
      this.serverName = var1;
   }
}
