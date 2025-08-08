package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "ClusterDrsVmConfigInfo",
   propOrder = {"key", "enabled", "behavior"}
)
public class ClusterDrsVmConfigInfo extends DynamicData {
   @XmlElement(
      required = true
   )
   protected ManagedObjectReference key;
   protected Boolean enabled;
   protected DrsBehavior behavior;

   public ManagedObjectReference getKey() {
      return this.key;
   }

   public void setKey(ManagedObjectReference var1) {
      this.key = var1;
   }

   public Boolean isEnabled() {
      return this.enabled;
   }

   public void setEnabled(Boolean var1) {
      this.enabled = var1;
   }

   public DrsBehavior getBehavior() {
      return this.behavior;
   }

   public void setBehavior(DrsBehavior var1) {
      this.behavior = var1;
   }
}
