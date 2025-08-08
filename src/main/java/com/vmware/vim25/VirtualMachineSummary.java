package com.vmware.vim25;

import java.util.ArrayList;
import java.util.List;
import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "VirtualMachineSummary",
   propOrder = {"vm", "runtime", "guest", "config", "storage", "quickStats", "overallStatus", "customValue"}
)
public class VirtualMachineSummary extends DynamicData {
   protected ManagedObjectReference vm;
   @XmlElement(
      required = true
   )
   protected VirtualMachineRuntimeInfo runtime;
   protected VirtualMachineGuestSummary guest;
   @XmlElement(
      required = true
   )
   protected VirtualMachineConfigSummary config;
   protected VirtualMachineStorageSummary storage;
   @XmlElement(
      required = true
   )
   protected VirtualMachineQuickStats quickStats;
   @XmlElement(
      required = true
   )
   protected ManagedEntityStatus overallStatus;
   protected List<CustomFieldValue> customValue;

   public ManagedObjectReference getVm() {
      return this.vm;
   }

   public void setVm(ManagedObjectReference var1) {
      this.vm = var1;
   }

   public VirtualMachineRuntimeInfo getRuntime() {
      return this.runtime;
   }

   public void setRuntime(VirtualMachineRuntimeInfo var1) {
      this.runtime = var1;
   }

   public VirtualMachineGuestSummary getGuest() {
      return this.guest;
   }

   public void setGuest(VirtualMachineGuestSummary var1) {
      this.guest = var1;
   }

   public VirtualMachineConfigSummary getConfig() {
      return this.config;
   }

   public void setConfig(VirtualMachineConfigSummary var1) {
      this.config = var1;
   }

   public VirtualMachineStorageSummary getStorage() {
      return this.storage;
   }

   public void setStorage(VirtualMachineStorageSummary var1) {
      this.storage = var1;
   }

   public VirtualMachineQuickStats getQuickStats() {
      return this.quickStats;
   }

   public void setQuickStats(VirtualMachineQuickStats var1) {
      this.quickStats = var1;
   }

   public ManagedEntityStatus getOverallStatus() {
      return this.overallStatus;
   }

   public void setOverallStatus(ManagedEntityStatus var1) {
      this.overallStatus = var1;
   }

   public List<CustomFieldValue> getCustomValue() {
      if (this.customValue == null) {
         this.customValue = new ArrayList();
      }

      return this.customValue;
   }
}
