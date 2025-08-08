package com.vmware.vim25;

import java.util.ArrayList;
import java.util.List;
import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlSeeAlso;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "VirtualMachineTargetInfo",
   propOrder = {"name", "configurationTag"}
)
@XmlSeeAlso({VirtualMachinePciSharedGpuPassthroughInfo.class, VirtualMachineCdromInfo.class, VirtualMachineVFlashModuleInfo.class, VirtualMachineFloppyInfo.class, VirtualMachineScsiPassthroughInfo.class, OpaqueNetworkTargetInfo.class, VirtualMachineSoundInfo.class, VirtualMachineDiskDeviceInfo.class, VirtualMachineParallelInfo.class, VirtualMachineUsbInfo.class, VirtualMachineDatastoreInfo.class, VirtualMachineSerialInfo.class, VirtualMachineNetworkInfo.class, VirtualMachinePciPassthroughInfo.class})
public class VirtualMachineTargetInfo extends DynamicData {
   @XmlElement(
      required = true
   )
   protected String name;
   protected List<String> configurationTag;

   public String getName() {
      return this.name;
   }

   public void setName(String var1) {
      this.name = var1;
   }

   public List<String> getConfigurationTag() {
      if (this.configurationTag == null) {
         this.configurationTag = new ArrayList();
      }

      return this.configurationTag;
   }
}
