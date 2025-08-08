package com.vmware.vim25;

import java.util.ArrayList;
import java.util.List;
import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "HostIpConfigIpV6AddressConfiguration",
   propOrder = {"ipV6Address", "autoConfigurationEnabled", "dhcpV6Enabled"}
)
public class HostIpConfigIpV6AddressConfiguration extends DynamicData {
   protected List<HostIpConfigIpV6Address> ipV6Address;
   protected Boolean autoConfigurationEnabled;
   protected Boolean dhcpV6Enabled;

   public List<HostIpConfigIpV6Address> getIpV6Address() {
      if (this.ipV6Address == null) {
         this.ipV6Address = new ArrayList();
      }

      return this.ipV6Address;
   }

   public Boolean isAutoConfigurationEnabled() {
      return this.autoConfigurationEnabled;
   }

   public void setAutoConfigurationEnabled(Boolean var1) {
      this.autoConfigurationEnabled = var1;
   }

   public Boolean isDhcpV6Enabled() {
      return this.dhcpV6Enabled;
   }

   public void setDhcpV6Enabled(Boolean var1) {
      this.dhcpV6Enabled = var1;
   }
}
