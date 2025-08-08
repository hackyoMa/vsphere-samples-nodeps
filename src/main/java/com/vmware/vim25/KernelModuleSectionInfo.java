package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "KernelModuleSectionInfo",
   propOrder = {"address", "length"}
)
public class KernelModuleSectionInfo extends DynamicData {
   protected long address;
   protected Integer length;

   public long getAddress() {
      return this.address;
   }

   public void setAddress(long var1) {
      this.address = var1;
   }

   public Integer getLength() {
      return this.length;
   }

   public void setLength(Integer var1) {
      this.length = var1;
   }
}
