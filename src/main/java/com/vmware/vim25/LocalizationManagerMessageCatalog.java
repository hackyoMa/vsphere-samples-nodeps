package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlSchemaType;
import javax.xml.bind.annotation.XmlType;
import javax.xml.datatype.XMLGregorianCalendar;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "LocalizationManagerMessageCatalog",
   propOrder = {"moduleName", "catalogName", "locale", "catalogUri", "lastModified", "md5Sum", "version"}
)
public class LocalizationManagerMessageCatalog extends DynamicData {
   @XmlElement(
      required = true
   )
   protected String moduleName;
   @XmlElement(
      required = true
   )
   protected String catalogName;
   @XmlElement(
      required = true
   )
   protected String locale;
   @XmlElement(
      required = true
   )
   protected String catalogUri;
   @XmlSchemaType(
      name = "dateTime"
   )
   protected XMLGregorianCalendar lastModified;
   @XmlElement(
      name = "md5sum"
   )
   protected String md5Sum;
   protected String version;

   public String getModuleName() {
      return this.moduleName;
   }

   public void setModuleName(String var1) {
      this.moduleName = var1;
   }

   public String getCatalogName() {
      return this.catalogName;
   }

   public void setCatalogName(String var1) {
      this.catalogName = var1;
   }

   public String getLocale() {
      return this.locale;
   }

   public void setLocale(String var1) {
      this.locale = var1;
   }

   public String getCatalogUri() {
      return this.catalogUri;
   }

   public void setCatalogUri(String var1) {
      this.catalogUri = var1;
   }

   public XMLGregorianCalendar getLastModified() {
      return this.lastModified;
   }

   public void setLastModified(XMLGregorianCalendar var1) {
      this.lastModified = var1;
   }

   public String getMd5Sum() {
      return this.md5Sum;
   }

   public void setMd5Sum(String var1) {
      this.md5Sum = var1;
   }

   public String getVersion() {
      return this.version;
   }

   public void setVersion(String var1) {
      this.version = var1;
   }
}
