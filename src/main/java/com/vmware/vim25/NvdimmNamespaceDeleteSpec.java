package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "NvdimmNamespaceDeleteSpec",
   propOrder = {"uuid"}
)
public class NvdimmNamespaceDeleteSpec extends DynamicData {
   @XmlElement(
      required = true
   )
   protected String uuid;

   public String getUuid() {
      return this.uuid;
   }

   public void setUuid(String var1) {
      this.uuid = var1;
   }
}
