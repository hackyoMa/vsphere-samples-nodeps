package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "DvsRateLimitNetworkRuleAction",
   propOrder = {"packetsPerSecond"}
)
public class DvsRateLimitNetworkRuleAction extends DvsNetworkRuleAction {
   protected int packetsPerSecond;

   public int getPacketsPerSecond() {
      return this.packetsPerSecond;
   }

   public void setPacketsPerSecond(int var1) {
      this.packetsPerSecond = var1;
   }
}
