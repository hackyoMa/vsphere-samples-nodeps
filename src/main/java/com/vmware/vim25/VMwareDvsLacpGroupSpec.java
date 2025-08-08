package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "VMwareDvsLacpGroupSpec",
   propOrder = {"lacpGroupConfig", "operation"}
)
public class VMwareDvsLacpGroupSpec extends DynamicData {
   @XmlElement(
      required = true
   )
   protected VMwareDvsLacpGroupConfig lacpGroupConfig;
   @XmlElement(
      required = true
   )
   protected String operation;

   public VMwareDvsLacpGroupConfig getLacpGroupConfig() {
      return this.lacpGroupConfig;
   }

   public void setLacpGroupConfig(VMwareDvsLacpGroupConfig var1) {
      this.lacpGroupConfig = var1;
   }

   public String getOperation() {
      return this.operation;
   }

   public void setOperation(String var1) {
      this.operation = var1;
   }
}
