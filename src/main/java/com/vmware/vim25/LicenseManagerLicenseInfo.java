package com.vmware.vim25;

import java.util.ArrayList;
import java.util.List;
import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "LicenseManagerLicenseInfo",
   propOrder = {"licenseKey", "editionKey", "name", "total", "used", "costUnit", "properties", "labels"}
)
public class LicenseManagerLicenseInfo extends DynamicData {
   @XmlElement(
      required = true
   )
   protected String licenseKey;
   @XmlElement(
      required = true
   )
   protected String editionKey;
   @XmlElement(
      required = true
   )
   protected String name;
   protected int total;
   protected Integer used;
   @XmlElement(
      required = true
   )
   protected String costUnit;
   protected List<KeyAnyValue> properties;
   protected List<KeyValue> labels;

   public String getLicenseKey() {
      return this.licenseKey;
   }

   public void setLicenseKey(String var1) {
      this.licenseKey = var1;
   }

   public String getEditionKey() {
      return this.editionKey;
   }

   public void setEditionKey(String var1) {
      this.editionKey = var1;
   }

   public String getName() {
      return this.name;
   }

   public void setName(String var1) {
      this.name = var1;
   }

   public int getTotal() {
      return this.total;
   }

   public void setTotal(int var1) {
      this.total = var1;
   }

   public Integer getUsed() {
      return this.used;
   }

   public void setUsed(Integer var1) {
      this.used = var1;
   }

   public String getCostUnit() {
      return this.costUnit;
   }

   public void setCostUnit(String var1) {
      this.costUnit = var1;
   }

   public List<KeyAnyValue> getProperties() {
      if (this.properties == null) {
         this.properties = new ArrayList();
      }

      return this.properties;
   }

   public List<KeyValue> getLabels() {
      if (this.labels == null) {
         this.labels = new ArrayList();
      }

      return this.labels;
   }
}
