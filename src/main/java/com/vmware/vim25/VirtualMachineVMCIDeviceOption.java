package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "VirtualMachineVMCIDeviceOption",
   propOrder = {"allowUnrestrictedCommunication", "filterSpecOption", "filterSupported"}
)
public class VirtualMachineVMCIDeviceOption extends VirtualDeviceOption {
   @XmlElement(
      required = true
   )
   protected BoolOption allowUnrestrictedCommunication;
   protected VirtualMachineVMCIDeviceOptionFilterSpecOption filterSpecOption;
   protected BoolOption filterSupported;

   public BoolOption getAllowUnrestrictedCommunication() {
      return this.allowUnrestrictedCommunication;
   }

   public void setAllowUnrestrictedCommunication(BoolOption var1) {
      this.allowUnrestrictedCommunication = var1;
   }

   public VirtualMachineVMCIDeviceOptionFilterSpecOption getFilterSpecOption() {
      return this.filterSpecOption;
   }

   public void setFilterSpecOption(VirtualMachineVMCIDeviceOptionFilterSpecOption var1) {
      this.filterSpecOption = var1;
   }

   public BoolOption getFilterSupported() {
      return this.filterSupported;
   }

   public void setFilterSupported(BoolOption var1) {
      this.filterSupported = var1;
   }
}
