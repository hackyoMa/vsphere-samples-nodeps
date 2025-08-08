package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlSeeAlso;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "CpuIncompatible",
   propOrder = {"level", "registerName", "registerBits", "desiredBits", "host"}
)
@XmlSeeAlso({FaultToleranceCpuIncompatible.class, CpuCompatibilityUnknown.class, CpuIncompatible81EDX.class, CpuIncompatible1ECX.class})
public class CpuIncompatible extends VirtualHardwareCompatibilityIssue {
   protected int level;
   @XmlElement(
      required = true
   )
   protected String registerName;
   protected String registerBits;
   protected String desiredBits;
   protected ManagedObjectReference host;

   public int getLevel() {
      return this.level;
   }

   public void setLevel(int var1) {
      this.level = var1;
   }

   public String getRegisterName() {
      return this.registerName;
   }

   public void setRegisterName(String var1) {
      this.registerName = var1;
   }

   public String getRegisterBits() {
      return this.registerBits;
   }

   public void setRegisterBits(String var1) {
      this.registerBits = var1;
   }

   public String getDesiredBits() {
      return this.desiredBits;
   }

   public void setDesiredBits(String var1) {
      this.desiredBits = var1;
   }

   public ManagedObjectReference getHost() {
      return this.host;
   }

   public void setHost(ManagedObjectReference var1) {
      this.host = var1;
   }
}
