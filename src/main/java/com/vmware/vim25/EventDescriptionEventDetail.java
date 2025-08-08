package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "EventDescriptionEventDetail",
   propOrder = {"key", "description", "category", "formatOnDatacenter", "formatOnComputeResource", "formatOnHost", "formatOnVm", "fullFormat", "longDescription"}
)
public class EventDescriptionEventDetail extends DynamicData {
   @XmlElement(
      required = true
   )
   protected String key;
   protected String description;
   @XmlElement(
      required = true
   )
   protected String category;
   @XmlElement(
      required = true
   )
   protected String formatOnDatacenter;
   @XmlElement(
      required = true
   )
   protected String formatOnComputeResource;
   @XmlElement(
      required = true
   )
   protected String formatOnHost;
   @XmlElement(
      required = true
   )
   protected String formatOnVm;
   @XmlElement(
      required = true
   )
   protected String fullFormat;
   protected String longDescription;

   public String getKey() {
      return this.key;
   }

   public void setKey(String var1) {
      this.key = var1;
   }

   public String getDescription() {
      return this.description;
   }

   public void setDescription(String var1) {
      this.description = var1;
   }

   public String getCategory() {
      return this.category;
   }

   public void setCategory(String var1) {
      this.category = var1;
   }

   public String getFormatOnDatacenter() {
      return this.formatOnDatacenter;
   }

   public void setFormatOnDatacenter(String var1) {
      this.formatOnDatacenter = var1;
   }

   public String getFormatOnComputeResource() {
      return this.formatOnComputeResource;
   }

   public void setFormatOnComputeResource(String var1) {
      this.formatOnComputeResource = var1;
   }

   public String getFormatOnHost() {
      return this.formatOnHost;
   }

   public void setFormatOnHost(String var1) {
      this.formatOnHost = var1;
   }

   public String getFormatOnVm() {
      return this.formatOnVm;
   }

   public void setFormatOnVm(String var1) {
      this.formatOnVm = var1;
   }

   public String getFullFormat() {
      return this.fullFormat;
   }

   public void setFullFormat(String var1) {
      this.fullFormat = var1;
   }

   public String getLongDescription() {
      return this.longDescription;
   }

   public void setLongDescription(String var1) {
      this.longDescription = var1;
   }
}
