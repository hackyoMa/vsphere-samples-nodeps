package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "VnicPortArgument",
   propOrder = {"vnic", "port"}
)
public class VnicPortArgument extends DynamicData {
   @XmlElement(
      required = true
   )
   protected String vnic;
   @XmlElement(
      required = true
   )
   protected DistributedVirtualSwitchPortConnection port;

   public String getVnic() {
      return this.vnic;
   }

   public void setVnic(String var1) {
      this.vnic = var1;
   }

   public DistributedVirtualSwitchPortConnection getPort() {
      return this.port;
   }

   public void setPort(DistributedVirtualSwitchPortConnection var1) {
      this.port = var1;
   }
}
