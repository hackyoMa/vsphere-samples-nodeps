package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "VirtualSriovEthernetCardSriovBackingInfo",
   propOrder = {"physicalFunctionBacking", "virtualFunctionBacking", "virtualFunctionIndex"}
)
public class VirtualSriovEthernetCardSriovBackingInfo extends VirtualDeviceBackingInfo {
   protected VirtualPCIPassthroughDeviceBackingInfo physicalFunctionBacking;
   protected VirtualPCIPassthroughDeviceBackingInfo virtualFunctionBacking;
   protected Integer virtualFunctionIndex;

   public VirtualPCIPassthroughDeviceBackingInfo getPhysicalFunctionBacking() {
      return this.physicalFunctionBacking;
   }

   public void setPhysicalFunctionBacking(VirtualPCIPassthroughDeviceBackingInfo var1) {
      this.physicalFunctionBacking = var1;
   }

   public VirtualPCIPassthroughDeviceBackingInfo getVirtualFunctionBacking() {
      return this.virtualFunctionBacking;
   }

   public void setVirtualFunctionBacking(VirtualPCIPassthroughDeviceBackingInfo var1) {
      this.virtualFunctionBacking = var1;
   }

   public Integer getVirtualFunctionIndex() {
      return this.virtualFunctionIndex;
   }

   public void setVirtualFunctionIndex(Integer var1) {
      this.virtualFunctionIndex = var1;
   }
}
