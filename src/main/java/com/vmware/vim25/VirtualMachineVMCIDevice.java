package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "VirtualMachineVMCIDevice",
   propOrder = {"id", "allowUnrestrictedCommunication", "filterEnable", "filterInfo"}
)
public class VirtualMachineVMCIDevice extends VirtualDevice {
   protected Long id;
   protected Boolean allowUnrestrictedCommunication;
   protected Boolean filterEnable;
   protected VirtualMachineVMCIDeviceFilterInfo filterInfo;

   public Long getId() {
      return this.id;
   }

   public void setId(Long var1) {
      this.id = var1;
   }

   public Boolean isAllowUnrestrictedCommunication() {
      return this.allowUnrestrictedCommunication;
   }

   public void setAllowUnrestrictedCommunication(Boolean var1) {
      this.allowUnrestrictedCommunication = var1;
   }

   public Boolean isFilterEnable() {
      return this.filterEnable;
   }

   public void setFilterEnable(Boolean var1) {
      this.filterEnable = var1;
   }

   public VirtualMachineVMCIDeviceFilterInfo getFilterInfo() {
      return this.filterInfo;
   }

   public void setFilterInfo(VirtualMachineVMCIDeviceFilterInfo var1) {
      this.filterInfo = var1;
   }
}
