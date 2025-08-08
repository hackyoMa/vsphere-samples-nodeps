package com.vmware.vim25;

import java.util.ArrayList;
import java.util.List;
import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "HostPortGroupPort",
   propOrder = {"key", "mac", "type"}
)
public class HostPortGroupPort extends DynamicData {
   protected String key;
   protected List<String> mac;
   @XmlElement(
      required = true
   )
   protected String type;

   public String getKey() {
      return this.key;
   }

   public void setKey(String var1) {
      this.key = var1;
   }

   public List<String> getMac() {
      if (this.mac == null) {
         this.mac = new ArrayList();
      }

      return this.mac;
   }

   public String getType() {
      return this.type;
   }

   public void setType(String var1) {
      this.type = var1;
   }
}
