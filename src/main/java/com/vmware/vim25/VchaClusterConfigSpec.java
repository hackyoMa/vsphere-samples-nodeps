package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "VchaClusterConfigSpec",
   propOrder = {"passiveIp", "witnessIp"}
)
public class VchaClusterConfigSpec extends DynamicData {
   @XmlElement(
      required = true
   )
   protected String passiveIp;
   @XmlElement(
      required = true
   )
   protected String witnessIp;

   public String getPassiveIp() {
      return this.passiveIp;
   }

   public void setPassiveIp(String var1) {
      this.passiveIp = var1;
   }

   public String getWitnessIp() {
      return this.witnessIp;
   }

   public void setWitnessIp(String var1) {
      this.witnessIp = var1;
   }
}
