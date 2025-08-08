package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "HostPersistentMemoryInfo",
   propOrder = {"capacityInMB", "volumeUUID"}
)
public class HostPersistentMemoryInfo extends DynamicData {
   protected Long capacityInMB;
   protected String volumeUUID;

   public Long getCapacityInMB() {
      return this.capacityInMB;
   }

   public void setCapacityInMB(Long var1) {
      this.capacityInMB = var1;
   }

   public String getVolumeUUID() {
      return this.volumeUUID;
   }

   public void setVolumeUUID(String var1) {
      this.volumeUUID = var1;
   }
}
