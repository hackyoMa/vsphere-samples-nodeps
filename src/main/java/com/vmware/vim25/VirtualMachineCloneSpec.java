package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "VirtualMachineCloneSpec",
   propOrder = {"location", "template", "config", "customization", "powerOn", "snapshot", "memory"}
)
public class VirtualMachineCloneSpec extends DynamicData {
   @XmlElement(
      required = true
   )
   protected VirtualMachineRelocateSpec location;
   protected boolean template;
   protected VirtualMachineConfigSpec config;
   protected CustomizationSpec customization;
   protected boolean powerOn;
   protected ManagedObjectReference snapshot;
   protected Boolean memory;

   public VirtualMachineRelocateSpec getLocation() {
      return this.location;
   }

   public void setLocation(VirtualMachineRelocateSpec var1) {
      this.location = var1;
   }

   public boolean isTemplate() {
      return this.template;
   }

   public void setTemplate(boolean var1) {
      this.template = var1;
   }

   public VirtualMachineConfigSpec getConfig() {
      return this.config;
   }

   public void setConfig(VirtualMachineConfigSpec var1) {
      this.config = var1;
   }

   public CustomizationSpec getCustomization() {
      return this.customization;
   }

   public void setCustomization(CustomizationSpec var1) {
      this.customization = var1;
   }

   public boolean isPowerOn() {
      return this.powerOn;
   }

   public void setPowerOn(boolean var1) {
      this.powerOn = var1;
   }

   public ManagedObjectReference getSnapshot() {
      return this.snapshot;
   }

   public void setSnapshot(ManagedObjectReference var1) {
      this.snapshot = var1;
   }

   public Boolean isMemory() {
      return this.memory;
   }

   public void setMemory(Boolean var1) {
      this.memory = var1;
   }
}
