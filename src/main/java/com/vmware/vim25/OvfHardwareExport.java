package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlSeeAlso;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "OvfHardwareExport",
   propOrder = {"device", "vmPath"}
)
@XmlSeeAlso({OvfUnableToExportDisk.class, OvfUnknownDeviceBacking.class, OvfUnsupportedDeviceExport.class, OvfConnectedDevice.class})
public class OvfHardwareExport extends OvfExport {
   protected VirtualDevice device;
   @XmlElement(
      required = true
   )
   protected String vmPath;

   public VirtualDevice getDevice() {
      return this.device;
   }

   public void setDevice(VirtualDevice var1) {
      this.device = var1;
   }

   public String getVmPath() {
      return this.vmPath;
   }

   public void setVmPath(String var1) {
      this.vmPath = var1;
   }
}
