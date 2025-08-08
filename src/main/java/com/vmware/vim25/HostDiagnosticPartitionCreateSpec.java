package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "HostDiagnosticPartitionCreateSpec",
   propOrder = {"storageType", "diagnosticType", "id", "partition", "active"}
)
public class HostDiagnosticPartitionCreateSpec extends DynamicData {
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
   protected HostScsiDiskPartition id;
   @XmlElement(
      required = true
   )
   protected HostDiskPartitionSpec partition;
   protected Boolean active;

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

   public HostScsiDiskPartition getId() {
      return this.id;
   }

   public void setId(HostScsiDiskPartition var1) {
      this.id = var1;
   }

   public HostDiskPartitionSpec getPartition() {
      return this.partition;
   }

   public void setPartition(HostDiskPartitionSpec var1) {
      this.partition = var1;
   }

   public Boolean isActive() {
      return this.active;
   }

   public void setActive(Boolean var1) {
      this.active = var1;
   }
}
