package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "CpuIncompatible81EDX",
   propOrder = {"nx", "ffxsr", "rdtscp", "lm", "other", "otherOnly"}
)
public class CpuIncompatible81EDX extends CpuIncompatible {
   protected boolean nx;
   protected boolean ffxsr;
   protected boolean rdtscp;
   protected boolean lm;
   protected boolean other;
   protected boolean otherOnly;

   public boolean isNx() {
      return this.nx;
   }

   public void setNx(boolean var1) {
      this.nx = var1;
   }

   public boolean isFfxsr() {
      return this.ffxsr;
   }

   public void setFfxsr(boolean var1) {
      this.ffxsr = var1;
   }

   public boolean isRdtscp() {
      return this.rdtscp;
   }

   public void setRdtscp(boolean var1) {
      this.rdtscp = var1;
   }

   public boolean isLm() {
      return this.lm;
   }

   public void setLm(boolean var1) {
      this.lm = var1;
   }

   public boolean isOther() {
      return this.other;
   }

   public void setOther(boolean var1) {
      this.other = var1;
   }

   public boolean isOtherOnly() {
      return this.otherOnly;
   }

   public void setOtherOnly(boolean var1) {
      this.otherOnly = var1;
   }
}
