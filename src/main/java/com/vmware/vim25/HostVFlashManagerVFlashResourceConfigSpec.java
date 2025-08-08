package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "HostVFlashManagerVFlashResourceConfigSpec",
   propOrder = {"vffsUuid"}
)
public class HostVFlashManagerVFlashResourceConfigSpec extends DynamicData {
   @XmlElement(
      required = true
   )
   protected String vffsUuid;

   public String getVffsUuid() {
      return this.vffsUuid;
   }

   public void setVffsUuid(String var1) {
      this.vffsUuid = var1;
   }
}
