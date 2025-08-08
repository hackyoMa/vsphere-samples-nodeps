package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlSeeAlso;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "VirtualDiskRawDiskVer2BackingOption",
   propOrder = {"descriptorFileNameExtensions", "uuid"}
)
@XmlSeeAlso({VirtualDiskPartitionedRawDiskVer2BackingOption.class})
public class VirtualDiskRawDiskVer2BackingOption extends VirtualDeviceDeviceBackingOption {
   @XmlElement(
      required = true
   )
   protected ChoiceOption descriptorFileNameExtensions;
   protected boolean uuid;

   public ChoiceOption getDescriptorFileNameExtensions() {
      return this.descriptorFileNameExtensions;
   }

   public void setDescriptorFileNameExtensions(ChoiceOption var1) {
      this.descriptorFileNameExtensions = var1;
   }

   public boolean isUuid() {
      return this.uuid;
   }

   public void setUuid(boolean var1) {
      this.uuid = var1;
   }
}
