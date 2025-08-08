package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "ClusterGroupSpec",
   propOrder = {"info"}
)
public class ClusterGroupSpec extends ArrayUpdateSpec {
   protected ClusterGroupInfo info;

   public ClusterGroupInfo getInfo() {
      return this.info;
   }

   public void setInfo(ClusterGroupInfo var1) {
      this.info = var1;
   }
}
