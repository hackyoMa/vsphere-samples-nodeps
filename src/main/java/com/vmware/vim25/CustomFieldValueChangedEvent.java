package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "CustomFieldValueChangedEvent",
   propOrder = {"entity", "fieldKey", "name", "value", "prevState"}
)
public class CustomFieldValueChangedEvent extends CustomFieldEvent {
   @XmlElement(
      required = true
   )
   protected ManagedEntityEventArgument entity;
   protected int fieldKey;
   @XmlElement(
      required = true
   )
   protected String name;
   @XmlElement(
      required = true
   )
   protected String value;
   protected String prevState;

   public ManagedEntityEventArgument getEntity() {
      return this.entity;
   }

   public void setEntity(ManagedEntityEventArgument var1) {
      this.entity = var1;
   }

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

   public String getValue() {
      return this.value;
   }

   public void setValue(String var1) {
      this.value = var1;
   }

   public String getPrevState() {
      return this.prevState;
   }

   public void setPrevState(String var1) {
      this.prevState = var1;
   }
}
