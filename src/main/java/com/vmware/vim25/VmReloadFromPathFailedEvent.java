package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "VmReloadFromPathFailedEvent",
   propOrder = {"configPath"}
)
public class VmReloadFromPathFailedEvent extends VmEvent {
   @XmlElement(
      required = true
   )
   protected String configPath;

   public String getConfigPath() {
      return this.configPath;
   }

   public void setConfigPath(String var1) {
      this.configPath = var1;
   }
}
