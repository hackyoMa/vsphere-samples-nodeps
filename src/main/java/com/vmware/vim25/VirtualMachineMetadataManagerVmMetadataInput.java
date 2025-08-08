package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "VirtualMachineMetadataManagerVmMetadataInput",
   propOrder = {"operation", "vmMetadata"}
)
public class VirtualMachineMetadataManagerVmMetadataInput extends DynamicData {
   @XmlElement(
      required = true
   )
   protected String operation;
   @XmlElement(
      required = true
   )
   protected VirtualMachineMetadataManagerVmMetadata vmMetadata;

   public String getOperation() {
      return this.operation;
   }

   public void setOperation(String var1) {
      this.operation = var1;
   }

   public VirtualMachineMetadataManagerVmMetadata getVmMetadata() {
      return this.vmMetadata;
   }

   public void setVmMetadata(VirtualMachineMetadataManagerVmMetadata var1) {
      this.vmMetadata = var1;
   }
}
