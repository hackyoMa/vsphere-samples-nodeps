package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "VirtualDeviceConfigSpecBackingSpec",
   propOrder = {"parent", "crypto"}
)
public class VirtualDeviceConfigSpecBackingSpec extends DynamicData {
   protected VirtualDeviceConfigSpecBackingSpec parent;
   protected CryptoSpec crypto;

   public VirtualDeviceConfigSpecBackingSpec getParent() {
      return this.parent;
   }

   public void setParent(VirtualDeviceConfigSpecBackingSpec var1) {
      this.parent = var1;
   }

   public CryptoSpec getCrypto() {
      return this.crypto;
   }

   public void setCrypto(CryptoSpec var1) {
      this.crypto = var1;
   }
}
