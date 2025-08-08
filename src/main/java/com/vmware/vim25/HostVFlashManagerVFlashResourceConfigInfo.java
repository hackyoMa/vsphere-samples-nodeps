package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "HostVFlashManagerVFlashResourceConfigInfo",
   propOrder = {"vffs", "capacity"}
)
public class HostVFlashManagerVFlashResourceConfigInfo extends DynamicData {
   protected HostVffsVolume vffs;
   protected long capacity;

   public HostVffsVolume getVffs() {
      return this.vffs;
   }

   public void setVffs(HostVffsVolume var1) {
      this.vffs = var1;
   }

   public long getCapacity() {
      return this.capacity;
   }

   public void setCapacity(long var1) {
      this.capacity = var1;
   }
}
