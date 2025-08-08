package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "AnswerFileUpdateFailure",
   propOrder = {"userInputPath", "errMsg"}
)
public class AnswerFileUpdateFailure extends DynamicData {
   @XmlElement(
      required = true
   )
   protected ProfilePropertyPath userInputPath;
   @XmlElement(
      required = true
   )
   protected LocalizableMessage errMsg;

   public ProfilePropertyPath getUserInputPath() {
      return this.userInputPath;
   }

   public void setUserInputPath(ProfilePropertyPath var1) {
      this.userInputPath = var1;
   }

   public LocalizableMessage getErrMsg() {
      return this.errMsg;
   }

   public void setErrMsg(LocalizableMessage var1) {
      this.errMsg = var1;
   }
}
