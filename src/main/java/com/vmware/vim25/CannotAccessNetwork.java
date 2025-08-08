package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlSeeAlso;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "CannotAccessNetwork",
   propOrder = {"network"}
)
@XmlSeeAlso({VMOnConflictDVPort.class, LegacyNetworkInterfaceInUse.class, VMOnVirtualIntranet.class, DestinationSwitchFull.class})
public class CannotAccessNetwork extends CannotAccessVmDevice {
   protected ManagedObjectReference network;

   public ManagedObjectReference getNetwork() {
      return this.network;
   }

   public void setNetwork(ManagedObjectReference var1) {
      this.network = var1;
   }
}
