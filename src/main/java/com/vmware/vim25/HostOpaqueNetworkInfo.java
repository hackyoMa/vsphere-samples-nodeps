package com.vmware.vim25;

import java.util.ArrayList;
import java.util.List;
import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "HostOpaqueNetworkInfo",
   propOrder = {"opaqueNetworkId", "opaqueNetworkName", "opaqueNetworkType", "pnicZone", "capability", "extraConfig"}
)
public class HostOpaqueNetworkInfo extends DynamicData {
   @XmlElement(
      required = true
   )
   protected String opaqueNetworkId;
   @XmlElement(
      required = true
   )
   protected String opaqueNetworkName;
   @XmlElement(
      required = true
   )
   protected String opaqueNetworkType;
   protected List<String> pnicZone;
   protected OpaqueNetworkCapability capability;
   protected List<OptionValue> extraConfig;

   public String getOpaqueNetworkId() {
      return this.opaqueNetworkId;
   }

   public void setOpaqueNetworkId(String var1) {
      this.opaqueNetworkId = var1;
   }

   public String getOpaqueNetworkName() {
      return this.opaqueNetworkName;
   }

   public void setOpaqueNetworkName(String var1) {
      this.opaqueNetworkName = var1;
   }

   public String getOpaqueNetworkType() {
      return this.opaqueNetworkType;
   }

   public void setOpaqueNetworkType(String var1) {
      this.opaqueNetworkType = var1;
   }

   public List<String> getPnicZone() {
      if (this.pnicZone == null) {
         this.pnicZone = new ArrayList();
      }

      return this.pnicZone;
   }

   public OpaqueNetworkCapability getCapability() {
      return this.capability;
   }

   public void setCapability(OpaqueNetworkCapability var1) {
      this.capability = var1;
   }

   public List<OptionValue> getExtraConfig() {
      if (this.extraConfig == null) {
         this.extraConfig = new ArrayList();
      }

      return this.extraConfig;
   }
}
