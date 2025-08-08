package com.vmware.vim25;

import java.util.ArrayList;
import java.util.List;
import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlSeeAlso;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "OvfManagerCommonParams",
   propOrder = {"locale", "deploymentOption", "msgBundle", "importOption"}
)
@XmlSeeAlso({OvfParseDescriptorParams.class, OvfCreateImportSpecParams.class, OvfValidateHostParams.class})
public class OvfManagerCommonParams extends DynamicData {
   @XmlElement(
      required = true
   )
   protected String locale;
   @XmlElement(
      required = true
   )
   protected String deploymentOption;
   protected List<KeyValue> msgBundle;
   protected List<String> importOption;

   public String getLocale() {
      return this.locale;
   }

   public void setLocale(String var1) {
      this.locale = var1;
   }

   public String getDeploymentOption() {
      return this.deploymentOption;
   }

   public void setDeploymentOption(String var1) {
      this.deploymentOption = var1;
   }

   public List<KeyValue> getMsgBundle() {
      if (this.msgBundle == null) {
         this.msgBundle = new ArrayList();
      }

      return this.msgBundle;
   }

   public List<String> getImportOption() {
      if (this.importOption == null) {
         this.importOption = new ArrayList();
      }

      return this.importOption;
   }
}
