package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "ServiceConsoleReservationInfo",
   propOrder = {"serviceConsoleReservedCfg", "serviceConsoleReserved", "unreserved"}
)
public class ServiceConsoleReservationInfo extends DynamicData {
   protected long serviceConsoleReservedCfg;
   protected long serviceConsoleReserved;
   protected long unreserved;

   public long getServiceConsoleReservedCfg() {
      return this.serviceConsoleReservedCfg;
   }

   public void setServiceConsoleReservedCfg(long var1) {
      this.serviceConsoleReservedCfg = var1;
   }

   public long getServiceConsoleReserved() {
      return this.serviceConsoleReserved;
   }

   public void setServiceConsoleReserved(long var1) {
      this.serviceConsoleReserved = var1;
   }

   public long getUnreserved() {
      return this.unreserved;
   }

   public void setUnreserved(long var1) {
      this.unreserved = var1;
   }
}
