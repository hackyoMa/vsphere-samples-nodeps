package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "VirtualSriovEthernetCard",
   propOrder = {"allowGuestOSMtuChange", "sriovBacking"}
)
public class VirtualSriovEthernetCard extends VirtualEthernetCard {
   protected Boolean allowGuestOSMtuChange;
   protected VirtualSriovEthernetCardSriovBackingInfo sriovBacking;

   public Boolean isAllowGuestOSMtuChange() {
      return this.allowGuestOSMtuChange;
   }

   public void setAllowGuestOSMtuChange(Boolean var1) {
      this.allowGuestOSMtuChange = var1;
   }

   public VirtualSriovEthernetCardSriovBackingInfo getSriovBacking() {
      return this.sriovBacking;
   }

   public void setSriovBacking(VirtualSriovEthernetCardSriovBackingInfo var1) {
      this.sriovBacking = var1;
   }
}
