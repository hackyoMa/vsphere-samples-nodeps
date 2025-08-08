package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "VirtualMachineSriovInfo",
   propOrder = {"virtualFunction", "pnic", "devicePool"}
)
public class VirtualMachineSriovInfo extends VirtualMachinePciPassthroughInfo {
   protected boolean virtualFunction;
   protected String pnic;
   protected VirtualMachineSriovDevicePoolInfo devicePool;

   public boolean isVirtualFunction() {
      return this.virtualFunction;
   }

   public void setVirtualFunction(boolean var1) {
      this.virtualFunction = var1;
   }

   public String getPnic() {
      return this.pnic;
   }

   public void setPnic(String var1) {
      this.pnic = var1;
   }

   public VirtualMachineSriovDevicePoolInfo getDevicePool() {
      return this.devicePool;
   }

   public void setDevicePool(VirtualMachineSriovDevicePoolInfo var1) {
      this.devicePool = var1;
   }
}
