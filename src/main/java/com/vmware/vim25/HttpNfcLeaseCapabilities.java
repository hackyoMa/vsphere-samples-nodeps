package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "HttpNfcLeaseCapabilities",
   propOrder = {"pullModeSupported", "corsSupported"}
)
public class HttpNfcLeaseCapabilities extends DynamicData {
   protected boolean pullModeSupported;
   protected boolean corsSupported;

   public boolean isPullModeSupported() {
      return this.pullModeSupported;
   }

   public void setPullModeSupported(boolean var1) {
      this.pullModeSupported = var1;
   }

   public boolean isCorsSupported() {
      return this.corsSupported;
   }

   public void setCorsSupported(boolean var1) {
      this.corsSupported = var1;
   }
}
