package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "GuestInfoNamespaceGenerationInfo",
   propOrder = {"key", "generationNo"}
)
public class GuestInfoNamespaceGenerationInfo extends DynamicData {
   @XmlElement(
      required = true
   )
   protected String key;
   protected int generationNo;

   public String getKey() {
      return this.key;
   }

   public void setKey(String var1) {
      this.key = var1;
   }

   public int getGenerationNo() {
      return this.generationNo;
   }

   public void setGenerationNo(int var1) {
      this.generationNo = var1;
   }
}
