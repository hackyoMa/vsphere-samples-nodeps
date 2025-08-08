package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "NamespaceFull",
   propOrder = {"name", "currentMaxSize", "requiredSize"}
)
public class NamespaceFull extends VimFault {
   @XmlElement(
      required = true
   )
   protected String name;
   protected long currentMaxSize;
   protected Long requiredSize;

   public String getName() {
      return this.name;
   }

   public void setName(String var1) {
      this.name = var1;
   }

   public long getCurrentMaxSize() {
      return this.currentMaxSize;
   }

   public void setCurrentMaxSize(long var1) {
      this.currentMaxSize = var1;
   }

   public Long getRequiredSize() {
      return this.requiredSize;
   }

   public void setRequiredSize(Long var1) {
      this.requiredSize = var1;
   }
}
