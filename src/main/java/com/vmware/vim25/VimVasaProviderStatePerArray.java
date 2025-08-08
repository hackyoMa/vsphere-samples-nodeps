package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "VimVasaProviderStatePerArray",
   propOrder = {"priority", "arrayId", "active"}
)
public class VimVasaProviderStatePerArray extends DynamicData {
   protected int priority;
   @XmlElement(
      required = true
   )
   protected String arrayId;
   protected boolean active;

   public int getPriority() {
      return this.priority;
   }

   public void setPriority(int var1) {
      this.priority = var1;
   }

   public String getArrayId() {
      return this.arrayId;
   }

   public void setArrayId(String var1) {
      this.arrayId = var1;
   }

   public boolean isActive() {
      return this.active;
   }

   public void setActive(boolean var1) {
      this.active = var1;
   }
}
