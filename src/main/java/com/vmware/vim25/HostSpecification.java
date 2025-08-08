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
   name = "HostSpecification",
   propOrder = {"createdTime", "lastModified", "host", "subSpecs", "changeID"}
)
public class HostSpecification extends DynamicData {
   @XmlElement(
      required = true
   )
   @XmlSchemaType(
      name = "dateTime"
   )
   protected XMLGregorianCalendar createdTime;
   @XmlSchemaType(
      name = "dateTime"
   )
   protected XMLGregorianCalendar lastModified;
   @XmlElement(
      required = true
   )
   protected ManagedObjectReference host;
   protected List<HostSubSpecification> subSpecs;
   protected String changeID;

   public XMLGregorianCalendar getCreatedTime() {
      return this.createdTime;
   }

   public void setCreatedTime(XMLGregorianCalendar var1) {
      this.createdTime = var1;
   }

   public XMLGregorianCalendar getLastModified() {
      return this.lastModified;
   }

   public void setLastModified(XMLGregorianCalendar var1) {
      this.lastModified = var1;
   }

   public ManagedObjectReference getHost() {
      return this.host;
   }

   public void setHost(ManagedObjectReference var1) {
      this.host = var1;
   }

   public List<HostSubSpecification> getSubSpecs() {
      if (this.subSpecs == null) {
         this.subSpecs = new ArrayList();
      }

      return this.subSpecs;
   }

   public String getChangeID() {
      return this.changeID;
   }

   public void setChangeID(String var1) {
      this.changeID = var1;
   }
}
