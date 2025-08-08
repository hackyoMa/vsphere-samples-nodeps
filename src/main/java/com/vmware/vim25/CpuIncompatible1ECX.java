package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "CpuIncompatible1ECX",
   propOrder = {"sse3", "pclmulqdq", "ssse3", "sse41", "sse42", "aes", "other", "otherOnly"}
)
public class CpuIncompatible1ECX extends CpuIncompatible {
   protected boolean sse3;
   protected Boolean pclmulqdq;
   protected boolean ssse3;
   protected boolean sse41;
   protected boolean sse42;
   protected Boolean aes;
   protected boolean other;
   protected boolean otherOnly;

   public boolean isSse3() {
      return this.sse3;
   }

   public void setSse3(boolean var1) {
      this.sse3 = var1;
   }

   public Boolean isPclmulqdq() {
      return this.pclmulqdq;
   }

   public void setPclmulqdq(Boolean var1) {
      this.pclmulqdq = var1;
   }

   public boolean isSsse3() {
      return this.ssse3;
   }

   public void setSsse3(boolean var1) {
      this.ssse3 = var1;
   }

   public boolean isSse41() {
      return this.sse41;
   }

   public void setSse41(boolean var1) {
      this.sse41 = var1;
   }

   public boolean isSse42() {
      return this.sse42;
   }

   public void setSse42(boolean var1) {
      this.sse42 = var1;
   }

   public Boolean isAes() {
      return this.aes;
   }

   public void setAes(Boolean var1) {
      this.aes = var1;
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
