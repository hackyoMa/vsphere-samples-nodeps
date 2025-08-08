package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "MemorySizeNotRecommended",
   propOrder = {"memorySizeMB", "minMemorySizeMB", "maxMemorySizeMB"}
)
public class MemorySizeNotRecommended extends VirtualHardwareCompatibilityIssue {
   protected int memorySizeMB;
   protected int minMemorySizeMB;
   protected int maxMemorySizeMB;

   public int getMemorySizeMB() {
      return this.memorySizeMB;
   }

   public void setMemorySizeMB(int var1) {
      this.memorySizeMB = var1;
   }

   public int getMinMemorySizeMB() {
      return this.minMemorySizeMB;
   }

   public void setMinMemorySizeMB(int var1) {
      this.minMemorySizeMB = var1;
   }

   public int getMaxMemorySizeMB() {
      return this.maxMemorySizeMB;
   }

   public void setMaxMemorySizeMB(int var1) {
      this.maxMemorySizeMB = var1;
   }
}
