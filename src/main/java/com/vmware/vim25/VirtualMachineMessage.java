package com.vmware.vim25;

import java.util.ArrayList;
import java.util.List;
import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "VirtualMachineMessage",
   propOrder = {"id", "argument", "text"}
)
public class VirtualMachineMessage extends DynamicData {
   @XmlElement(
      required = true
   )
   protected String id;
   protected List<Object> argument;
   protected String text;

   public String getId() {
      return this.id;
   }

   public void setId(String var1) {
      this.id = var1;
   }

   public List<Object> getArgument() {
      if (this.argument == null) {
         this.argument = new ArrayList();
      }

      return this.argument;
   }

   public String getText() {
      return this.text;
   }

   public void setText(String var1) {
      this.text = var1;
   }
}
