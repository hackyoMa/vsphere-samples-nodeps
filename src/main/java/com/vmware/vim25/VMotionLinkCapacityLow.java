package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "VMotionLinkCapacityLow",
   propOrder = {"network"}
)
public class VMotionLinkCapacityLow extends VMotionInterfaceIssue {
   @XmlElement(
      required = true
   )
   protected String network;

   public String getNetwork() {
      return this.network;
   }

   public void setNetwork(String var1) {
      this.network = var1;
   }
}
