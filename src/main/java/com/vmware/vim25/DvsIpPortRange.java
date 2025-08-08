package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "DvsIpPortRange",
   propOrder = {"startPortNumber", "endPortNumber"}
)
public class DvsIpPortRange extends DvsIpPort {
   protected int startPortNumber;
   protected int endPortNumber;

   public int getStartPortNumber() {
      return this.startPortNumber;
   }

   public void setStartPortNumber(int var1) {
      this.startPortNumber = var1;
   }

   public int getEndPortNumber() {
      return this.endPortNumber;
   }

   public void setEndPortNumber(int var1) {
      this.endPortNumber = var1;
   }
}
