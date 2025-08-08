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
   name = "LicenseFeatureInfo",
   propOrder = {"key", "featureName", "featureDescription", "state", "costUnit", "sourceRestriction", "dependentKey", "edition", "expiresOn"}
)
public class LicenseFeatureInfo extends DynamicData {
   @XmlElement(
      required = true
   )
   protected String key;
   @XmlElement(
      required = true
   )
   protected String featureName;
   protected String featureDescription;
   protected LicenseFeatureInfoState state;
   @XmlElement(
      required = true
   )
   protected String costUnit;
   protected String sourceRestriction;
   protected List<String> dependentKey;
   protected Boolean edition;
   @XmlSchemaType(
      name = "dateTime"
   )
   protected XMLGregorianCalendar expiresOn;

   public String getKey() {
      return this.key;
   }

   public void setKey(String var1) {
      this.key = var1;
   }

   public String getFeatureName() {
      return this.featureName;
   }

   public void setFeatureName(String var1) {
      this.featureName = var1;
   }

   public String getFeatureDescription() {
      return this.featureDescription;
   }

   public void setFeatureDescription(String var1) {
      this.featureDescription = var1;
   }

   public LicenseFeatureInfoState getState() {
      return this.state;
   }

   public void setState(LicenseFeatureInfoState var1) {
      this.state = var1;
   }

   public String getCostUnit() {
      return this.costUnit;
   }

   public void setCostUnit(String var1) {
      this.costUnit = var1;
   }

   public String getSourceRestriction() {
      return this.sourceRestriction;
   }

   public void setSourceRestriction(String var1) {
      this.sourceRestriction = var1;
   }

   public List<String> getDependentKey() {
      if (this.dependentKey == null) {
         this.dependentKey = new ArrayList();
      }

      return this.dependentKey;
   }

   public Boolean isEdition() {
      return this.edition;
   }

   public void setEdition(Boolean var1) {
      this.edition = var1;
   }

   public XMLGregorianCalendar getExpiresOn() {
      return this.expiresOn;
   }

   public void setExpiresOn(XMLGregorianCalendar var1) {
      this.expiresOn = var1;
   }
}
