package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlSeeAlso;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "IoFilterInfo",
   propOrder = {"id", "name", "vendor", "version", "type", "summary", "releaseDate"}
)
@XmlSeeAlso({ClusterIoFilterInfo.class, HostIoFilterInfo.class})
public class IoFilterInfo extends DynamicData {
   @XmlElement(
      required = true
   )
   protected String id;
   @XmlElement(
      required = true
   )
   protected String name;
   @XmlElement(
      required = true
   )
   protected String vendor;
   @XmlElement(
      required = true
   )
   protected String version;
   protected String type;
   protected String summary;
   protected String releaseDate;

   public String getId() {
      return this.id;
   }

   public void setId(String var1) {
      this.id = var1;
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

   public String getType() {
      return this.type;
   }

   public void setType(String var1) {
      this.type = var1;
   }

   public String getSummary() {
      return this.summary;
   }

   public void setSummary(String var1) {
      this.summary = var1;
   }

   public String getReleaseDate() {
      return this.releaseDate;
   }

   public void setReleaseDate(String var1) {
      this.releaseDate = var1;
   }
}
