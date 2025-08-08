package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "DistributedVirtualSwitchProductSpec",
   propOrder = {"name", "vendor", "version", "build", "forwardingClass", "bundleId", "bundleUrl"}
)
public class DistributedVirtualSwitchProductSpec extends DynamicData {
   protected String name;
   protected String vendor;
   protected String version;
   protected String build;
   protected String forwardingClass;
   protected String bundleId;
   protected String bundleUrl;

   public String getName() {
      return this.name;
   }

   public void setName(String var1) {
      this.name = var1;
   }

   public String getVendor() {
      return this.vendor;
   }

   public void setVendor(String var1) {
      this.vendor = var1;
   }

   public String getVersion() {
      return this.version;
   }

   public void setVersion(String var1) {
      this.version = var1;
   }

   public String getBuild() {
      return this.build;
   }

   public void setBuild(String var1) {
      this.build = var1;
   }

   public String getForwardingClass() {
      return this.forwardingClass;
   }

   public void setForwardingClass(String var1) {
      this.forwardingClass = var1;
   }

   public String getBundleId() {
      return this.bundleId;
   }

   public void setBundleId(String var1) {
      this.bundleId = var1;
   }

   public String getBundleUrl() {
      return this.bundleUrl;
   }

   public void setBundleUrl(String var1) {
      this.bundleUrl = var1;
   }
}
