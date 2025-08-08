package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "HostSharedGpuCapabilities",
   propOrder = {"vgpu", "diskSnapshotSupported", "memorySnapshotSupported", "suspendSupported", "migrateSupported"}
)
public class HostSharedGpuCapabilities extends DynamicData {
   @XmlElement(
      required = true
   )
   protected String vgpu;
   protected boolean diskSnapshotSupported;
   protected boolean memorySnapshotSupported;
   protected boolean suspendSupported;
   protected boolean migrateSupported;

   public String getVgpu() {
      return this.vgpu;
   }

   public void setVgpu(String var1) {
      this.vgpu = var1;
   }

   public boolean isDiskSnapshotSupported() {
      return this.diskSnapshotSupported;
   }

   public void setDiskSnapshotSupported(boolean var1) {
      this.diskSnapshotSupported = var1;
   }

   public boolean isMemorySnapshotSupported() {
      return this.memorySnapshotSupported;
   }

   public void setMemorySnapshotSupported(boolean var1) {
      this.memorySnapshotSupported = var1;
   }

   public boolean isSuspendSupported() {
      return this.suspendSupported;
   }

   public void setSuspendSupported(boolean var1) {
      this.suspendSupported = var1;
   }

   public boolean isMigrateSupported() {
      return this.migrateSupported;
   }

   public void setMigrateSupported(boolean var1) {
      this.migrateSupported = var1;
   }
}
