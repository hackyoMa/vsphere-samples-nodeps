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
   name = "AnswerFileStatusResult",
   propOrder = {"checkedTime", "host", "status", "error"}
)
public class AnswerFileStatusResult extends DynamicData {
   @XmlElement(
      required = true
   )
   @XmlSchemaType(
      name = "dateTime"
   )
   protected XMLGregorianCalendar checkedTime;
   @XmlElement(
      required = true
   )
   protected ManagedObjectReference host;
   @XmlElement(
      required = true
   )
   protected String status;
   protected List<AnswerFileStatusError> error;

   public XMLGregorianCalendar getCheckedTime() {
      return this.checkedTime;
   }

   public void setCheckedTime(XMLGregorianCalendar var1) {
      this.checkedTime = var1;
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

   public List<AnswerFileStatusError> getError() {
      if (this.error == null) {
         this.error = new ArrayList();
      }

      return this.error;
   }
}
