package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlSeeAlso;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "VsanUpgradeSystemPreflightCheckIssue",
   propOrder = {"msg"}
)
@XmlSeeAlso({VsanUpgradeSystemNotEnoughFreeCapacityIssue.class, VsanUpgradeSystemHostsDisconnectedIssue.class, VsanUpgradeSystemWrongEsxVersionIssue.class, VsanUpgradeSystemNetworkPartitionIssue.class, VsanUpgradeSystemRogueHostsInClusterIssue.class, VsanUpgradeSystemAPIBrokenIssue.class, VsanUpgradeSystemMissingHostsInClusterIssue.class, VsanUpgradeSystemV2ObjectsPresentDuringDowngradeIssue.class, VsanUpgradeSystemAutoClaimEnabledOnHostsIssue.class})
public class VsanUpgradeSystemPreflightCheckIssue extends DynamicData {
   @XmlElement(
      required = true
   )
   protected String msg;

   public String getMsg() {
      return this.msg;
   }

   public void setMsg(String var1) {
      this.msg = var1;
   }
}
