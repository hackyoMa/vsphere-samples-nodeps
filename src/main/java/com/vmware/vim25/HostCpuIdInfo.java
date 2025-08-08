package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "HostCpuIdInfo",
   propOrder = {"level", "vendor", "eax", "ebx", "ecx", "edx"}
)
public class HostCpuIdInfo extends DynamicData {
   protected int level;
   protected String vendor;
   protected String eax;
   protected String ebx;
   protected String ecx;
   protected String edx;

   public int getLevel() {
      return this.level;
   }

   public void setLevel(int var1) {
      this.level = var1;
   }

   public String getVendor() {
      return this.vendor;
   }

   public void setVendor(String var1) {
      this.vendor = var1;
   }

   public String getEax() {
      return this.eax;
   }

   public void setEax(String var1) {
      this.eax = var1;
   }

   public String getEbx() {
      return this.ebx;
   }

   public void setEbx(String var1) {
      this.ebx = var1;
   }

   public String getEcx() {
      return this.ecx;
   }

   public void setEcx(String var1) {
      this.ecx = var1;
   }

   public String getEdx() {
      return this.edx;
   }

   public void setEdx(String var1) {
      this.edx = var1;
   }
}
