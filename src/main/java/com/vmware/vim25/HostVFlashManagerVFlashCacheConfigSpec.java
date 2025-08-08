package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "HostVFlashManagerVFlashCacheConfigSpec",
   propOrder = {"defaultVFlashModule", "swapCacheReservationInGB"}
)
public class HostVFlashManagerVFlashCacheConfigSpec extends DynamicData {
   @XmlElement(
      required = true
   )
   protected String defaultVFlashModule;
   protected long swapCacheReservationInGB;

   public String getDefaultVFlashModule() {
      return this.defaultVFlashModule;
   }

   public void setDefaultVFlashModule(String var1) {
      this.defaultVFlashModule = var1;
   }

   public long getSwapCacheReservationInGB() {
      return this.swapCacheReservationInGB;
   }

   public void setSwapCacheReservationInGB(long var1) {
      this.swapCacheReservationInGB = var1;
   }
}
