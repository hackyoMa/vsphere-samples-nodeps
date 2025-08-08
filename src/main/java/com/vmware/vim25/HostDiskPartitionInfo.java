package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "HostDiskPartitionInfo",
   propOrder = {"deviceName", "spec", "layout"}
)
public class HostDiskPartitionInfo extends DynamicData {
   @XmlElement(
      required = true
   )
   protected String deviceName;
   @XmlElement(
      required = true
   )
   protected HostDiskPartitionSpec spec;
   @XmlElement(
      required = true
   )
   protected HostDiskPartitionLayout layout;

   public String getDeviceName() {
      return this.deviceName;
   }

   public void setDeviceName(String var1) {
      this.deviceName = var1;
   }

   public HostDiskPartitionSpec getSpec() {
      return this.spec;
   }

   public void setSpec(HostDiskPartitionSpec var1) {
      this.spec = var1;
   }

   public HostDiskPartitionLayout getLayout() {
      return this.layout;
   }

   public void setLayout(HostDiskPartitionLayout var1) {
      this.layout = var1;
   }
}
