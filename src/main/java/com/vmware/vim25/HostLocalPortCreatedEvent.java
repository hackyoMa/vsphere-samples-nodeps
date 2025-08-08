package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "HostLocalPortCreatedEvent",
   propOrder = {"hostLocalPort"}
)
public class HostLocalPortCreatedEvent extends DvsEvent {
   @XmlElement(
      required = true
   )
   protected DVSHostLocalPortInfo hostLocalPort;

   public DVSHostLocalPortInfo getHostLocalPort() {
      return this.hostLocalPort;
   }

   public void setHostLocalPort(DVSHostLocalPortInfo var1) {
      this.hostLocalPort = var1;
   }
}
