package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlSeeAlso;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "HostPciPassthruConfig",
   propOrder = {"id", "passthruEnabled"}
)
@XmlSeeAlso({HostSriovConfig.class})
public class HostPciPassthruConfig extends DynamicData {
   @XmlElement(
      required = true
   )
   protected String id;
   protected boolean passthruEnabled;

   public String getId() {
      return this.id;
   }

   public void setId(String var1) {
      this.id = var1;
   }

   public boolean isPassthruEnabled() {
      return this.passthruEnabled;
   }

   public void setPassthruEnabled(boolean var1) {
      this.passthruEnabled = var1;
   }
}
