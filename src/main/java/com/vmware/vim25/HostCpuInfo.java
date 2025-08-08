package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "HostCpuInfo",
   propOrder = {"numCpuPackages", "numCpuCores", "numCpuThreads", "hz"}
)
public class HostCpuInfo extends DynamicData {
   protected short numCpuPackages;
   protected short numCpuCores;
   protected short numCpuThreads;
   protected long hz;

   public short getNumCpuPackages() {
      return this.numCpuPackages;
   }

   public void setNumCpuPackages(short var1) {
      this.numCpuPackages = var1;
   }

   public short getNumCpuCores() {
      return this.numCpuCores;
   }

   public void setNumCpuCores(short var1) {
      this.numCpuCores = var1;
   }

   public short getNumCpuThreads() {
      return this.numCpuThreads;
   }

   public void setNumCpuThreads(short var1) {
      this.numCpuThreads = var1;
   }

   public long getHz() {
      return this.hz;
   }

   public void setHz(long var1) {
      this.hz = var1;
   }
}
