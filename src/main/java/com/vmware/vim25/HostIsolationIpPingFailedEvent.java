package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "HostIsolationIpPingFailedEvent",
   propOrder = {"isolationIp"}
)
public class HostIsolationIpPingFailedEvent extends HostDasEvent {
   @XmlElement(
      required = true
   )
   protected String isolationIp;

   public String getIsolationIp() {
      return this.isolationIp;
   }

   public void setIsolationIp(String var1) {
      this.isolationIp = var1;
   }
}
