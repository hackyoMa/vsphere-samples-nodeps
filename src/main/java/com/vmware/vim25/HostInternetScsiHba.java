package com.vmware.vim25;

import java.util.ArrayList;
import java.util.List;
import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "HostInternetScsiHba",
   propOrder = {"isSoftwareBased", "canBeDisabled", "networkBindingSupport", "discoveryCapabilities", "discoveryProperties", "authenticationCapabilities", "authenticationProperties", "digestCapabilities", "digestProperties", "ipCapabilities", "ipProperties", "supportedAdvancedOptions", "advancedOptions", "iScsiName", "iScsiAlias", "configuredSendTarget", "configuredStaticTarget", "maxSpeedMb", "currentSpeedMb"}
)
public class HostInternetScsiHba extends HostHostBusAdapter {
   protected boolean isSoftwareBased;
   protected Boolean canBeDisabled;
   protected HostInternetScsiHbaNetworkBindingSupportType networkBindingSupport;
   @XmlElement(
      required = true
   )
   protected HostInternetScsiHbaDiscoveryCapabilities discoveryCapabilities;
   @XmlElement(
      required = true
   )
   protected HostInternetScsiHbaDiscoveryProperties discoveryProperties;
   @XmlElement(
      required = true
   )
   protected HostInternetScsiHbaAuthenticationCapabilities authenticationCapabilities;
   @XmlElement(
      required = true
   )
   protected HostInternetScsiHbaAuthenticationProperties authenticationProperties;
   protected HostInternetScsiHbaDigestCapabilities digestCapabilities;
   protected HostInternetScsiHbaDigestProperties digestProperties;
   @XmlElement(
      required = true
   )
   protected HostInternetScsiHbaIPCapabilities ipCapabilities;
   @XmlElement(
      required = true
   )
   protected HostInternetScsiHbaIPProperties ipProperties;
   protected List<OptionDef> supportedAdvancedOptions;
   protected List<HostInternetScsiHbaParamValue> advancedOptions;
   @XmlElement(
      required = true
   )
   protected String iScsiName;
   protected String iScsiAlias;
   protected List<HostInternetScsiHbaSendTarget> configuredSendTarget;
   protected List<HostInternetScsiHbaStaticTarget> configuredStaticTarget;
   protected Integer maxSpeedMb;
   protected Integer currentSpeedMb;

   public boolean isIsSoftwareBased() {
      return this.isSoftwareBased;
   }

   public void setIsSoftwareBased(boolean var1) {
      this.isSoftwareBased = var1;
   }

   public Boolean isCanBeDisabled() {
      return this.canBeDisabled;
   }

   public void setCanBeDisabled(Boolean var1) {
      this.canBeDisabled = var1;
   }

   public HostInternetScsiHbaNetworkBindingSupportType getNetworkBindingSupport() {
      return this.networkBindingSupport;
   }

   public void setNetworkBindingSupport(HostInternetScsiHbaNetworkBindingSupportType var1) {
      this.networkBindingSupport = var1;
   }

   public HostInternetScsiHbaDiscoveryCapabilities getDiscoveryCapabilities() {
      return this.discoveryCapabilities;
   }

   public void setDiscoveryCapabilities(HostInternetScsiHbaDiscoveryCapabilities var1) {
      this.discoveryCapabilities = var1;
   }

   public HostInternetScsiHbaDiscoveryProperties getDiscoveryProperties() {
      return this.discoveryProperties;
   }

   public void setDiscoveryProperties(HostInternetScsiHbaDiscoveryProperties var1) {
      this.discoveryProperties = var1;
   }

   public HostInternetScsiHbaAuthenticationCapabilities getAuthenticationCapabilities() {
      return this.authenticationCapabilities;
   }

   public void setAuthenticationCapabilities(HostInternetScsiHbaAuthenticationCapabilities var1) {
      this.authenticationCapabilities = var1;
   }

   public HostInternetScsiHbaAuthenticationProperties getAuthenticationProperties() {
      return this.authenticationProperties;
   }

   public void setAuthenticationProperties(HostInternetScsiHbaAuthenticationProperties var1) {
      this.authenticationProperties = var1;
   }

   public HostInternetScsiHbaDigestCapabilities getDigestCapabilities() {
      return this.digestCapabilities;
   }

   public void setDigestCapabilities(HostInternetScsiHbaDigestCapabilities var1) {
      this.digestCapabilities = var1;
   }

   public HostInternetScsiHbaDigestProperties getDigestProperties() {
      return this.digestProperties;
   }

   public void setDigestProperties(HostInternetScsiHbaDigestProperties var1) {
      this.digestProperties = var1;
   }

   public HostInternetScsiHbaIPCapabilities getIpCapabilities() {
      return this.ipCapabilities;
   }

   public void setIpCapabilities(HostInternetScsiHbaIPCapabilities var1) {
      this.ipCapabilities = var1;
   }

   public HostInternetScsiHbaIPProperties getIpProperties() {
      return this.ipProperties;
   }

   public void setIpProperties(HostInternetScsiHbaIPProperties var1) {
      this.ipProperties = var1;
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

   public String getIScsiName() {
      return this.iScsiName;
   }

   public void setIScsiName(String var1) {
      this.iScsiName = var1;
   }

   public String getIScsiAlias() {
      return this.iScsiAlias;
   }

   public void setIScsiAlias(String var1) {
      this.iScsiAlias = var1;
   }

   public List<HostInternetScsiHbaSendTarget> getConfiguredSendTarget() {
      if (this.configuredSendTarget == null) {
         this.configuredSendTarget = new ArrayList();
      }

      return this.configuredSendTarget;
   }

   public List<HostInternetScsiHbaStaticTarget> getConfiguredStaticTarget() {
      if (this.configuredStaticTarget == null) {
         this.configuredStaticTarget = new ArrayList();
      }

      return this.configuredStaticTarget;
   }

   public Integer getMaxSpeedMb() {
      return this.maxSpeedMb;
   }

   public void setMaxSpeedMb(Integer var1) {
      this.maxSpeedMb = var1;
   }

   public Integer getCurrentSpeedMb() {
      return this.currentSpeedMb;
   }

   public void setCurrentSpeedMb(Integer var1) {
      this.currentSpeedMb = var1;
   }
}
