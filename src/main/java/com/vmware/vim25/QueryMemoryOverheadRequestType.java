package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "QueryMemoryOverheadRequestType",
   propOrder = {"_this", "memorySize", "videoRamSize", "numVcpus"}
)
public class QueryMemoryOverheadRequestType {
   @XmlElement(
      required = true
   )
   protected ManagedObjectReference _this;
   protected long memorySize;
   protected Integer videoRamSize;
   protected int numVcpus;

   public ManagedObjectReference getThis() {
      return this._this;
   }

   public void setThis(ManagedObjectReference var1) {
      this._this = var1;
   }

   public long getMemorySize() {
      return this.memorySize;
   }

   public void setMemorySize(long var1) {
      this.memorySize = var1;
   }

   public Integer getVideoRamSize() {
      return this.videoRamSize;
   }

   public void setVideoRamSize(Integer var1) {
      this.videoRamSize = var1;
   }

   public int getNumVcpus() {
      return this.numVcpus;
   }

   public void setNumVcpus(int var1) {
      this.numVcpus = var1;
   }
}
