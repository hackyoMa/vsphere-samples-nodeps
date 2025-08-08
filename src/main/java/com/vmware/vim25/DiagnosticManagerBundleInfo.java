package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "DiagnosticManagerBundleInfo",
   propOrder = {"system", "url"}
)
public class DiagnosticManagerBundleInfo extends DynamicData {
   protected ManagedObjectReference system;
   @XmlElement(
      required = true
   )
   protected String url;

   public ManagedObjectReference getSystem() {
      return this.system;
   }

   public void setSystem(ManagedObjectReference var1) {
      this.system = var1;
   }

   public String getUrl() {
      return this.url;
   }

   public void setUrl(String var1) {
      this.url = var1;
   }
}
