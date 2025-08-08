package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "DvsPortDisconnectedEvent",
   propOrder = {"portKey", "connectee"}
)
public class DvsPortDisconnectedEvent extends DvsEvent {
   @XmlElement(
      required = true
   )
   protected String portKey;
   protected DistributedVirtualSwitchPortConnectee connectee;

   public String getPortKey() {
      return this.portKey;
   }

   public void setPortKey(String var1) {
      this.portKey = var1;
   }

   public DistributedVirtualSwitchPortConnectee getConnectee() {
      return this.connectee;
   }

   public void setConnectee(DistributedVirtualSwitchPortConnectee var1) {
      this.connectee = var1;
   }
}
