package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlSeeAlso;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "DvsFilterConfig",
   propOrder = {"key", "agentName", "slotNumber", "parameters", "onFailure"}
)
@XmlSeeAlso({DvsTrafficFilterConfig.class, DvsFilterConfigSpec.class})
public class DvsFilterConfig extends InheritablePolicy {
   protected String key;
   protected String agentName;
   protected String slotNumber;
   protected DvsFilterParameter parameters;
   protected String onFailure;

   public String getKey() {
      return this.key;
   }

   public void setKey(String var1) {
      this.key = var1;
   }

   public String getAgentName() {
      return this.agentName;
   }

   public void setAgentName(String var1) {
      this.agentName = var1;
   }

   public String getSlotNumber() {
      return this.slotNumber;
   }

   public void setSlotNumber(String var1) {
      this.slotNumber = var1;
   }

   public DvsFilterParameter getParameters() {
      return this.parameters;
   }

   public void setParameters(DvsFilterParameter var1) {
      this.parameters = var1;
   }

   public String getOnFailure() {
      return this.onFailure;
   }

   public void setOnFailure(String var1) {
      this.onFailure = var1;
   }
}
