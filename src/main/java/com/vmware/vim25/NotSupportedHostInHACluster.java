package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "NotSupportedHostInHACluster",
   propOrder = {"hostName", "build"}
)
public class NotSupportedHostInHACluster extends NotSupportedHost {
   @XmlElement(
      required = true
   )
   protected String hostName;
   @XmlElement(
      required = true
   )
   protected String build;

   public String getHostName() {
      return this.hostName;
   }

   public void setHostName(String var1) {
      this.hostName = var1;
   }

   public String getBuild() {
      return this.build;
   }

   public void setBuild(String var1) {
      this.build = var1;
   }
}
