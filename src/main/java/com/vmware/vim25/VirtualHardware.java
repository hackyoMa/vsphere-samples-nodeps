package com.vmware.vim25;

import java.util.ArrayList;
import java.util.List;
import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "VirtualHardware",
   propOrder = {"numCPU", "numCoresPerSocket", "memoryMB", "virtualICH7MPresent", "virtualSMCPresent", "device"}
)
public class VirtualHardware extends DynamicData {
   protected int numCPU;
   protected Integer numCoresPerSocket;
   protected int memoryMB;
   protected Boolean virtualICH7MPresent;
   protected Boolean virtualSMCPresent;
   protected List<VirtualDevice> device;

   public int getNumCPU() {
      return this.numCPU;
   }

   public void setNumCPU(int var1) {
      this.numCPU = var1;
   }

   public Integer getNumCoresPerSocket() {
      return this.numCoresPerSocket;
   }

   public void setNumCoresPerSocket(Integer var1) {
      this.numCoresPerSocket = var1;
   }

   public int getMemoryMB() {
      return this.memoryMB;
   }

   public void setMemoryMB(int var1) {
      this.memoryMB = var1;
   }

   public Boolean isVirtualICH7MPresent() {
      return this.virtualICH7MPresent;
   }

   public void setVirtualICH7MPresent(Boolean var1) {
      this.virtualICH7MPresent = var1;
   }

   public Boolean isVirtualSMCPresent() {
      return this.virtualSMCPresent;
   }

   public void setVirtualSMCPresent(Boolean var1) {
      this.virtualSMCPresent = var1;
   }

   public List<VirtualDevice> getDevice() {
      if (this.device == null) {
         this.device = new ArrayList();
      }

      return this.device;
   }
}
