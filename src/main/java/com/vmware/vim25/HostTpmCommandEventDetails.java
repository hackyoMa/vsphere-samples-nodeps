package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "HostTpmCommandEventDetails",
   propOrder = {"commandLine"}
)
public class HostTpmCommandEventDetails extends HostTpmEventDetails {
   @XmlElement(
      required = true
   )
   protected String commandLine;

   public String getCommandLine() {
      return this.commandLine;
   }

   public void setCommandLine(String var1) {
      this.commandLine = var1;
   }
}
