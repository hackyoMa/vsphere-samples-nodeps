package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "MismatchedBundle",
   propOrder = {"bundleUuid", "hostUuid", "bundleBuildNumber", "hostBuildNumber"}
)
public class MismatchedBundle extends VimFault {
   @XmlElement(
      required = true
   )
   protected String bundleUuid;
   @XmlElement(
      required = true
   )
   protected String hostUuid;
   protected int bundleBuildNumber;
   protected int hostBuildNumber;

   public String getBundleUuid() {
      return this.bundleUuid;
   }

   public void setBundleUuid(String var1) {
      this.bundleUuid = var1;
   }

   public String getHostUuid() {
      return this.hostUuid;
   }

   public void setHostUuid(String var1) {
      this.hostUuid = var1;
   }

   public int getBundleBuildNumber() {
      return this.bundleBuildNumber;
   }

   public void setBundleBuildNumber(int var1) {
      this.bundleBuildNumber = var1;
   }

   public int getHostBuildNumber() {
      return this.hostBuildNumber;
   }

   public void setHostBuildNumber(int var1) {
      this.hostBuildNumber = var1;
   }
}
