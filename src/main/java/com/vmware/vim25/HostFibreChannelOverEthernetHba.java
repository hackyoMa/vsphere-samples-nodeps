package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "HostFibreChannelOverEthernetHba",
   propOrder = {"underlyingNic", "linkInfo", "isSoftwareFcoe", "markedForRemoval"}
)
public class HostFibreChannelOverEthernetHba extends HostFibreChannelHba {
   @XmlElement(
      required = true
   )
   protected String underlyingNic;
   @XmlElement(
      required = true
   )
   protected HostFibreChannelOverEthernetHbaLinkInfo linkInfo;
   protected boolean isSoftwareFcoe;
   protected boolean markedForRemoval;

   public String getUnderlyingNic() {
      return this.underlyingNic;
   }

   public void setUnderlyingNic(String var1) {
      this.underlyingNic = var1;
   }

   public HostFibreChannelOverEthernetHbaLinkInfo getLinkInfo() {
      return this.linkInfo;
   }

   public void setLinkInfo(HostFibreChannelOverEthernetHbaLinkInfo var1) {
      this.linkInfo = var1;
   }

   public boolean isIsSoftwareFcoe() {
      return this.isSoftwareFcoe;
   }

   public void setIsSoftwareFcoe(boolean var1) {
      this.isSoftwareFcoe = var1;
   }

   public boolean isMarkedForRemoval() {
      return this.markedForRemoval;
   }

   public void setMarkedForRemoval(boolean var1) {
      this.markedForRemoval = var1;
   }
}
