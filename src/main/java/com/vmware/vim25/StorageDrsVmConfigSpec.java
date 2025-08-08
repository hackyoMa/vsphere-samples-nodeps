package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "StorageDrsVmConfigSpec",
   propOrder = {"info"}
)
public class StorageDrsVmConfigSpec extends ArrayUpdateSpec {
   protected StorageDrsVmConfigInfo info;

   public StorageDrsVmConfigInfo getInfo() {
      return this.info;
   }

   public void setInfo(StorageDrsVmConfigInfo var1) {
      this.info = var1;
   }
}
