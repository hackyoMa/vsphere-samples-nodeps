package com.vmware.vim25;

import java.util.ArrayList;
import java.util.List;
import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "DVPortStatus",
   propOrder = {"linkUp", "blocked", "vlanIds", "trunkingMode", "mtu", "linkPeer", "macAddress", "statusDetail", "vmDirectPathGen2Active", "vmDirectPathGen2InactiveReasonNetwork", "vmDirectPathGen2InactiveReasonOther", "vmDirectPathGen2InactiveReasonExtended"}
)
public class DVPortStatus extends DynamicData {
   protected boolean linkUp;
   protected boolean blocked;
   protected List<NumericRange> vlanIds;
   protected Boolean trunkingMode;
   protected Integer mtu;
   protected String linkPeer;
   protected String macAddress;
   protected String statusDetail;
   protected Boolean vmDirectPathGen2Active;
   protected List<String> vmDirectPathGen2InactiveReasonNetwork;
   protected List<String> vmDirectPathGen2InactiveReasonOther;
   protected String vmDirectPathGen2InactiveReasonExtended;

   public boolean isLinkUp() {
      return this.linkUp;
   }

   public void setLinkUp(boolean var1) {
      this.linkUp = var1;
   }

   public boolean isBlocked() {
      return this.blocked;
   }

   public void setBlocked(boolean var1) {
      this.blocked = var1;
   }

   public List<NumericRange> getVlanIds() {
      if (this.vlanIds == null) {
         this.vlanIds = new ArrayList();
      }

      return this.vlanIds;
   }

   public Boolean isTrunkingMode() {
      return this.trunkingMode;
   }

   public void setTrunkingMode(Boolean var1) {
      this.trunkingMode = var1;
   }

   public Integer getMtu() {
      return this.mtu;
   }

   public void setMtu(Integer var1) {
      this.mtu = var1;
   }

   public String getLinkPeer() {
      return this.linkPeer;
   }

   public void setLinkPeer(String var1) {
      this.linkPeer = var1;
   }

   public String getMacAddress() {
      return this.macAddress;
   }

   public void setMacAddress(String var1) {
      this.macAddress = var1;
   }

   public String getStatusDetail() {
      return this.statusDetail;
   }

   public void setStatusDetail(String var1) {
      this.statusDetail = var1;
   }

   public Boolean isVmDirectPathGen2Active() {
      return this.vmDirectPathGen2Active;
   }

   public void setVmDirectPathGen2Active(Boolean var1) {
      this.vmDirectPathGen2Active = var1;
   }

   public List<String> getVmDirectPathGen2InactiveReasonNetwork() {
      if (this.vmDirectPathGen2InactiveReasonNetwork == null) {
         this.vmDirectPathGen2InactiveReasonNetwork = new ArrayList();
      }

      return this.vmDirectPathGen2InactiveReasonNetwork;
   }

   public List<String> getVmDirectPathGen2InactiveReasonOther() {
      if (this.vmDirectPathGen2InactiveReasonOther == null) {
         this.vmDirectPathGen2InactiveReasonOther = new ArrayList();
      }

      return this.vmDirectPathGen2InactiveReasonOther;
   }

   public String getVmDirectPathGen2InactiveReasonExtended() {
      return this.vmDirectPathGen2InactiveReasonExtended;
   }

   public void setVmDirectPathGen2InactiveReasonExtended(String var1) {
      this.vmDirectPathGen2InactiveReasonExtended = var1;
   }
}
