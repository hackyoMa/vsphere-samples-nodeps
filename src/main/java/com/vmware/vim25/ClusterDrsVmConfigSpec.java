package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "ClusterDrsVmConfigSpec",
   propOrder = {"info"}
)
public class ClusterDrsVmConfigSpec extends ArrayUpdateSpec {
   protected ClusterDrsVmConfigInfo info;

   public ClusterDrsVmConfigInfo getInfo() {
      return this.info;
   }

   public void setInfo(ClusterDrsVmConfigInfo var1) {
      this.info = var1;
   }
}
