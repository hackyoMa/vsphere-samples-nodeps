package com.vmware.vim25;

import java.util.ArrayList;
import java.util.List;
import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "HostInternetScsiHbaStaticTarget",
   propOrder = {"address", "port", "iScsiName", "discoveryMethod", "authenticationProperties", "digestProperties", "supportedAdvancedOptions", "advancedOptions", "parent"}
)
public class HostInternetScsiHbaStaticTarget extends DynamicData {
   @XmlElement(
      required = true
   )
   protected String address;
   protected Integer port;
   @XmlElement(
      required = true
   )
   protected String iScsiName;
   protected String discoveryMethod;
   protected HostInternetScsiHbaAuthenticationProperties authenticationProperties;
   protected HostInternetScsiHbaDigestProperties digestProperties;
   protected List<OptionDef> supportedAdvancedOptions;
   protected List<HostInternetScsiHbaParamValue> advancedOptions;
   protected String parent;

   public String getAddress() {
      return this.address;
   }

   public void setAddress(String var1) {
      this.address = var1;
   }

   public Integer getPort() {
      return this.port;
   }

   public void setPort(Integer var1) {
      this.port = var1;
   }

   public String getIScsiName() {
      return this.iScsiName;
   }

   public void setIScsiName(String var1) {
      this.iScsiName = var1;
   }

   public String getDiscoveryMethod() {
      return this.discoveryMethod;
   }

   public void setDiscoveryMethod(String var1) {
      this.discoveryMethod = var1;
   }

   public HostInternetScsiHbaAuthenticationProperties getAuthenticationProperties() {
      return this.authenticationProperties;
   }

   public void setAuthenticationProperties(HostInternetScsiHbaAuthenticationProperties var1) {
      this.authenticationProperties = var1;
   }

   public HostInternetScsiHbaDigestProperties getDigestProperties() {
      return this.digestProperties;
   }

   public void setDigestProperties(HostInternetScsiHbaDigestProperties var1) {
      this.digestProperties = var1;
   }

   public List<OptionDef> getSupportedAdvancedOptions() {
      if (this.supportedAdvancedOptions == null) {
         this.supportedAdvancedOptions = new ArrayList();
      }

      return this.supportedAdvancedOptions;
   }

   public List<HostInternetScsiHbaParamValue> getAdvancedOptions() {
      if (this.advancedOptions == null) {
         this.advancedOptions = new ArrayList();
      }

      return this.advancedOptions;
   }

   public String getParent() {
      return this.parent;
   }

   public void setParent(String var1) {
      this.parent = var1;
   }
}
