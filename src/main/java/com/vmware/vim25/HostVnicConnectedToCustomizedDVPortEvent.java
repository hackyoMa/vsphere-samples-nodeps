package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "HostVnicConnectedToCustomizedDVPortEvent",
   propOrder = {"vnic", "prevPortKey"}
)
public class HostVnicConnectedToCustomizedDVPortEvent extends HostEvent {
   @XmlElement(
      required = true
   )
   protected VnicPortArgument vnic;
   protected String prevPortKey;

   public VnicPortArgument getVnic() {
      return this.vnic;
   }

   public void setVnic(VnicPortArgument var1) {
      this.vnic = var1;
   }

   public String getPrevPortKey() {
      return this.prevPortKey;
   }

   public void setPrevPortKey(String var1) {
      this.prevPortKey = var1;
   }
}
