package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "PassiveNodeDeploymentSpec",
   propOrder = {"failoverIpSettings"}
)
public class PassiveNodeDeploymentSpec extends NodeDeploymentSpec {
   protected CustomizationIPSettings failoverIpSettings;

   public CustomizationIPSettings getFailoverIpSettings() {
      return this.failoverIpSettings;
   }

   public void setFailoverIpSettings(CustomizationIPSettings var1) {
      this.failoverIpSettings = var1;
   }
}
