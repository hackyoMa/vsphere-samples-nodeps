package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlSchemaType;
import javax.xml.bind.annotation.XmlType;
import javax.xml.datatype.XMLGregorianCalendar;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "HostBIOSInfo",
   propOrder = {"biosVersion", "releaseDate", "vendor", "majorRelease", "minorRelease", "firmwareMajorRelease", "firmwareMinorRelease"}
)
public class HostBIOSInfo extends DynamicData {
   protected String biosVersion;
   @XmlSchemaType(
      name = "dateTime"
   )
   protected XMLGregorianCalendar releaseDate;
   protected String vendor;
   protected Integer majorRelease;
   protected Integer minorRelease;
   protected Integer firmwareMajorRelease;
   protected Integer firmwareMinorRelease;

   public String getBiosVersion() {
      return this.biosVersion;
   }

   public void setBiosVersion(String var1) {
      this.biosVersion = var1;
   }

   public XMLGregorianCalendar getReleaseDate() {
      return this.releaseDate;
   }

   public void setReleaseDate(XMLGregorianCalendar var1) {
      this.releaseDate = var1;
   }

   public String getVendor() {
      return this.vendor;
   }

   public void setVendor(String var1) {
      this.vendor = var1;
   }

   public Integer getMajorRelease() {
      return this.majorRelease;
   }

   public void setMajorRelease(Integer var1) {
      this.majorRelease = var1;
   }

   public Integer getMinorRelease() {
      return this.minorRelease;
   }

   public void setMinorRelease(Integer var1) {
      this.minorRelease = var1;
   }

   public Integer getFirmwareMajorRelease() {
      return this.firmwareMajorRelease;
   }

   public void setFirmwareMajorRelease(Integer var1) {
      this.firmwareMajorRelease = var1;
   }

   public Integer getFirmwareMinorRelease() {
      return this.firmwareMinorRelease;
   }

   public void setFirmwareMinorRelease(Integer var1) {
      this.firmwareMinorRelease = var1;
   }
}
