package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlSchemaType;
import javax.xml.bind.annotation.XmlType;
import javax.xml.datatype.XMLGregorianCalendar;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "LicenseDiagnostics",
   propOrder = {"sourceLastChanged", "sourceLost", "sourceLatency", "licenseRequests", "licenseRequestFailures", "licenseFeatureUnknowns", "opState", "lastStatusUpdate", "opFailureMessage"}
)
public class LicenseDiagnostics extends DynamicData {
   @XmlElement(
      required = true
   )
   @XmlSchemaType(
      name = "dateTime"
   )
   protected XMLGregorianCalendar sourceLastChanged;
   @XmlElement(
      required = true
   )
   protected String sourceLost;
   protected float sourceLatency;
   @XmlElement(
      required = true
   )
   protected String licenseRequests;
   @XmlElement(
      required = true
   )
   protected String licenseRequestFailures;
   @XmlElement(
      required = true
   )
   protected String licenseFeatureUnknowns;
   @XmlElement(
      required = true
   )
   protected LicenseManagerState opState;
   @XmlElement(
      required = true
   )
   @XmlSchemaType(
      name = "dateTime"
   )
   protected XMLGregorianCalendar lastStatusUpdate;
   @XmlElement(
      required = true
   )
   protected String opFailureMessage;

   public XMLGregorianCalendar getSourceLastChanged() {
      return this.sourceLastChanged;
   }

   public void setSourceLastChanged(XMLGregorianCalendar var1) {
      this.sourceLastChanged = var1;
   }

   public String getSourceLost() {
      return this.sourceLost;
   }

   public void setSourceLost(String var1) {
      this.sourceLost = var1;
   }

   public float getSourceLatency() {
      return this.sourceLatency;
   }

   public void setSourceLatency(float var1) {
      this.sourceLatency = var1;
   }

   public String getLicenseRequests() {
      return this.licenseRequests;
   }

   public void setLicenseRequests(String var1) {
      this.licenseRequests = var1;
   }

   public String getLicenseRequestFailures() {
      return this.licenseRequestFailures;
   }

   public void setLicenseRequestFailures(String var1) {
      this.licenseRequestFailures = var1;
   }

   public String getLicenseFeatureUnknowns() {
      return this.licenseFeatureUnknowns;
   }

   public void setLicenseFeatureUnknowns(String var1) {
      this.licenseFeatureUnknowns = var1;
   }

   public LicenseManagerState getOpState() {
      return this.opState;
   }

   public void setOpState(LicenseManagerState var1) {
      this.opState = var1;
   }

   public XMLGregorianCalendar getLastStatusUpdate() {
      return this.lastStatusUpdate;
   }

   public void setLastStatusUpdate(XMLGregorianCalendar var1) {
      this.lastStatusUpdate = var1;
   }

   public String getOpFailureMessage() {
      return this.opFailureMessage;
   }

   public void setOpFailureMessage(String var1) {
      this.opFailureMessage = var1;
   }
}
