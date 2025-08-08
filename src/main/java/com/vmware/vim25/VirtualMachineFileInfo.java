package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "VirtualMachineFileInfo",
   propOrder = {"vmPathName", "snapshotDirectory", "suspendDirectory", "logDirectory", "ftMetadataDirectory"}
)
public class VirtualMachineFileInfo extends DynamicData {
   protected String vmPathName;
   protected String snapshotDirectory;
   protected String suspendDirectory;
   protected String logDirectory;
   protected String ftMetadataDirectory;

   public String getVmPathName() {
      return this.vmPathName;
   }

   public void setVmPathName(String var1) {
      this.vmPathName = var1;
   }

   public String getSnapshotDirectory() {
      return this.snapshotDirectory;
   }

   public void setSnapshotDirectory(String var1) {
      this.snapshotDirectory = var1;
   }

   public String getSuspendDirectory() {
      return this.suspendDirectory;
   }

   public void setSuspendDirectory(String var1) {
      this.suspendDirectory = var1;
   }

   public String getLogDirectory() {
      return this.logDirectory;
   }

   public void setLogDirectory(String var1) {
      this.logDirectory = var1;
   }

   public String getFtMetadataDirectory() {
      return this.ftMetadataDirectory;
   }

   public void setFtMetadataDirectory(String var1) {
      this.ftMetadataDirectory = var1;
   }
}
