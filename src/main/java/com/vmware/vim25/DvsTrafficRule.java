package com.vmware.vim25;

import java.util.ArrayList;
import java.util.List;
import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "DvsTrafficRule",
   propOrder = {"key", "description", "sequence", "qualifier", "action", "direction"}
)
public class DvsTrafficRule extends DynamicData {
   protected String key;
   protected String description;
   protected Integer sequence;
   protected List<DvsNetworkRuleQualifier> qualifier;
   protected DvsNetworkRuleAction action;
   protected String direction;

   public String getKey() {
      return this.key;
   }

   public void setKey(String var1) {
      this.key = var1;
   }

   public String getDescription() {
      return this.description;
   }

   public void setDescription(String var1) {
      this.description = var1;
   }

   public Integer getSequence() {
      return this.sequence;
   }

   public void setSequence(Integer var1) {
      this.sequence = var1;
   }

   public List<DvsNetworkRuleQualifier> getQualifier() {
      if (this.qualifier == null) {
         this.qualifier = new ArrayList();
      }

      return this.qualifier;
   }

   public DvsNetworkRuleAction getAction() {
      return this.action;
   }

   public void setAction(DvsNetworkRuleAction var1) {
      this.action = var1;
   }

   public String getDirection() {
      return this.direction;
   }

   public void setDirection(String var1) {
      this.direction = var1;
   }
}
