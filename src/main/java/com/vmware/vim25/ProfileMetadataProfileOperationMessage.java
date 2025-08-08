package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "ProfileMetadataProfileOperationMessage",
   propOrder = {"operationName", "message"}
)
public class ProfileMetadataProfileOperationMessage extends DynamicData {
   @XmlElement(
      required = true
   )
   protected String operationName;
   @XmlElement(
      required = true
   )
   protected LocalizableMessage message;

   public String getOperationName() {
      return this.operationName;
   }

   public void setOperationName(String var1) {
      this.operationName = var1;
   }

   public LocalizableMessage getMessage() {
      return this.message;
   }

   public void setMessage(LocalizableMessage var1) {
      this.message = var1;
   }
}
