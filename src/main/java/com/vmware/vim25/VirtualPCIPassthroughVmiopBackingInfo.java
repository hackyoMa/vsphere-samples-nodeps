package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "VirtualPCIPassthroughVmiopBackingInfo",
   propOrder = {"vgpu"}
)
public class VirtualPCIPassthroughVmiopBackingInfo extends VirtualPCIPassthroughPluginBackingInfo {
   protected String vgpu;

   public String getVgpu() {
      return this.vgpu;
   }

   public void setVgpu(String var1) {
      this.vgpu = var1;
   }
}
