package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "PhysicalNicLinkInfo",
   propOrder = {"speedMb", "duplex"}
)
public class PhysicalNicLinkInfo extends DynamicData {
   protected int speedMb;
   protected boolean duplex;

   public int getSpeedMb() {
      return this.speedMb;
   }

   public void setSpeedMb(int var1) {
      this.speedMb = var1;
   }

   public boolean isDuplex() {
      return this.duplex;
   }

   public void setDuplex(boolean var1) {
      this.duplex = var1;
   }
}
