package com.vmware.vim25;

import java.util.ArrayList;
import java.util.List;
import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "VirtualMachineQuestionInfo",
   propOrder = {"id", "text", "choice", "message"}
)
public class VirtualMachineQuestionInfo extends DynamicData {
   @XmlElement(
      required = true
   )
   protected String id;
   @XmlElement(
      required = true
   )
   protected String text;
   @XmlElement(
      required = true
   )
   protected ChoiceOption choice;
   protected List<VirtualMachineMessage> message;

   public String getId() {
      return this.id;
   }

   public void setId(String var1) {
      this.id = var1;
   }

   public String getText() {
      return this.text;
   }

   public void setText(String var1) {
      this.text = var1;
   }

   public ChoiceOption getChoice() {
      return this.choice;
   }

   public void setChoice(ChoiceOption var1) {
      this.choice = var1;
   }

   public List<VirtualMachineMessage> getMessage() {
      if (this.message == null) {
         this.message = new ArrayList();
      }

      return this.message;
   }
}
