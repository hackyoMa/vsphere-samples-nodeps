package com.vmware.vim25;

import java.util.ArrayList;
import java.util.List;
import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "VirtualMachineBootOptions",
   propOrder = {"bootDelay", "enterBIOSSetup", "efiSecureBootEnabled", "bootRetryEnabled", "bootRetryDelay", "bootOrder", "networkBootProtocol"}
)
public class VirtualMachineBootOptions extends DynamicData {
   protected Long bootDelay;
   protected Boolean enterBIOSSetup;
   protected Boolean efiSecureBootEnabled;
   protected Boolean bootRetryEnabled;
   protected Long bootRetryDelay;
   protected List<VirtualMachineBootOptionsBootableDevice> bootOrder;
   protected String networkBootProtocol;

   public Long getBootDelay() {
      return this.bootDelay;
   }

   public void setBootDelay(Long var1) {
      this.bootDelay = var1;
   }

   public Boolean isEnterBIOSSetup() {
      return this.enterBIOSSetup;
   }

   public void setEnterBIOSSetup(Boolean var1) {
      this.enterBIOSSetup = var1;
   }

   public Boolean isEfiSecureBootEnabled() {
      return this.efiSecureBootEnabled;
   }

   public void setEfiSecureBootEnabled(Boolean var1) {
      this.efiSecureBootEnabled = var1;
   }

   public Boolean isBootRetryEnabled() {
      return this.bootRetryEnabled;
   }

   public void setBootRetryEnabled(Boolean var1) {
      this.bootRetryEnabled = var1;
   }

   public Long getBootRetryDelay() {
      return this.bootRetryDelay;
   }

   public void setBootRetryDelay(Long var1) {
      this.bootRetryDelay = var1;
   }

   public List<VirtualMachineBootOptionsBootableDevice> getBootOrder() {
      if (this.bootOrder == null) {
         this.bootOrder = new ArrayList();
      }

      return this.bootOrder;
   }

   public String getNetworkBootProtocol() {
      return this.networkBootProtocol;
   }

   public void setNetworkBootProtocol(String var1) {
      this.networkBootProtocol = var1;
   }
}
