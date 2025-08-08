package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "NotSupportedDeviceForFT",
   propOrder = {"host", "hostName", "vm", "vmName", "deviceType", "deviceLabel"}
)
public class NotSupportedDeviceForFT extends VmFaultToleranceIssue {
   @XmlElement(
      required = true
   )
   protected ManagedObjectReference host;
   protected String hostName;
   @XmlElement(
      required = true
   )
   protected ManagedObjectReference vm;
   protected String vmName;
   @XmlElement(
      required = true
   )
   protected String deviceType;
   protected String deviceLabel;

   public ManagedObjectReference getHost() {
      return this.host;
   }

   public void setHost(ManagedObjectReference var1) {
      this.host = var1;
   }

   public String getHostName() {
      return this.hostName;
   }

   public void setHostName(String var1) {
      this.hostName = var1;
   }

   public ManagedObjectReference getVm() {
      return this.vm;
   }

   public void setVm(ManagedObjectReference var1) {
      this.vm = var1;
   }

   public String getVmName() {
      return this.vmName;
   }

   public void setVmName(String var1) {
      this.vmName = var1;
   }

   public String getDeviceType() {
      return this.deviceType;
   }

   public void setDeviceType(String var1) {
      this.deviceType = var1;
   }

   public String getDeviceLabel() {
      return this.deviceLabel;
   }

   public void setDeviceLabel(String var1) {
      this.deviceLabel = var1;
   }
}
