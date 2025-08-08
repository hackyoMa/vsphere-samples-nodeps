package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "StoragePlacementSpec",
   propOrder = {"type", "priority", "vm", "podSelectionSpec", "cloneSpec", "cloneName", "configSpec", "relocateSpec", "resourcePool", "host", "folder", "disallowPrerequisiteMoves", "resourceLeaseDurationSec"}
)
public class StoragePlacementSpec extends DynamicData {
   @XmlElement(
      required = true
   )
   protected String type;
   protected VirtualMachineMovePriority priority;
   protected ManagedObjectReference vm;
   @XmlElement(
      required = true
   )
   protected StorageDrsPodSelectionSpec podSelectionSpec;
   protected VirtualMachineCloneSpec cloneSpec;
   protected String cloneName;
   protected VirtualMachineConfigSpec configSpec;
   protected VirtualMachineRelocateSpec relocateSpec;
   protected ManagedObjectReference resourcePool;
   protected ManagedObjectReference host;
   protected ManagedObjectReference folder;
   protected Boolean disallowPrerequisiteMoves;
   protected Integer resourceLeaseDurationSec;

   public String getType() {
      return this.type;
   }

   public void setType(String var1) {
      this.type = var1;
   }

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

   public StorageDrsPodSelectionSpec getPodSelectionSpec() {
      return this.podSelectionSpec;
   }

   public void setPodSelectionSpec(StorageDrsPodSelectionSpec var1) {
      this.podSelectionSpec = var1;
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

   public ManagedObjectReference getResourcePool() {
      return this.resourcePool;
   }

   public void setResourcePool(ManagedObjectReference var1) {
      this.resourcePool = var1;
   }

   public ManagedObjectReference getHost() {
      return this.host;
   }

   public void setHost(ManagedObjectReference var1) {
      this.host = var1;
   }

   public ManagedObjectReference getFolder() {
      return this.folder;
   }

   public void setFolder(ManagedObjectReference var1) {
      this.folder = var1;
   }

   public Boolean isDisallowPrerequisiteMoves() {
      return this.disallowPrerequisiteMoves;
   }

   public void setDisallowPrerequisiteMoves(Boolean var1) {
      this.disallowPrerequisiteMoves = var1;
   }

   public Integer getResourceLeaseDurationSec() {
      return this.resourceLeaseDurationSec;
   }

   public void setResourceLeaseDurationSec(Integer var1) {
      this.resourceLeaseDurationSec = var1;
   }
}
