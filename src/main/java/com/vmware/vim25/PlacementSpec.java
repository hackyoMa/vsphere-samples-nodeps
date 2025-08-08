package com.vmware.vim25;

import java.util.ArrayList;
import java.util.List;
import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "PlacementSpec",
   propOrder = {"priority", "vm", "configSpec", "relocateSpec", "hosts", "datastores", "storagePods", "disallowPrerequisiteMoves", "rules", "key", "placementType", "cloneSpec", "cloneName"}
)
public class PlacementSpec extends DynamicData {
   protected VirtualMachineMovePriority priority;
   protected ManagedObjectReference vm;
   protected VirtualMachineConfigSpec configSpec;
   protected VirtualMachineRelocateSpec relocateSpec;
   protected List<ManagedObjectReference> hosts;
   protected List<ManagedObjectReference> datastores;
   protected List<ManagedObjectReference> storagePods;
   protected Boolean disallowPrerequisiteMoves;
   protected List<ClusterRuleInfo> rules;
   protected String key;
   protected String placementType;
   protected VirtualMachineCloneSpec cloneSpec;
   protected String cloneName;

   public VirtualMachineMovePriority getPriority() {
      return this.priority;
   }

   public void setPriority(VirtualMachineMovePriority var1) {
      this.priority = var1;
   }

   public ManagedObjectReference getVm() {
      return this.vm;
   }

   public void setVm(ManagedObjectReference var1) {
      this.vm = var1;
   }

   public VirtualMachineConfigSpec getConfigSpec() {
      return this.configSpec;
   }

   public void setConfigSpec(VirtualMachineConfigSpec var1) {
      this.configSpec = var1;
   }

   public VirtualMachineRelocateSpec getRelocateSpec() {
      return this.relocateSpec;
   }

   public void setRelocateSpec(VirtualMachineRelocateSpec var1) {
      this.relocateSpec = var1;
   }

   public List<ManagedObjectReference> getHosts() {
      if (this.hosts == null) {
         this.hosts = new ArrayList();
      }

      return this.hosts;
   }

   public List<ManagedObjectReference> getDatastores() {
      if (this.datastores == null) {
         this.datastores = new ArrayList();
      }

      return this.datastores;
   }

   public List<ManagedObjectReference> getStoragePods() {
      if (this.storagePods == null) {
         this.storagePods = new ArrayList();
      }

      return this.storagePods;
   }

   public Boolean isDisallowPrerequisiteMoves() {
      return this.disallowPrerequisiteMoves;
   }

   public void setDisallowPrerequisiteMoves(Boolean var1) {
      this.disallowPrerequisiteMoves = var1;
   }

   public List<ClusterRuleInfo> getRules() {
      if (this.rules == null) {
         this.rules = new ArrayList();
      }

      return this.rules;
   }

   public String getKey() {
      return this.key;
   }

   public void setKey(String var1) {
      this.key = var1;
   }

   public String getPlacementType() {
      return this.placementType;
   }

   public void setPlacementType(String var1) {
      this.placementType = var1;
   }

   public VirtualMachineCloneSpec getCloneSpec() {
      return this.cloneSpec;
   }

   public void setCloneSpec(VirtualMachineCloneSpec var1) {
      this.cloneSpec = var1;
   }

   public String getCloneName() {
      return this.cloneName;
   }

   public void setCloneName(String var1) {
      this.cloneName = var1;
   }
}
