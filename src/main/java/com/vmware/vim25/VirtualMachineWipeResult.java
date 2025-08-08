package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "VirtualMachineWipeResult",
   propOrder = {"diskId", "shrinkableDiskSpace"}
)
public class VirtualMachineWipeResult extends DynamicData {
   protected int diskId;
   protected long shrinkableDiskSpace;

   public int getDiskId() {
      return this.diskId;
   }

   public void setDiskId(int var1) {
      this.diskId = var1;
   }

   public long getShrinkableDiskSpace() {
      return this.shrinkableDiskSpace;
   }

   public void setShrinkableDiskSpace(long var1) {
      this.shrinkableDiskSpace = var1;
   }
}
