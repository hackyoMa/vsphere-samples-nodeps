package com.vmware.vim25;

import java.util.ArrayList;
import java.util.List;
import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "GuestInfo",
   propOrder = {"toolsStatus", "toolsVersionStatus", "toolsVersionStatus2", "toolsRunningStatus", "toolsVersion", "toolsInstallType", "guestId", "guestFamily", "guestFullName", "hostName", "ipAddress", "net", "ipStack", "disk", "screen", "guestState", "appHeartbeatStatus", "guestKernelCrashed", "appState", "guestOperationsReady", "interactiveGuestOperationsReady", "guestStateChangeSupported", "generationInfo"}
)
public class GuestInfo extends DynamicData {
   protected VirtualMachineToolsStatus toolsStatus;
   protected String toolsVersionStatus;
   protected String toolsVersionStatus2;
   protected String toolsRunningStatus;
   protected String toolsVersion;
   protected String toolsInstallType;
   protected String guestId;
   protected String guestFamily;
   protected String guestFullName;
   protected String hostName;
   protected String ipAddress;
   protected List<GuestNicInfo> net;
   protected List<GuestStackInfo> ipStack;
   protected List<GuestDiskInfo> disk;
   protected GuestScreenInfo screen;
   @XmlElement(
      required = true
   )
   protected String guestState;
   protected String appHeartbeatStatus;
   protected Boolean guestKernelCrashed;
   protected String appState;
   protected Boolean guestOperationsReady;
   protected Boolean interactiveGuestOperationsReady;
   protected Boolean guestStateChangeSupported;
   protected List<GuestInfoNamespaceGenerationInfo> generationInfo;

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

   public String getToolsVersion() {
      return this.toolsVersion;
   }

   public void setToolsVersion(String var1) {
      this.toolsVersion = var1;
   }

   public String getToolsInstallType() {
      return this.toolsInstallType;
   }

   public void setToolsInstallType(String var1) {
      this.toolsInstallType = var1;
   }

   public String getGuestId() {
      return this.guestId;
   }

   public void setGuestId(String var1) {
      this.guestId = var1;
   }

   public String getGuestFamily() {
      return this.guestFamily;
   }

   public void setGuestFamily(String var1) {
      this.guestFamily = var1;
   }

   public String getGuestFullName() {
      return this.guestFullName;
   }

   public void setGuestFullName(String var1) {
      this.guestFullName = var1;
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

   public List<GuestNicInfo> getNet() {
      if (this.net == null) {
         this.net = new ArrayList();
      }

      return this.net;
   }

   public List<GuestStackInfo> getIpStack() {
      if (this.ipStack == null) {
         this.ipStack = new ArrayList();
      }

      return this.ipStack;
   }

   public List<GuestDiskInfo> getDisk() {
      if (this.disk == null) {
         this.disk = new ArrayList();
      }

      return this.disk;
   }

   public GuestScreenInfo getScreen() {
      return this.screen;
   }

   public void setScreen(GuestScreenInfo var1) {
      this.screen = var1;
   }

   public String getGuestState() {
      return this.guestState;
   }

   public void setGuestState(String var1) {
      this.guestState = var1;
   }

   public String getAppHeartbeatStatus() {
      return this.appHeartbeatStatus;
   }

   public void setAppHeartbeatStatus(String var1) {
      this.appHeartbeatStatus = var1;
   }

   public Boolean isGuestKernelCrashed() {
      return this.guestKernelCrashed;
   }

   public void setGuestKernelCrashed(Boolean var1) {
      this.guestKernelCrashed = var1;
   }

   public String getAppState() {
      return this.appState;
   }

   public void setAppState(String var1) {
      this.appState = var1;
   }

   public Boolean isGuestOperationsReady() {
      return this.guestOperationsReady;
   }

   public void setGuestOperationsReady(Boolean var1) {
      this.guestOperationsReady = var1;
   }

   public Boolean isInteractiveGuestOperationsReady() {
      return this.interactiveGuestOperationsReady;
   }

   public void setInteractiveGuestOperationsReady(Boolean var1) {
      this.interactiveGuestOperationsReady = var1;
   }

   public Boolean isGuestStateChangeSupported() {
      return this.guestStateChangeSupported;
   }

   public void setGuestStateChangeSupported(Boolean var1) {
      this.guestStateChangeSupported = var1;
   }

   public List<GuestInfoNamespaceGenerationInfo> getGenerationInfo() {
      if (this.generationInfo == null) {
         this.generationInfo = new ArrayList();
      }

      return this.generationInfo;
   }
}
