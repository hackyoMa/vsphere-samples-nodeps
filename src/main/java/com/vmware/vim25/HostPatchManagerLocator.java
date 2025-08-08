package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "HostPatchManagerLocator",
   propOrder = {"url", "proxy"}
)
public class HostPatchManagerLocator extends DynamicData {
   @XmlElement(
      required = true
   )
   protected String url;
   protected String proxy;

   public String getUrl() {
      return this.url;
   }

   public void setUrl(String var1) {
      this.url = var1;
   }

   public String getProxy() {
      return this.proxy;
   }

   public void setProxy(String var1) {
      this.proxy = var1;
   }
}
