package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "VsanPolicySatisfiability",
   propOrder = {"uuid", "isSatisfiable", "reason", "cost"}
)
public class VsanPolicySatisfiability extends DynamicData {
   protected String uuid;
   protected boolean isSatisfiable;
   protected LocalizableMessage reason;
   protected VsanPolicyCost cost;

   public String getUuid() {
      return this.uuid;
   }

   public void setUuid(String var1) {
      this.uuid = var1;
   }

   public boolean isIsSatisfiable() {
      return this.isSatisfiable;
   }

   public void setIsSatisfiable(boolean var1) {
      this.isSatisfiable = var1;
   }

   public LocalizableMessage getReason() {
      return this.reason;
   }

   public void setReason(LocalizableMessage var1) {
      this.reason = var1;
   }

   public VsanPolicyCost getCost() {
      return this.cost;
   }

   public void setCost(VsanPolicyCost var1) {
      this.cost = var1;
   }
}
