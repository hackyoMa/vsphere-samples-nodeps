package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "VAppProductInfo",
   propOrder = {"key", "classId", "instanceId", "name", "vendor", "version", "fullVersion", "vendorUrl", "productUrl", "appUrl"}
)
public class VAppProductInfo extends DynamicData {
   protected int key;
   protected String classId;
   protected String instanceId;
   protected String name;
   protected String vendor;
   protected String version;
   protected String fullVersion;
   protected String vendorUrl;
   protected String productUrl;
   protected String appUrl;

   public int getKey() {
      return this.key;
   }

   public void setKey(int var1) {
      this.key = var1;
   }

   public String getClassId() {
      return this.classId;
   }

   public void setClassId(String var1) {
      this.classId = var1;
   }

   public String getInstanceId() {
      return this.instanceId;
   }

   public void setInstanceId(String var1) {
      this.instanceId = var1;
   }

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

   public String getFullVersion() {
      return this.fullVersion;
   }

   public void setFullVersion(String var1) {
      this.fullVersion = var1;
   }

   public String getVendorUrl() {
      return this.vendorUrl;
   }

   public void setVendorUrl(String var1) {
      this.vendorUrl = var1;
   }

   public String getProductUrl() {
      return this.productUrl;
   }

   public void setProductUrl(String var1) {
      this.productUrl = var1;
   }

   public String getAppUrl() {
      return this.appUrl;
   }

   public void setAppUrl(String var1) {
      this.appUrl = var1;
   }
}
