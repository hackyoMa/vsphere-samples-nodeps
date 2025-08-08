package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlSeeAlso;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "HostFibreChannelTargetTransport",
   propOrder = {"portWorldWideName", "nodeWorldWideName"}
)
@XmlSeeAlso({HostFibreChannelOverEthernetTargetTransport.class})
public class HostFibreChannelTargetTransport extends HostTargetTransport {
   protected long portWorldWideName;
   protected long nodeWorldWideName;

   public long getPortWorldWideName() {
      return this.portWorldWideName;
   }

   public void setPortWorldWideName(long var1) {
      this.portWorldWideName = var1;
   }

   public long getNodeWorldWideName() {
      return this.nodeWorldWideName;
   }

   public void setNodeWorldWideName(long var1) {
      this.nodeWorldWideName = var1;
   }
}
