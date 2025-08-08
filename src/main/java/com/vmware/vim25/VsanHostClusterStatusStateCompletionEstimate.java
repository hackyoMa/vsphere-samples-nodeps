package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlSchemaType;
import javax.xml.bind.annotation.XmlType;
import javax.xml.datatype.XMLGregorianCalendar;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "VsanHostClusterStatusStateCompletionEstimate",
   propOrder = {"completeTime", "percentComplete"}
)
public class VsanHostClusterStatusStateCompletionEstimate extends DynamicData {
   @XmlSchemaType(
      name = "dateTime"
   )
   protected XMLGregorianCalendar completeTime;
   protected Integer percentComplete;

   public XMLGregorianCalendar getCompleteTime() {
      return this.completeTime;
   }

   public void setCompleteTime(XMLGregorianCalendar var1) {
      this.completeTime = var1;
   }

   public Integer getPercentComplete() {
      return this.percentComplete;
   }

   public void setPercentComplete(Integer var1) {
      this.percentComplete = var1;
   }
}
