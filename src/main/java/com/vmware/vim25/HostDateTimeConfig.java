package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "HostDateTimeConfig",
   propOrder = {"timeZone", "ntpConfig"}
)
public class HostDateTimeConfig extends DynamicData {
   protected String timeZone;
   protected HostNtpConfig ntpConfig;

   public String getTimeZone() {
      return this.timeZone;
   }

   public void setTimeZone(String var1) {
      this.timeZone = var1;
   }

   public HostNtpConfig getNtpConfig() {
      return this.ntpConfig;
   }

   public void setNtpConfig(HostNtpConfig var1) {
      this.ntpConfig = var1;
   }
}
