package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "AnswerVMRequestType",
   propOrder = {"_this", "questionId", "answerChoice"}
)
public class AnswerVMRequestType {
   @XmlElement(
      required = true
   )
   protected ManagedObjectReference _this;
   @XmlElement(
      required = true
   )
   protected String questionId;
   @XmlElement(
      required = true
   )
   protected String answerChoice;

   public ManagedObjectReference getThis() {
      return this._this;
   }

   public void setThis(ManagedObjectReference var1) {
      this._this = var1;
   }

   public String getQuestionId() {
      return this.questionId;
   }

   public void setQuestionId(String var1) {
      this.questionId = var1;
   }

   public String getAnswerChoice() {
      return this.answerChoice;
   }

   public void setAnswerChoice(String var1) {
      this.answerChoice = var1;
   }
}
