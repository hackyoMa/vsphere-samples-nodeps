package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "AboutInfo",
   propOrder = {"name", "fullName", "vendor", "version", "build", "localeVersion", "localeBuild", "osType", "productLineId", "apiType", "apiVersion", "instanceUuid", "licenseProductName", "licenseProductVersion"}
)
public class AboutInfo extends DynamicData {
   @XmlElement(
      required = true
   )
   protected String name;
   @XmlElement(
      required = true
   )
   protected String fullName;
   @XmlElement(
      required = true
   )
   protected String vendor;
   @XmlElement(
      required = true
   )
   protected String version;
   @XmlElement(
      required = true
   )
   protected String build;
   protected String localeVersion;
   protected String localeBuild;
   @XmlElement(
      required = true
   )
   protected String osType;
   @XmlElement(
      required = true
   )
   protected String productLineId;
   @XmlElement(
      required = true
   )
   protected String apiType;
   @XmlElement(
      required = true
   )
   protected String apiVersion;
   protected String instanceUuid;
   protected String licenseProductName;
   protected String licenseProductVersion;

   public String getName() {
      return this.name;
   }

   public void setName(String var1) {
      this.name = var1;
   }

   public String getFullName() {
      return this.fullName;
   }

   public void setFullName(String var1) {
      this.fullName = var1;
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

   public String getLocaleVersion() {
      return this.localeVersion;
   }

   public void setLocaleVersion(String var1) {
      this.localeVersion = var1;
   }

   public String getLocaleBuild() {
      return this.localeBuild;
   }

   public void setLocaleBuild(String var1) {
      this.localeBuild = var1;
   }

   public String getOsType() {
      return this.osType;
   }

   public void setOsType(String var1) {
      this.osType = var1;
   }

   public String getProductLineId() {
      return this.productLineId;
   }

   public void setProductLineId(String var1) {
      this.productLineId = var1;
   }

   public String getApiType() {
      return this.apiType;
   }

   public void setApiType(String var1) {
      this.apiType = var1;
   }

   public String getApiVersion() {
      return this.apiVersion;
   }

   public void setApiVersion(String var1) {
      this.apiVersion = var1;
   }

   public String getInstanceUuid() {
      return this.instanceUuid;
   }

   public void setInstanceUuid(String var1) {
      this.instanceUuid = var1;
   }

   public String getLicenseProductName() {
      return this.licenseProductName;
   }

   public void setLicenseProductName(String var1) {
      this.licenseProductName = var1;
   }

   public String getLicenseProductVersion() {
      return this.licenseProductVersion;
   }

   public void setLicenseProductVersion(String var1) {
      this.licenseProductVersion = var1;
   }
}
