package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "CustomizationGuiUnattended",
   propOrder = {"password", "timeZone", "autoLogon", "autoLogonCount"}
)
public class CustomizationGuiUnattended extends DynamicData {
   protected CustomizationPassword password;
   protected int timeZone;
   protected boolean autoLogon;
   protected int autoLogonCount;

   public CustomizationPassword getPassword() {
      return this.password;
   }

   public void setPassword(CustomizationPassword var1) {
      this.password = var1;
   }

   public int getTimeZone() {
      return this.timeZone;
   }

   public void setTimeZone(int var1) {
      this.timeZone = var1;
   }

   public boolean isAutoLogon() {
      return this.autoLogon;
   }

   public void setAutoLogon(boolean var1) {
      this.autoLogon = var1;
   }

   public int getAutoLogonCount() {
      return this.autoLogonCount;
   }

   public void setAutoLogonCount(int var1) {
      this.autoLogonCount = var1;
   }
}
