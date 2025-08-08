package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "InsufficientVFlashResourcesFault",
   propOrder = {"freeSpaceInMB", "freeSpace", "requestedSpaceInMB", "requestedSpace"}
)
public class InsufficientVFlashResourcesFault extends InsufficientResourcesFault {
   protected Long freeSpaceInMB;
   protected long freeSpace;
   protected Long requestedSpaceInMB;
   protected long requestedSpace;

   public Long getFreeSpaceInMB() {
      return this.freeSpaceInMB;
   }

   public void setFreeSpaceInMB(Long var1) {
      this.freeSpaceInMB = var1;
   }

   public long getFreeSpace() {
      return this.freeSpace;
   }

   public void setFreeSpace(long var1) {
      this.freeSpace = var1;
   }

   public Long getRequestedSpaceInMB() {
      return this.requestedSpaceInMB;
   }

   public void setRequestedSpaceInMB(Long var1) {
      this.requestedSpaceInMB = var1;
   }

   public long getRequestedSpace() {
      return this.requestedSpace;
   }

   public void setRequestedSpace(long var1) {
      this.requestedSpace = var1;
   }
}
