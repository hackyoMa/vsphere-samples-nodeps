package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "DVSMacLearningPolicy",
   propOrder = {"enabled", "allowUnicastFlooding", "limit", "limitPolicy"}
)
public class DVSMacLearningPolicy extends InheritablePolicy {
   protected boolean enabled;
   protected Boolean allowUnicastFlooding;
   protected Integer limit;
   protected String limitPolicy;

   public boolean isEnabled() {
      return this.enabled;
   }

   public void setEnabled(boolean var1) {
      this.enabled = var1;
   }

   public Boolean isAllowUnicastFlooding() {
      return this.allowUnicastFlooding;
   }

   public void setAllowUnicastFlooding(Boolean var1) {
      this.allowUnicastFlooding = var1;
   }

   public Integer getLimit() {
      return this.limit;
   }

   public void setLimit(Integer var1) {
      this.limit = var1;
   }

   public String getLimitPolicy() {
      return this.limitPolicy;
   }

   public void setLimitPolicy(String var1) {
      this.limitPolicy = var1;
   }
}
