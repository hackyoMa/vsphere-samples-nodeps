package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlSeeAlso;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "HostPciPassthruInfo",
   propOrder = {"id", "dependentDevice", "passthruEnabled", "passthruCapable", "passthruActive"}
)
@XmlSeeAlso({HostSriovInfo.class})
public class HostPciPassthruInfo extends DynamicData {
   @XmlElement(
      required = true
   )
   protected String id;
   @XmlElement(
      required = true
   )
   protected String dependentDevice;
   protected boolean passthruEnabled;
   protected boolean passthruCapable;
   protected boolean passthruActive;

   public String getId() {
      return this.id;
   }

   public void setId(String var1) {
      this.id = var1;
   }

   public String getDependentDevice() {
      return this.dependentDevice;
   }

   public void setDependentDevice(String var1) {
      this.dependentDevice = var1;
   }

   public boolean isPassthruEnabled() {
      return this.passthruEnabled;
   }

   public void setPassthruEnabled(boolean var1) {
      this.passthruEnabled = var1;
   }

   public boolean isPassthruCapable() {
      return this.passthruCapable;
   }

   public void setPassthruCapable(boolean var1) {
      this.passthruCapable = var1;
   }

   public boolean isPassthruActive() {
      return this.passthruActive;
   }

   public void setPassthruActive(boolean var1) {
      this.passthruActive = var1;
   }
}
