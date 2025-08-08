package com.vmware.vim25;

import java.util.ArrayList;
import java.util.List;
import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "ExtensionResourceInfo",
   propOrder = {"locale", "module", "data"}
)
public class ExtensionResourceInfo extends DynamicData {
   @XmlElement(
      required = true
   )
   protected String locale;
   @XmlElement(
      required = true
   )
   protected String module;
   @XmlElement(
      required = true
   )
   protected List<KeyValue> data;

   public String getLocale() {
      return this.locale;
   }

   public void setLocale(String var1) {
      this.locale = var1;
   }

   public String getModule() {
      return this.module;
   }

   public void setModule(String var1) {
      this.module = var1;
   }

   public List<KeyValue> getData() {
      if (this.data == null) {
         this.data = new ArrayList();
      }

      return this.data;
   }
}
