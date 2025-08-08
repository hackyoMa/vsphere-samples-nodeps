package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlSeeAlso;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "NotSupportedHost",
   propOrder = {"productName", "productVersion"}
)
@XmlSeeAlso({NotSupportedHostForVmcp.class, NotSupportedHostForVFlash.class, NotSupportedHostForVmemFile.class, NotSupportedHostForVsan.class, NotSupportedHostInDvs.class, NonVmwareOuiMacNotSupportedHost.class, NotSupportedHostInCluster.class, NotSupportedHostInHACluster.class})
public class NotSupportedHost extends HostConnectFault {
   protected String productName;
   protected String productVersion;

   public String getProductName() {
      return this.productName;
   }

   public void setProductName(String var1) {
      this.productName = var1;
   }

   public String getProductVersion() {
      return this.productVersion;
   }

   public void setProductVersion(String var1) {
      this.productVersion = var1;
   }
}
