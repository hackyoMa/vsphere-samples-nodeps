package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "DvsPortRuntimeChangeEvent",
   propOrder = {"portKey", "runtimeInfo"}
)
public class DvsPortRuntimeChangeEvent extends DvsEvent {
   @XmlElement(
      required = true
   )
   protected String portKey;
   @XmlElement(
      required = true
   )
   protected DVPortStatus runtimeInfo;

   public String getPortKey() {
      return this.portKey;
   }

   public void setPortKey(String var1) {
      this.portKey = var1;
   }

   public DVPortStatus getRuntimeInfo() {
      return this.runtimeInfo;
   }

   public void setRuntimeInfo(DVPortStatus var1) {
      this.runtimeInfo = var1;
   }
}
