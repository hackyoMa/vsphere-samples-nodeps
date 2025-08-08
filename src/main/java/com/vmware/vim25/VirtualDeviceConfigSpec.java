package com.vmware.vim25;

import java.util.ArrayList;
import java.util.List;
import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlSeeAlso;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "VirtualDeviceConfigSpec",
   propOrder = {"operation", "fileOperation", "device", "profile", "backing"}
)
@XmlSeeAlso({VirtualDiskConfigSpec.class})
public class VirtualDeviceConfigSpec extends DynamicData {
   protected VirtualDeviceConfigSpecOperation operation;
   protected VirtualDeviceConfigSpecFileOperation fileOperation;
   @XmlElement(
      required = true
   )
   protected VirtualDevice device;
   protected List<VirtualMachineProfileSpec> profile;
   protected VirtualDeviceConfigSpecBackingSpec backing;

   public VirtualDeviceConfigSpecOperation getOperation() {
      return this.operation;
   }

   public void setOperation(VirtualDeviceConfigSpecOperation var1) {
      this.operation = var1;
   }

   public VirtualDeviceConfigSpecFileOperation getFileOperation() {
      return this.fileOperation;
   }

   public void setFileOperation(VirtualDeviceConfigSpecFileOperation var1) {
      this.fileOperation = var1;
   }

   public VirtualDevice getDevice() {
      return this.device;
   }

   public void setDevice(VirtualDevice var1) {
      this.device = var1;
   }

   public List<VirtualMachineProfileSpec> getProfile() {
      if (this.profile == null) {
         this.profile = new ArrayList();
      }

      return this.profile;
   }

   public VirtualDeviceConfigSpecBackingSpec getBacking() {
      return this.backing;
   }

   public void setBacking(VirtualDeviceConfigSpecBackingSpec var1) {
      this.backing = var1;
   }
}
