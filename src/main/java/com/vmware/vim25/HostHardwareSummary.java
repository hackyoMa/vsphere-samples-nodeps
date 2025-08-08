package com.vmware.vim25;

import java.util.ArrayList;
import java.util.List;
import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "HostHardwareSummary",
   propOrder = {"vendor", "model", "uuid", "otherIdentifyingInfo", "memorySize", "cpuModel", "cpuMhz", "numCpuPkgs", "numCpuCores", "numCpuThreads", "numNics", "numHBAs"}
)
public class HostHardwareSummary extends DynamicData {
   @XmlElement(
      required = true
   )
   protected String vendor;
   @XmlElement(
      required = true
   )
   protected String model;
   @XmlElement(
      required = true
   )
   protected String uuid;
   protected List<HostSystemIdentificationInfo> otherIdentifyingInfo;
   protected long memorySize;
   @XmlElement(
      required = true
   )
   protected String cpuModel;
   protected int cpuMhz;
   protected short numCpuPkgs;
   protected short numCpuCores;
   protected short numCpuThreads;
   protected int numNics;
   protected int numHBAs;

   public String getVendor() {
      return this.vendor;
   }

   public void setVendor(String var1) {
      this.vendor = var1;
   }

   public String getModel() {
      return this.model;
   }

   public void setModel(String var1) {
      this.model = var1;
   }

   public String getUuid() {
      return this.uuid;
   }

   public void setUuid(String var1) {
      this.uuid = var1;
   }

   public List<HostSystemIdentificationInfo> getOtherIdentifyingInfo() {
      if (this.otherIdentifyingInfo == null) {
         this.otherIdentifyingInfo = new ArrayList();
      }

      return this.otherIdentifyingInfo;
   }

   public long getMemorySize() {
      return this.memorySize;
   }

   public void setMemorySize(long var1) {
      this.memorySize = var1;
   }

   public String getCpuModel() {
      return this.cpuModel;
   }

   public void setCpuModel(String var1) {
      this.cpuModel = var1;
   }

   public int getCpuMhz() {
      return this.cpuMhz;
   }

   public void setCpuMhz(int var1) {
      this.cpuMhz = var1;
   }

   public short getNumCpuPkgs() {
      return this.numCpuPkgs;
   }

   public void setNumCpuPkgs(short var1) {
      this.numCpuPkgs = var1;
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

   public int getNumNics() {
      return this.numNics;
   }

   public void setNumNics(int var1) {
      this.numNics = var1;
   }

   public int getNumHBAs() {
      return this.numHBAs;
   }

   public void setNumHBAs(int var1) {
      this.numHBAs = var1;
   }
}
