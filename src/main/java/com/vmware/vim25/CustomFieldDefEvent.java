package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlSeeAlso;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "CustomFieldDefEvent",
   propOrder = {"fieldKey", "name"}
)
@XmlSeeAlso({CustomFieldDefRemovedEvent.class, CustomFieldDefAddedEvent.class, CustomFieldDefRenamedEvent.class})
public class CustomFieldDefEvent extends CustomFieldEvent {
   protected int fieldKey;
   @XmlElement(
      required = true
   )
   protected String name;

   public int getFieldKey() {
      return this.fieldKey;
   }

   public void setFieldKey(int var1) {
      this.fieldKey = var1;
   }

   public String getName() {
      return this.name;
   }

   public void setName(String var1) {
      this.name = var1;
   }
}
