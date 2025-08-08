package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "SeSparseVirtualDiskSpec",
   propOrder = {"grainSizeKb"}
)
public class SeSparseVirtualDiskSpec extends FileBackedVirtualDiskSpec {
   protected Integer grainSizeKb;

   public Integer getGrainSizeKb() {
      return this.grainSizeKb;
   }

   public void setGrainSizeKb(Integer var1) {
      this.grainSizeKb = var1;
   }
}
