package com.vmware.vim25;

import java.util.ArrayList;
import java.util.List;
import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "PropertySpec",
   propOrder = {"type", "all", "pathSet"}
)
public class PropertySpec extends DynamicData {
   @XmlElement(
      required = true
   )
   protected String type;
   protected Boolean all;
   protected List<String> pathSet;

   public String getType() {
      return this.type;
   }

   public void setType(String var1) {
      this.type = var1;
   }

   public Boolean isAll() {
      return this.all;
   }

   public void setAll(Boolean var1) {
      this.all = var1;
   }

   public List<String> getPathSet() {
      if (this.pathSet == null) {
         this.pathSet = new ArrayList();
      }

      return this.pathSet;
   }
}
