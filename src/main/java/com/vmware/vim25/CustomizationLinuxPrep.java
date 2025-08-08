package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "CustomizationLinuxPrep",
   propOrder = {"hostName", "domain", "timeZone", "hwClockUTC"}
)
public class CustomizationLinuxPrep extends CustomizationIdentitySettings {
   @XmlElement(
      required = true
   )
   protected CustomizationName hostName;
   @XmlElement(
      required = true
   )
   protected String domain;
   protected String timeZone;
   protected Boolean hwClockUTC;

   public CustomizationName getHostName() {
      return this.hostName;
   }

   public void setHostName(CustomizationName var1) {
      this.hostName = var1;
   }

   public String getDomain() {
      return this.domain;
   }

   public void setDomain(String var1) {
      this.domain = var1;
   }

   public String getTimeZone() {
      return this.timeZone;
   }

   public void setTimeZone(String var1) {
      this.timeZone = var1;
   }

   public Boolean isHwClockUTC() {
      return this.hwClockUTC;
   }

   public void setHwClockUTC(Boolean var1) {
      this.hwClockUTC = var1;
   }
}
