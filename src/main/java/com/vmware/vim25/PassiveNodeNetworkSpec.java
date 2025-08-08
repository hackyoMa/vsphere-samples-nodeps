package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "PassiveNodeNetworkSpec",
   propOrder = {"failoverIpSettings"}
)
public class PassiveNodeNetworkSpec extends NodeNetworkSpec {
   protected CustomizationIPSettings failoverIpSettings;

   public CustomizationIPSettings getFailoverIpSettings() {
      return this.failoverIpSettings;
   }

   public void setFailoverIpSettings(CustomizationIPSettings var1) {
      this.failoverIpSettings = var1;
   }
}
