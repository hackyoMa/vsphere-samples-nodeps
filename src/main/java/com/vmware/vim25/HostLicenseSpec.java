package com.vmware.vim25;

import java.util.ArrayList;
import java.util.List;
import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "HostLicenseSpec",
   propOrder = {"source", "editionKey", "disabledFeatureKey", "enabledFeatureKey"}
)
public class HostLicenseSpec extends DynamicData {
   protected LicenseSource source;
   protected String editionKey;
   protected List<String> disabledFeatureKey;
   protected List<String> enabledFeatureKey;

   public LicenseSource getSource() {
      return this.source;
   }

   public void setSource(LicenseSource var1) {
      this.source = var1;
   }

   public String getEditionKey() {
      return this.editionKey;
   }

   public void setEditionKey(String var1) {
      this.editionKey = var1;
   }

   public List<String> getDisabledFeatureKey() {
      if (this.disabledFeatureKey == null) {
         this.disabledFeatureKey = new ArrayList();
      }

      return this.disabledFeatureKey;
   }

   public List<String> getEnabledFeatureKey() {
      if (this.enabledFeatureKey == null) {
         this.enabledFeatureKey = new ArrayList();
      }

      return this.enabledFeatureKey;
   }
}
