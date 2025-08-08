package com.vmware.vsphereautomation.lookup;

import java.util.ArrayList;
import java.util.List;
import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlSeeAlso;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "LookupServiceRegistrationMutableServiceInfo",
   propOrder = {"serviceVersion", "vendorNameResourceKey", "vendorNameDefault", "vendorProductInfoResourceKey", "vendorProductInfoDefault", "serviceEndpoints", "serviceAttributes", "serviceNameResourceKey", "serviceNameDefault", "serviceDescriptionResourceKey", "serviceDescriptionDefault"}
)
@XmlSeeAlso({LookupServiceRegistrationSetSpec.class, LookupServiceRegistrationCommonServiceInfo.class})
public class LookupServiceRegistrationMutableServiceInfo extends DynamicData {
   @XmlElement(
      required = true
   )
   protected String serviceVersion;
   protected String vendorNameResourceKey;
   protected String vendorNameDefault;
   protected String vendorProductInfoResourceKey;
   protected String vendorProductInfoDefault;
   protected List<LookupServiceRegistrationEndpoint> serviceEndpoints;
   protected List<LookupServiceRegistrationAttribute> serviceAttributes;
   protected String serviceNameResourceKey;
   protected String serviceNameDefault;
   protected String serviceDescriptionResourceKey;
   protected String serviceDescriptionDefault;

   public String getServiceVersion() {
      return this.serviceVersion;
   }

   public void setServiceVersion(String var1) {
      this.serviceVersion = var1;
   }

   public String getVendorNameResourceKey() {
      return this.vendorNameResourceKey;
   }

   public void setVendorNameResourceKey(String var1) {
      this.vendorNameResourceKey = var1;
   }

   public String getVendorNameDefault() {
      return this.vendorNameDefault;
   }

   public void setVendorNameDefault(String var1) {
      this.vendorNameDefault = var1;
   }

   public String getVendorProductInfoResourceKey() {
      return this.vendorProductInfoResourceKey;
   }

   public void setVendorProductInfoResourceKey(String var1) {
      this.vendorProductInfoResourceKey = var1;
   }

   public String getVendorProductInfoDefault() {
      return this.vendorProductInfoDefault;
   }

   public void setVendorProductInfoDefault(String var1) {
      this.vendorProductInfoDefault = var1;
   }

   public List<LookupServiceRegistrationEndpoint> getServiceEndpoints() {
      if (this.serviceEndpoints == null) {
         this.serviceEndpoints = new ArrayList();
      }

      return this.serviceEndpoints;
   }

   public List<LookupServiceRegistrationAttribute> getServiceAttributes() {
      if (this.serviceAttributes == null) {
         this.serviceAttributes = new ArrayList();
      }

      return this.serviceAttributes;
   }

   public String getServiceNameResourceKey() {
      return this.serviceNameResourceKey;
   }

   public void setServiceNameResourceKey(String var1) {
      this.serviceNameResourceKey = var1;
   }

   public String getServiceNameDefault() {
      return this.serviceNameDefault;
   }

   public void setServiceNameDefault(String var1) {
      this.serviceNameDefault = var1;
   }

   public String getServiceDescriptionResourceKey() {
      return this.serviceDescriptionResourceKey;
   }

   public void setServiceDescriptionResourceKey(String var1) {
      this.serviceDescriptionResourceKey = var1;
   }

   public String getServiceDescriptionDefault() {
      return this.serviceDescriptionDefault;
   }

   public void setServiceDescriptionDefault(String var1) {
      this.serviceDescriptionDefault = var1;
   }
}
