package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "OvfNoSupportedHardwareFamily",
   propOrder = {"version"}
)
public class OvfNoSupportedHardwareFamily extends OvfUnsupportedPackage {
   @XmlElement(
      required = true
   )
   protected String version;

   public String getVersion() {
      return this.version;
   }

   public void setVersion(String var1) {
      this.version = var1;
   }
}
