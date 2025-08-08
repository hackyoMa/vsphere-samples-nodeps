package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "OvfCpuCompatibility",
   propOrder = {"registerName", "level", "registerValue", "desiredRegisterValue"}
)
public class OvfCpuCompatibility extends OvfImport {
   @XmlElement(
      required = true
   )
   protected String registerName;
   protected int level;
   @XmlElement(
      required = true
   )
   protected String registerValue;
   @XmlElement(
      required = true
   )
   protected String desiredRegisterValue;

   public String getRegisterName() {
      return this.registerName;
   }

   public void setRegisterName(String var1) {
      this.registerName = var1;
   }

   public int getLevel() {
      return this.level;
   }

   public void setLevel(int var1) {
      this.level = var1;
   }

   public String getRegisterValue() {
      return this.registerValue;
   }

   public void setRegisterValue(String var1) {
      this.registerValue = var1;
   }

   public String getDesiredRegisterValue() {
      return this.desiredRegisterValue;
   }

   public void setDesiredRegisterValue(String var1) {
      this.desiredRegisterValue = var1;
   }
}
