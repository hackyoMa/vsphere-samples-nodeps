package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "HostDateTimeInfo",
   propOrder = {"timeZone", "ntpConfig"}
)
public class HostDateTimeInfo extends DynamicData {
   @XmlElement(
      required = true
   )
   protected HostDateTimeSystemTimeZone timeZone;
   protected HostNtpConfig ntpConfig;

   public HostDateTimeSystemTimeZone getTimeZone() {
      return this.timeZone;
   }

   public void setTimeZone(HostDateTimeSystemTimeZone var1) {
      this.timeZone = var1;
   }

   public HostNtpConfig getNtpConfig() {
      return this.ntpConfig;
   }

   public void setNtpConfig(HostNtpConfig var1) {
      this.ntpConfig = var1;
   }
}
