package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "FailoverNodeInfo",
   propOrder = {"clusterIpSettings", "failoverIp", "biosUuid"}
)
public class FailoverNodeInfo extends DynamicData {
   @XmlElement(
      required = true
   )
   protected CustomizationIPSettings clusterIpSettings;
   protected CustomizationIPSettings failoverIp;
   protected String biosUuid;

   public CustomizationIPSettings getClusterIpSettings() {
      return this.clusterIpSettings;
   }

   public void setClusterIpSettings(CustomizationIPSettings var1) {
      this.clusterIpSettings = var1;
   }

   public CustomizationIPSettings getFailoverIp() {
      return this.failoverIp;
   }

   public void setFailoverIp(CustomizationIPSettings var1) {
      this.failoverIp = var1;
   }

   public String getBiosUuid() {
      return this.biosUuid;
   }

   public void setBiosUuid(String var1) {
      this.biosUuid = var1;
   }
}
