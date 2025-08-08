package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "QuestionPending",
   propOrder = {"text"}
)
public class QuestionPending extends InvalidState {
   @XmlElement(
      required = true
   )
   protected String text;

   public String getText() {
      return this.text;
   }

   public void setText(String var1) {
      this.text = var1;
   }
}
