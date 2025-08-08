package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "VsanHostIpConfig",
   propOrder = {"upstreamIpAddress", "downstreamIpAddress"}
)
public class VsanHostIpConfig extends DynamicData {
   @XmlElement(
      required = true
   )
   protected String upstreamIpAddress;
   @XmlElement(
      required = true
   )
   protected String downstreamIpAddress;

   public String getUpstreamIpAddress() {
      return this.upstreamIpAddress;
   }

   public void setUpstreamIpAddress(String var1) {
      this.upstreamIpAddress = var1;
   }

   public String getDownstreamIpAddress() {
      return this.downstreamIpAddress;
   }

   public void setDownstreamIpAddress(String var1) {
      this.downstreamIpAddress = var1;
   }
}
