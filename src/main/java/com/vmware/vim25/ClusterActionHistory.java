package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlSchemaType;
import javax.xml.bind.annotation.XmlType;
import javax.xml.datatype.XMLGregorianCalendar;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "ClusterActionHistory",
   propOrder = {"action", "time"}
)
public class ClusterActionHistory extends DynamicData {
   @XmlElement(
      required = true
   )
   protected ClusterAction action;
   @XmlElement(
      required = true
   )
   @XmlSchemaType(
      name = "dateTime"
   )
   protected XMLGregorianCalendar time;

   public ClusterAction getAction() {
      return this.action;
   }

   public void setAction(ClusterAction var1) {
      this.action = var1;
   }

   public XMLGregorianCalendar getTime() {
      return this.time;
   }

   public void setTime(XMLGregorianCalendar var1) {
      this.time = var1;
   }
}
