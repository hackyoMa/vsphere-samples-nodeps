package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "HostDiagnosticPartitionCreateOption",
   propOrder = {"storageType", "diagnosticType", "disk"}
)
public class HostDiagnosticPartitionCreateOption extends DynamicData {
   @XmlElement(
      required = true
   )
   protected String storageType;
   @XmlElement(
      required = true
   )
   protected String diagnosticType;
   @XmlElement(
      required = true
   )
   protected HostScsiDisk disk;

   public String getStorageType() {
      return this.storageType;
   }

   public void setStorageType(String var1) {
      this.storageType = var1;
   }

   public String getDiagnosticType() {
      return this.diagnosticType;
   }

   public void setDiagnosticType(String var1) {
      this.diagnosticType = var1;
   }

   public HostScsiDisk getDisk() {
      return this.disk;
   }

   public void setDisk(HostScsiDisk var1) {
      this.disk = var1;
   }
}
