package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "ClusterDasVmConfigSpec",
   propOrder = {"info"}
)
public class ClusterDasVmConfigSpec extends ArrayUpdateSpec {
   protected ClusterDasVmConfigInfo info;

   public ClusterDasVmConfigInfo getInfo() {
      return this.info;
   }

   public void setInfo(ClusterDasVmConfigInfo var1) {
      this.info = var1;
   }
}
