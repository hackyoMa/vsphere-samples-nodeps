package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "RetrieveOptions",
   propOrder = {"maxObjects"}
)
public class RetrieveOptions extends DynamicData {
   protected Integer maxObjects;

   public Integer getMaxObjects() {
      return this.maxObjects;
   }

   public void setMaxObjects(Integer var1) {
      this.maxObjects = var1;
   }
}
