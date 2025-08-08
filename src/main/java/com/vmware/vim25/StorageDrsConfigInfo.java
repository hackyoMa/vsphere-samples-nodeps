package com.vmware.vim25;

import java.util.ArrayList;
import java.util.List;
import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "StorageDrsConfigInfo",
   propOrder = {"podConfig", "vmConfig"}
)
public class StorageDrsConfigInfo extends DynamicData {
   @XmlElement(
      required = true
   )
   protected StorageDrsPodConfigInfo podConfig;
   protected List<StorageDrsVmConfigInfo> vmConfig;

   public StorageDrsPodConfigInfo getPodConfig() {
      return this.podConfig;
   }

   public void setPodConfig(StorageDrsPodConfigInfo var1) {
      this.podConfig = var1;
   }

   public List<StorageDrsVmConfigInfo> getVmConfig() {
      if (this.vmConfig == null) {
         this.vmConfig = new ArrayList();
      }

      return this.vmConfig;
   }
}
