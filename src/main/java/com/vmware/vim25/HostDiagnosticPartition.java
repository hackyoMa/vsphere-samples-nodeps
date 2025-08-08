package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "HostDiagnosticPartition",
   propOrder = {"storageType", "diagnosticType", "slots", "id"}
)
public class HostDiagnosticPartition extends DynamicData {
   @XmlElement(
      required = true
   )
   protected String storageType;
   @XmlElement(
      required = true
   )
   protected String diagnosticType;
   protected int slots;
   @XmlElement(
      required = true
   )
   protected HostScsiDiskPartition id;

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

   public int getSlots() {
      return this.slots;
   }

   public void setSlots(int var1) {
      this.slots = var1;
   }

   public HostScsiDiskPartition getId() {
      return this.id;
   }

   public void setId(HostScsiDiskPartition var1) {
      this.id = var1;
   }
}
