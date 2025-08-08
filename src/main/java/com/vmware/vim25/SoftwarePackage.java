package com.vmware.vim25;

import java.util.ArrayList;
import java.util.List;
import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlSchemaType;
import javax.xml.bind.annotation.XmlType;
import javax.xml.datatype.XMLGregorianCalendar;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "SoftwarePackage",
   propOrder = {"name", "version", "type", "vendor", "acceptanceLevel", "summary", "description", "referenceURL", "creationDate", "depends", "conflicts", "replaces", "provides", "maintenanceModeRequired", "hardwarePlatformsRequired", "capability", "tag", "payload"}
)
public class SoftwarePackage extends DynamicData {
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
   protected String type;
   @XmlElement(
      required = true
   )
   protected String vendor;
   @XmlElement(
      required = true
   )
   protected String acceptanceLevel;
   @XmlElement(
      required = true
   )
   protected String summary;
   @XmlElement(
      required = true
   )
   protected String description;
   protected List<String> referenceURL;
   @XmlSchemaType(
      name = "dateTime"
   )
   protected XMLGregorianCalendar creationDate;
   protected List<Relation> depends;
   protected List<Relation> conflicts;
   protected List<Relation> replaces;
   protected List<String> provides;
   protected Boolean maintenanceModeRequired;
   protected List<String> hardwarePlatformsRequired;
   @XmlElement(
      required = true
   )
   protected SoftwarePackageCapability capability;
   protected List<String> tag;
   protected List<String> payload;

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

   public String getType() {
      return this.type;
   }

   public void setType(String var1) {
      this.type = var1;
   }

   public String getVendor() {
      return this.vendor;
   }

   public void setVendor(String var1) {
      this.vendor = var1;
   }

   public String getAcceptanceLevel() {
      return this.acceptanceLevel;
   }

   public void setAcceptanceLevel(String var1) {
      this.acceptanceLevel = var1;
   }

   public String getSummary() {
      return this.summary;
   }

   public void setSummary(String var1) {
      this.summary = var1;
   }

   public String getDescription() {
      return this.description;
   }

   public void setDescription(String var1) {
      this.description = var1;
   }

   public List<String> getReferenceURL() {
      if (this.referenceURL == null) {
         this.referenceURL = new ArrayList();
      }

      return this.referenceURL;
   }

   public XMLGregorianCalendar getCreationDate() {
      return this.creationDate;
   }

   public void setCreationDate(XMLGregorianCalendar var1) {
      this.creationDate = var1;
   }

   public List<Relation> getDepends() {
      if (this.depends == null) {
         this.depends = new ArrayList();
      }

      return this.depends;
   }

   public List<Relation> getConflicts() {
      if (this.conflicts == null) {
         this.conflicts = new ArrayList();
      }

      return this.conflicts;
   }

   public List<Relation> getReplaces() {
      if (this.replaces == null) {
         this.replaces = new ArrayList();
      }

      return this.replaces;
   }

   public List<String> getProvides() {
      if (this.provides == null) {
         this.provides = new ArrayList();
      }

      return this.provides;
   }

   public Boolean isMaintenanceModeRequired() {
      return this.maintenanceModeRequired;
   }

   public void setMaintenanceModeRequired(Boolean var1) {
      this.maintenanceModeRequired = var1;
   }

   public List<String> getHardwarePlatformsRequired() {
      if (this.hardwarePlatformsRequired == null) {
         this.hardwarePlatformsRequired = new ArrayList();
      }

      return this.hardwarePlatformsRequired;
   }

   public SoftwarePackageCapability getCapability() {
      return this.capability;
   }

   public void setCapability(SoftwarePackageCapability var1) {
      this.capability = var1;
   }

   public List<String> getTag() {
      if (this.tag == null) {
         this.tag = new ArrayList();
      }

      return this.tag;
   }

   public List<String> getPayload() {
      if (this.payload == null) {
         this.payload = new ArrayList();
      }

      return this.payload;
   }
}
