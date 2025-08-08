package com.vmware.vim25;

import java.util.ArrayList;
import java.util.List;
import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "HostPlugStoreTopologyDevice",
   propOrder = {"key", "lun", "path"}
)
public class HostPlugStoreTopologyDevice extends DynamicData {
   @XmlElement(
      required = true
   )
   protected String key;
   @XmlElement(
      required = true
   )
   protected String lun;
   protected List<String> path;

   public String getKey() {
      return this.key;
   }

   public void setKey(String var1) {
      this.key = var1;
   }

   public String getLun() {
      return this.lun;
   }

   public void setLun(String var1) {
      this.lun = var1;
   }

   public List<String> getPath() {
      if (this.path == null) {
         this.path = new ArrayList();
      }

      return this.path;
   }
}
