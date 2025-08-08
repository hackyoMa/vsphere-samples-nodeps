package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "DvsApplyOperationFaultFaultOnObject",
   propOrder = {"objectId", "type", "fault"}
)
public class DvsApplyOperationFaultFaultOnObject extends DynamicData {
   @XmlElement(
      required = true
   )
   protected String objectId;
   @XmlElement(
      required = true
   )
   protected String type;
   @XmlElement(
      required = true
   )
   protected LocalizedMethodFault fault;

   public String getObjectId() {
      return this.objectId;
   }

   public void setObjectId(String var1) {
      this.objectId = var1;
   }

   public String getType() {
      return this.type;
   }

   public void setType(String var1) {
      this.type = var1;
   }

   public LocalizedMethodFault getFault() {
      return this.fault;
   }

   public void setFault(LocalizedMethodFault var1) {
      this.fault = var1;
   }
}
