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
   name = "ApplyHostProfileConfigurationResult",
   propOrder = {"startTime", "completeTime", "host", "status", "errors"}
)
public class ApplyHostProfileConfigurationResult extends DynamicData {
   @XmlElement(
      required = true
   )
   @XmlSchemaType(
      name = "dateTime"
   )
   protected XMLGregorianCalendar startTime;
   @XmlElement(
      required = true
   )
   @XmlSchemaType(
      name = "dateTime"
   )
   protected XMLGregorianCalendar completeTime;
   @XmlElement(
      required = true
   )
   protected ManagedObjectReference host;
   @XmlElement(
      required = true
   )
   protected String status;
   protected List<LocalizedMethodFault> errors;

   public XMLGregorianCalendar getStartTime() {
      return this.startTime;
   }

   public void setStartTime(XMLGregorianCalendar var1) {
      this.startTime = var1;
   }

   public XMLGregorianCalendar getCompleteTime() {
      return this.completeTime;
   }

   public void setCompleteTime(XMLGregorianCalendar var1) {
      this.completeTime = var1;
   }

   public ManagedObjectReference getHost() {
      return this.host;
   }

   public void setHost(ManagedObjectReference var1) {
      this.host = var1;
   }

   public String getStatus() {
      return this.status;
   }

   public void setStatus(String var1) {
      this.status = var1;
   }

   public List<LocalizedMethodFault> getErrors() {
      if (this.errors == null) {
         this.errors = new ArrayList();
      }

      return this.errors;
   }
}
