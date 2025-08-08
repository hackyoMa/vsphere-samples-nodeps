package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "VMwareDVSPortgroupPolicy",
   propOrder = {"vlanOverrideAllowed", "uplinkTeamingOverrideAllowed", "securityPolicyOverrideAllowed", "ipfixOverrideAllowed"}
)
public class VMwareDVSPortgroupPolicy extends DVPortgroupPolicy {
   protected boolean vlanOverrideAllowed;
   protected boolean uplinkTeamingOverrideAllowed;
   protected boolean securityPolicyOverrideAllowed;
   protected Boolean ipfixOverrideAllowed;

   public boolean isVlanOverrideAllowed() {
      return this.vlanOverrideAllowed;
   }

   public void setVlanOverrideAllowed(boolean var1) {
      this.vlanOverrideAllowed = var1;
   }

   public boolean isUplinkTeamingOverrideAllowed() {
      return this.uplinkTeamingOverrideAllowed;
   }

   public void setUplinkTeamingOverrideAllowed(boolean var1) {
      this.uplinkTeamingOverrideAllowed = var1;
   }

   public boolean isSecurityPolicyOverrideAllowed() {
      return this.securityPolicyOverrideAllowed;
   }

   public void setSecurityPolicyOverrideAllowed(boolean var1) {
      this.securityPolicyOverrideAllowed = var1;
   }

   public Boolean isIpfixOverrideAllowed() {
      return this.ipfixOverrideAllowed;
   }

   public void setIpfixOverrideAllowed(Boolean var1) {
      this.ipfixOverrideAllowed = var1;
   }
}
