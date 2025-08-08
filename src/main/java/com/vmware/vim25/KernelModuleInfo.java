package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "KernelModuleInfo",
   propOrder = {"id", "name", "version", "filename", "optionString", "loaded", "enabled", "useCount", "readOnlySection", "writableSection", "textSection", "dataSection", "bssSection"}
)
public class KernelModuleInfo extends DynamicData {
   protected int id;
   @XmlElement(
      required = true
   )
   protected String name;
   @XmlElement(
      required = true
   )
   protected String version;
   @XmlElement(
      required = true
   )
   protected String filename;
   @XmlElement(
      required = true
   )
   protected String optionString;
   protected boolean loaded;
   protected boolean enabled;
   protected int useCount;
   @XmlElement(
      required = true
   )
   protected KernelModuleSectionInfo readOnlySection;
   @XmlElement(
      required = true
   )
   protected KernelModuleSectionInfo writableSection;
   @XmlElement(
      required = true
   )
   protected KernelModuleSectionInfo textSection;
   @XmlElement(
      required = true
   )
   protected KernelModuleSectionInfo dataSection;
   @XmlElement(
      required = true
   )
   protected KernelModuleSectionInfo bssSection;

   public int getId() {
      return this.id;
   }

   public void setId(int var1) {
      this.id = var1;
   }

   public String getName() {
      return this.name;
   }

   public void setName(String var1) {
      this.name = var1;
   }

   public String getVersion() {
      return this.version;
   }

   public void setVersion(String var1) {
      this.version = var1;
   }

   public String getFilename() {
      return this.filename;
   }

   public void setFilename(String var1) {
      this.filename = var1;
   }

   public String getOptionString() {
      return this.optionString;
   }

   public void setOptionString(String var1) {
      this.optionString = var1;
   }

   public boolean isLoaded() {
      return this.loaded;
   }

   public void setLoaded(boolean var1) {
      this.loaded = var1;
   }

   public boolean isEnabled() {
      return this.enabled;
   }

   public void setEnabled(boolean var1) {
      this.enabled = var1;
   }

   public int getUseCount() {
      return this.useCount;
   }

   public void setUseCount(int var1) {
      this.useCount = var1;
   }

   public KernelModuleSectionInfo getReadOnlySection() {
      return this.readOnlySection;
   }

   public void setReadOnlySection(KernelModuleSectionInfo var1) {
      this.readOnlySection = var1;
   }

   public KernelModuleSectionInfo getWritableSection() {
      return this.writableSection;
   }

   public void setWritableSection(KernelModuleSectionInfo var1) {
      this.writableSection = var1;
   }

   public KernelModuleSectionInfo getTextSection() {
      return this.textSection;
   }

   public void setTextSection(KernelModuleSectionInfo var1) {
      this.textSection = var1;
   }

   public KernelModuleSectionInfo getDataSection() {
      return this.dataSection;
   }

   public void setDataSection(KernelModuleSectionInfo var1) {
      this.dataSection = var1;
   }

   public KernelModuleSectionInfo getBssSection() {
      return this.bssSection;
   }

   public void setBssSection(KernelModuleSectionInfo var1) {
      this.bssSection = var1;
   }
}
