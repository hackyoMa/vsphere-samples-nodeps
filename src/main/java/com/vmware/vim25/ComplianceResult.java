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
   name = "ComplianceResult",
   propOrder = {"profile", "complianceStatus", "entity", "checkTime", "failure"}
)
public class ComplianceResult extends DynamicData {
   protected ManagedObjectReference profile;
   @XmlElement(
      required = true
   )
   protected String complianceStatus;
   protected ManagedObjectReference entity;
   @XmlSchemaType(
      name = "dateTime"
   )
   protected XMLGregorianCalendar checkTime;
   protected List<ComplianceFailure> failure;

   public ManagedObjectReference getProfile() {
      return this.profile;
   }

   public void setProfile(ManagedObjectReference var1) {
      this.profile = var1;
   }

   public String getComplianceStatus() {
      return this.complianceStatus;
   }

   public void setComplianceStatus(String var1) {
      this.complianceStatus = var1;
   }

   public ManagedObjectReference getEntity() {
      return this.entity;
   }

   public void setEntity(ManagedObjectReference var1) {
      this.entity = var1;
   }

   public XMLGregorianCalendar getCheckTime() {
      return this.checkTime;
   }

   public void setCheckTime(XMLGregorianCalendar var1) {
      this.checkTime = var1;
   }

   public List<ComplianceFailure> getFailure() {
      if (this.failure == null) {
         this.failure = new ArrayList();
      }

      return this.failure;
   }
}
