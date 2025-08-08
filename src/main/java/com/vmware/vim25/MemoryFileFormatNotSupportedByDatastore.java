package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "MemoryFileFormatNotSupportedByDatastore",
   propOrder = {"datastoreName", "type"}
)
public class MemoryFileFormatNotSupportedByDatastore extends UnsupportedDatastore {
   @XmlElement(
      required = true
   )
   protected String datastoreName;
   @XmlElement(
      required = true
   )
   protected String type;

   public String getDatastoreName() {
      return this.datastoreName;
   }

   public void setDatastoreName(String var1) {
      this.datastoreName = var1;
   }

   public String getType() {
      return this.type;
   }

   public void setType(String var1) {
      this.type = var1;
   }
}
