package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlSeeAlso;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "HostFibreChannelHba",
   propOrder = {"portWorldWideName", "nodeWorldWideName", "portType", "speed"}
)
@XmlSeeAlso({HostFibreChannelOverEthernetHba.class})
public class HostFibreChannelHba extends HostHostBusAdapter {
   protected long portWorldWideName;
   protected long nodeWorldWideName;
   @XmlElement(
      required = true
   )
   protected FibreChannelPortType portType;
   protected long speed;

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

   public FibreChannelPortType getPortType() {
      return this.portType;
   }

   public void setPortType(FibreChannelPortType var1) {
      this.portType = var1;
   }

   public long getSpeed() {
      return this.speed;
   }

   public void setSpeed(long var1) {
      this.speed = var1;
   }
}
