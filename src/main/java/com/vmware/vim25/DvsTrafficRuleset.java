package com.vmware.vim25;

import java.util.ArrayList;
import java.util.List;
import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "DvsTrafficRuleset",
   propOrder = {"key", "enabled", "precedence", "rules"}
)
public class DvsTrafficRuleset extends DynamicData {
   protected String key;
   protected Boolean enabled;
   protected Integer precedence;
   protected List<DvsTrafficRule> rules;

   public String getKey() {
      return this.key;
   }

   public void setKey(String var1) {
      this.key = var1;
   }

   public Boolean isEnabled() {
      return this.enabled;
   }

   public void setEnabled(Boolean var1) {
      this.enabled = var1;
   }

   public Integer getPrecedence() {
      return this.precedence;
   }

   public void setPrecedence(Integer var1) {
      this.precedence = var1;
   }

   public List<DvsTrafficRule> getRules() {
      if (this.rules == null) {
         this.rules = new ArrayList();
      }

      return this.rules;
   }
}
