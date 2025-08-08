package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "VMwareDVSVspanConfigSpec",
   propOrder = {"vspanSession", "operation"}
)
public class VMwareDVSVspanConfigSpec extends DynamicData {
   @XmlElement(
      required = true
   )
   protected VMwareVspanSession vspanSession;
   @XmlElement(
      required = true
   )
   protected String operation;

   public VMwareVspanSession getVspanSession() {
      return this.vspanSession;
   }

   public void setVspanSession(VMwareVspanSession var1) {
      this.vspanSession = var1;
   }

   public String getOperation() {
      return this.operation;
   }

   public void setOperation(String var1) {
      this.operation = var1;
   }
}
