package com.vmware.vim25;

import java.util.ArrayList;
import java.util.List;
import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "HostPnicNetworkResourceInfo",
   propOrder = {"pnicDevice", "availableBandwidthForVMTraffic", "unusedBandwidthForVMTraffic", "placedVirtualNics"}
)
public class HostPnicNetworkResourceInfo extends DynamicData {
   @XmlElement(
      required = true
   )
   protected String pnicDevice;
   protected Long availableBandwidthForVMTraffic;
   protected Long unusedBandwidthForVMTraffic;
   protected List<HostPlacedVirtualNicIdentifier> placedVirtualNics;

   public String getPnicDevice() {
      return this.pnicDevice;
   }

   public void setPnicDevice(String var1) {
      this.pnicDevice = var1;
   }

   public Long getAvailableBandwidthForVMTraffic() {
      return this.availableBandwidthForVMTraffic;
   }

   public void setAvailableBandwidthForVMTraffic(Long var1) {
      this.availableBandwidthForVMTraffic = var1;
   }

   public Long getUnusedBandwidthForVMTraffic() {
      return this.unusedBandwidthForVMTraffic;
   }

   public void setUnusedBandwidthForVMTraffic(Long var1) {
      this.unusedBandwidthForVMTraffic = var1;
   }

   public List<HostPlacedVirtualNicIdentifier> getPlacedVirtualNics() {
      if (this.placedVirtualNics == null) {
         this.placedVirtualNics = new ArrayList();
      }

      return this.placedVirtualNics;
   }
}
