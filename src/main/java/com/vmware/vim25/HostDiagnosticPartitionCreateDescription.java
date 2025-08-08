package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "HostDiagnosticPartitionCreateDescription",
   propOrder = {"layout", "diskUuid", "spec"}
)
public class HostDiagnosticPartitionCreateDescription extends DynamicData {
   @XmlElement(
      required = true
   )
   protected HostDiskPartitionLayout layout;
   @XmlElement(
      required = true
   )
   protected String diskUuid;
   @XmlElement(
      required = true
   )
   protected HostDiagnosticPartitionCreateSpec spec;

   public HostDiskPartitionLayout getLayout() {
      return this.layout;
   }

   public void setLayout(HostDiskPartitionLayout var1) {
      this.layout = var1;
   }

   public String getDiskUuid() {
      return this.diskUuid;
   }

   public void setDiskUuid(String var1) {
      this.diskUuid = var1;
   }

   public HostDiagnosticPartitionCreateSpec getSpec() {
      return this.spec;
   }

   public void setSpec(HostDiagnosticPartitionCreateSpec var1) {
      this.spec = var1;
   }
}
