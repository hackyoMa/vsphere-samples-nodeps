package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "VsanHostVsanDiskInfo",
   propOrder = {"vsanUuid", "formatVersion"}
)
public class VsanHostVsanDiskInfo extends DynamicData {
   @XmlElement(
      required = true
   )
   protected String vsanUuid;
   protected int formatVersion;

   public String getVsanUuid() {
      return this.vsanUuid;
   }

   public void setVsanUuid(String var1) {
      this.vsanUuid = var1;
   }

   public int getFormatVersion() {
      return this.formatVersion;
   }

   public void setFormatVersion(int var1) {
      this.formatVersion = var1;
   }
}
