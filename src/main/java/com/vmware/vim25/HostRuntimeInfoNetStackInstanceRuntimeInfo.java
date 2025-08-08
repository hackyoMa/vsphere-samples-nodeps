package com.vmware.vim25;

import java.util.ArrayList;
import java.util.List;
import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "HostRuntimeInfoNetStackInstanceRuntimeInfo",
   propOrder = {"netStackInstanceKey", "state", "vmknicKeys", "maxNumberOfConnections", "currentIpV6Enabled"}
)
public class HostRuntimeInfoNetStackInstanceRuntimeInfo extends DynamicData {
   @XmlElement(
      required = true
   )
   protected String netStackInstanceKey;
   protected String state;
   protected List<String> vmknicKeys;
   protected Integer maxNumberOfConnections;
   protected Boolean currentIpV6Enabled;

   public String getNetStackInstanceKey() {
      return this.netStackInstanceKey;
   }

   public void setNetStackInstanceKey(String var1) {
      this.netStackInstanceKey = var1;
   }

   public String getState() {
      return this.state;
   }

   public void setState(String var1) {
      this.state = var1;
   }

   public List<String> getVmknicKeys() {
      if (this.vmknicKeys == null) {
         this.vmknicKeys = new ArrayList();
      }

      return this.vmknicKeys;
   }

   public Integer getMaxNumberOfConnections() {
      return this.maxNumberOfConnections;
   }

   public void setMaxNumberOfConnections(Integer var1) {
      this.maxNumberOfConnections = var1;
   }

   public Boolean isCurrentIpV6Enabled() {
      return this.currentIpV6Enabled;
   }

   public void setCurrentIpV6Enabled(Boolean var1) {
      this.currentIpV6Enabled = var1;
   }
}
