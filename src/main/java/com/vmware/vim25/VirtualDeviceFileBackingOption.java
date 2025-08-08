package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlSeeAlso;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "VirtualDeviceFileBackingOption",
   propOrder = {"fileNameExtensions"}
)
@XmlSeeAlso({VirtualDiskFlatVer2BackingOption.class, VirtualCdromIsoBackingOption.class, VirtualDiskSeSparseBackingOption.class, VirtualParallelPortFileBackingOption.class, VirtualDiskSparseVer2BackingOption.class, VirtualDiskSparseVer1BackingOption.class, VirtualFloppyImageBackingOption.class, VirtualDiskFlatVer1BackingOption.class, VirtualSerialPortFileBackingOption.class, VirtualDiskLocalPMemBackingOption.class})
public class VirtualDeviceFileBackingOption extends VirtualDeviceBackingOption {
   protected ChoiceOption fileNameExtensions;

   public ChoiceOption getFileNameExtensions() {
      return this.fileNameExtensions;
   }

   public void setFileNameExtensions(ChoiceOption var1) {
      this.fileNameExtensions = var1;
   }
}
