package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlSeeAlso;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "DeviceNotSupported",
   propOrder = {"device", "reason"}
)
@XmlSeeAlso({DeviceControllerNotSupported.class, SharedBusControllerNotSupported.class, RemoteDeviceNotSupported.class, NonPersistentDisksNotSupported.class, RawDiskNotSupported.class, DigestNotSupported.class, VirtualEthernetCardNotSupported.class, FileBackedPortNotSupported.class, DeviceBackingNotSupported.class, VirtualDiskModeNotSupported.class, MultiWriterNotSupported.class, VMINotSupported.class, RDMNotSupported.class})
public class DeviceNotSupported extends VirtualHardwareCompatibilityIssue {
   @XmlElement(
      required = true
   )
   protected String device;
   protected String reason;

   public String getDevice() {
      return this.device;
   }

   public void setDevice(String var1) {
      this.device = var1;
   }

   public String getReason() {
      return this.reason;
   }

   public void setReason(String var1) {
      this.reason = var1;
   }
}
