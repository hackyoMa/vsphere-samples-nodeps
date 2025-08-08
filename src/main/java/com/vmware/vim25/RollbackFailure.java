package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "RollbackFailure",
   propOrder = {"entityName", "entityType"}
)
public class RollbackFailure extends DvsFault {
   @XmlElement(
      required = true
   )
   protected String entityName;
   @XmlElement(
      required = true
   )
   protected String entityType;

   public String getEntityName() {
      return this.entityName;
   }

   public void setEntityName(String var1) {
      this.entityName = var1;
   }

   public String getEntityType() {
      return this.entityType;
   }

   public void setEntityType(String var1) {
      this.entityType = var1;
   }
}
