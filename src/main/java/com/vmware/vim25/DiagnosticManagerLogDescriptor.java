package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "DiagnosticManagerLogDescriptor",
   propOrder = {"key", "fileName", "creator", "format", "mimeType", "info"}
)
public class DiagnosticManagerLogDescriptor extends DynamicData {
   @XmlElement(
      required = true
   )
   protected String key;
   @XmlElement(
      required = true
   )
   protected String fileName;
   @XmlElement(
      required = true
   )
   protected String creator;
   @XmlElement(
      required = true
   )
   protected String format;
   @XmlElement(
      required = true
   )
   protected String mimeType;
   @XmlElement(
      required = true
   )
   protected Description info;

   public String getKey() {
      return this.key;
   }

   public void setKey(String var1) {
      this.key = var1;
   }

   public String getFileName() {
      return this.fileName;
   }

   public void setFileName(String var1) {
      this.fileName = var1;
   }

   public String getCreator() {
      return this.creator;
   }

   public void setCreator(String var1) {
      this.creator = var1;
   }

   public String getFormat() {
      return this.format;
   }

   public void setFormat(String var1) {
      this.format = var1;
   }

   public String getMimeType() {
      return this.mimeType;
   }

   public void setMimeType(String var1) {
      this.mimeType = var1;
   }

   public Description getInfo() {
      return this.info;
   }

   public void setInfo(Description var1) {
      this.info = var1;
   }
}
