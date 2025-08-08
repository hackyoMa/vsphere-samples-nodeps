package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "LocalDatastoreInfo",
   propOrder = {"path"}
)
public class LocalDatastoreInfo extends DatastoreInfo {
   protected String path;

   public String getPath() {
      return this.path;
   }

   public void setPath(String var1) {
      this.path = var1;
   }
}
