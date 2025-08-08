package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "VMwareDvsLacpCapability",
   propOrder = {"lacpSupported", "multiLacpGroupSupported"}
)
public class VMwareDvsLacpCapability extends DynamicData {
   protected Boolean lacpSupported;
   protected Boolean multiLacpGroupSupported;

   public Boolean isLacpSupported() {
      return this.lacpSupported;
   }

   public void setLacpSupported(Boolean var1) {
      this.lacpSupported = var1;
   }

   public Boolean isMultiLacpGroupSupported() {
      return this.multiLacpGroupSupported;
   }

   public void setMultiLacpGroupSupported(Boolean var1) {
      this.multiLacpGroupSupported = var1;
   }
}
