package com.vmware.vim25;

import java.util.ArrayList;
import java.util.List;
import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlSeeAlso;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "ApplyProfile",
   propOrder = {"enabled", "policy", "profileTypeName", "profileVersion", "property", "favorite", "toBeMerged", "toReplaceWith", "toBeDeleted", "copyEnableStatus", "hidden"}
)
@XmlSeeAlso({DvsProfile.class, FirewallProfile.class, NasStorageProfile.class, NetworkProfile.class, StorageProfile.class, NsxHostVNicProfile.class, PnicUplinkProfile.class, AuthenticationProfile.class, DateTimeProfile.class, PermissionProfile.class, IpAddressProfile.class, ActiveDirectoryProfile.class, NumPortsProfile.class, LinkProfile.class, NetworkPolicyProfile.class, VirtualSwitchProfile.class, OptionProfile.class, StaticRouteProfile.class, HostMemoryProfile.class, NetStackInstanceProfile.class, ServiceProfile.class, ProfileApplyProfileElement.class, VirtualSwitchSelectionProfile.class, UserProfile.class, VlanProfile.class, PhysicalNicProfile.class, FirewallProfileRulesetProfile.class, SecurityProfile.class, UserGroupProfile.class, PortGroupProfile.class, HostApplyProfile.class, DvsVNicProfile.class, IpRouteProfile.class, NetworkProfileDnsConfigProfile.class})
public class ApplyProfile extends DynamicData {
   protected boolean enabled;
   protected List<ProfilePolicy> policy;
   protected String profileTypeName;
   protected String profileVersion;
   protected List<ProfileApplyProfileProperty> property;
   protected Boolean favorite;
   protected Boolean toBeMerged;
   protected Boolean toReplaceWith;
   protected Boolean toBeDeleted;
   protected Boolean copyEnableStatus;
   protected Boolean hidden;

   public boolean isEnabled() {
      return this.enabled;
   }

   public void setEnabled(boolean var1) {
      this.enabled = var1;
   }

   public List<ProfilePolicy> getPolicy() {
      if (this.policy == null) {
         this.policy = new ArrayList();
      }

      return this.policy;
   }

   public String getProfileTypeName() {
      return this.profileTypeName;
   }

   public void setProfileTypeName(String var1) {
      this.profileTypeName = var1;
   }

   public String getProfileVersion() {
      return this.profileVersion;
   }

   public void setProfileVersion(String var1) {
      this.profileVersion = var1;
   }

   public List<ProfileApplyProfileProperty> getProperty() {
      if (this.property == null) {
         this.property = new ArrayList();
      }

      return this.property;
   }

   public Boolean isFavorite() {
      return this.favorite;
   }

   public void setFavorite(Boolean var1) {
      this.favorite = var1;
   }

   public Boolean isToBeMerged() {
      return this.toBeMerged;
   }

   public void setToBeMerged(Boolean var1) {
      this.toBeMerged = var1;
   }

   public Boolean isToReplaceWith() {
      return this.toReplaceWith;
   }

   public void setToReplaceWith(Boolean var1) {
      this.toReplaceWith = var1;
   }

   public Boolean isToBeDeleted() {
      return this.toBeDeleted;
   }

   public void setToBeDeleted(Boolean var1) {
      this.toBeDeleted = var1;
   }

   public Boolean isCopyEnableStatus() {
      return this.copyEnableStatus;
   }

   public void setCopyEnableStatus(Boolean var1) {
      this.copyEnableStatus = var1;
   }

   public Boolean isHidden() {
      return this.hidden;
   }

   public void setHidden(Boolean var1) {
      this.hidden = var1;
   }
}
