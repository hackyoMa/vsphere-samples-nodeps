package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "HostSnmpSystemAgentLimits",
   propOrder = {"maxReadOnlyCommunities", "maxTrapDestinations", "maxCommunityLength", "maxBufferSize", "capability"}
)
public class HostSnmpSystemAgentLimits extends DynamicData {
   protected int maxReadOnlyCommunities;
   protected int maxTrapDestinations;
   protected int maxCommunityLength;
   protected int maxBufferSize;
   protected HostSnmpAgentCapability capability;

   public int getMaxReadOnlyCommunities() {
      return this.maxReadOnlyCommunities;
   }

   public void setMaxReadOnlyCommunities(int var1) {
      this.maxReadOnlyCommunities = var1;
   }

   public int getMaxTrapDestinations() {
      return this.maxTrapDestinations;
   }

   public void setMaxTrapDestinations(int var1) {
      this.maxTrapDestinations = var1;
   }

   public int getMaxCommunityLength() {
      return this.maxCommunityLength;
   }

   public void setMaxCommunityLength(int var1) {
      this.maxCommunityLength = var1;
   }

   public int getMaxBufferSize() {
      return this.maxBufferSize;
   }

   public void setMaxBufferSize(int var1) {
      this.maxBufferSize = var1;
   }

   public HostSnmpAgentCapability getCapability() {
      return this.capability;
   }

   public void setCapability(HostSnmpAgentCapability var1) {
      this.capability = var1;
   }
}
