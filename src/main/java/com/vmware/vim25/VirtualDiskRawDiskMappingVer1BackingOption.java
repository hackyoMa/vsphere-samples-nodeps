package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "VirtualDiskRawDiskMappingVer1BackingOption",
   propOrder = {"descriptorFileNameExtensions", "compatibilityMode", "diskMode", "uuid"}
)
public class VirtualDiskRawDiskMappingVer1BackingOption extends VirtualDeviceDeviceBackingOption {
   protected ChoiceOption descriptorFileNameExtensions;
   @XmlElement(
      required = true
   )
   protected ChoiceOption compatibilityMode;
   @XmlElement(
      required = true
   )
   protected ChoiceOption diskMode;
   protected boolean uuid;

   public ChoiceOption getDescriptorFileNameExtensions() {
      return this.descriptorFileNameExtensions;
   }

   public void setDescriptorFileNameExtensions(ChoiceOption var1) {
      this.descriptorFileNameExtensions = var1;
   }

   public ChoiceOption getCompatibilityMode() {
      return this.compatibilityMode;
   }

   public void setCompatibilityMode(ChoiceOption var1) {
      this.compatibilityMode = var1;
   }

   public ChoiceOption getDiskMode() {
      return this.diskMode;
   }

   public void setDiskMode(ChoiceOption var1) {
      this.diskMode = var1;
   }

   public boolean isUuid() {
      return this.uuid;
   }

   public void setUuid(boolean var1) {
      this.uuid = var1;
   }
}
