package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "OpaqueNetworkCapability",
   propOrder = {"networkReservationSupported"}
)
public class OpaqueNetworkCapability extends DynamicData {
   protected boolean networkReservationSupported;

   public boolean isNetworkReservationSupported() {
      return this.networkReservationSupported;
   }

   public void setNetworkReservationSupported(boolean var1) {
      this.networkReservationSupported = var1;
   }
}
