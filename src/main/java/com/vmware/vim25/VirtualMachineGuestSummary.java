package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "VirtualMachineGuestSummary",
   propOrder = {"guestId", "guestFullName", "toolsStatus", "toolsVersionStatus", "toolsVersionStatus2", "toolsRunningStatus", "hostName", "ipAddress"}
)
public class VirtualMachineGuestSummary extends DynamicData {
   protected String guestId;
   protected String guestFullName;
   protected VirtualMachineToolsStatus toolsStatus;
   protected String toolsVersionStatus;
   protected String toolsVersionStatus2;
   protected String toolsRunningStatus;
   protected String hostName;
   protected String ipAddress;

   public String getGuestId() {
      return this.guestId;
   }

   public void setGuestId(String var1) {
      this.guestId = var1;
   }

   public String getGuestFullName() {
      return this.guestFullName;
   }

   public void setGuestFullName(String var1) {
      this.guestFullName = var1;
   }

   public VirtualMachineToolsStatus getToolsStatus() {
      return this.toolsStatus;
   }

   public void setToolsStatus(VirtualMachineToolsStatus var1) {
      this.toolsStatus = var1;
   }

   public String getToolsVersionStatus() {
      return this.toolsVersionStatus;
   }

   public void setToolsVersionStatus(String var1) {
      this.toolsVersionStatus = var1;
   }

   public String getToolsVersionStatus2() {
      return this.toolsVersionStatus2;
   }

   public void setToolsVersionStatus2(String var1) {
      this.toolsVersionStatus2 = var1;
   }

   public String getToolsRunningStatus() {
      return this.toolsRunningStatus;
   }

   public void setToolsRunningStatus(String var1) {
      this.toolsRunningStatus = var1;
   }

   public String getHostName() {
      return this.hostName;
   }

   public void setHostName(String var1) {
      this.hostName = var1;
   }

   public String getIpAddress() {
      return this.ipAddress;
   }

   public void setIpAddress(String var1) {
      this.ipAddress = var1;
   }
}
