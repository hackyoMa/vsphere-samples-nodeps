package com.vmware.vim25;

import java.util.ArrayList;
import java.util.List;
import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "StorageDrsVmConfigInfo",
   propOrder = {"vm", "enabled", "behavior", "intraVmAffinity", "intraVmAntiAffinity", "virtualDiskRules"}
)
public class StorageDrsVmConfigInfo extends DynamicData {
   protected ManagedObjectReference vm;
   protected Boolean enabled;
   protected String behavior;
   protected Boolean intraVmAffinity;
   protected VirtualDiskAntiAffinityRuleSpec intraVmAntiAffinity;
   protected List<VirtualDiskRuleSpec> virtualDiskRules;

   public ManagedObjectReference getVm() {
      return this.vm;
   }

   public void setVm(ManagedObjectReference var1) {
      this.vm = var1;
   }

   public Boolean isEnabled() {
      return this.enabled;
   }

   public void setEnabled(Boolean var1) {
      this.enabled = var1;
   }

   public String getBehavior() {
      return this.behavior;
   }

   public void setBehavior(String var1) {
      this.behavior = var1;
   }

   public Boolean isIntraVmAffinity() {
      return this.intraVmAffinity;
   }

   public void setIntraVmAffinity(Boolean var1) {
      this.intraVmAffinity = var1;
   }

   public VirtualDiskAntiAffinityRuleSpec getIntraVmAntiAffinity() {
      return this.intraVmAntiAffinity;
   }

   public void setIntraVmAntiAffinity(VirtualDiskAntiAffinityRuleSpec var1) {
      this.intraVmAntiAffinity = var1;
   }

   public List<VirtualDiskRuleSpec> getVirtualDiskRules() {
      if (this.virtualDiskRules == null) {
         this.virtualDiskRules = new ArrayList();
      }

      return this.virtualDiskRules;
   }
}
