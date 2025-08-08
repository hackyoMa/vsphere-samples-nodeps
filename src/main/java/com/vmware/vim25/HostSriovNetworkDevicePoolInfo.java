package com.vmware.vim25;

import java.util.ArrayList;
import java.util.List;
import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "HostSriovNetworkDevicePoolInfo",
   propOrder = {"switchKey", "switchUuid", "pnic"}
)
public class HostSriovNetworkDevicePoolInfo extends HostSriovDevicePoolInfo {
   protected String switchKey;
   protected String switchUuid;
   protected List<PhysicalNic> pnic;

   public String getSwitchKey() {
      return this.switchKey;
   }

   public void setSwitchKey(String var1) {
      this.switchKey = var1;
   }

   public String getSwitchUuid() {
      return this.switchUuid;
   }

   public void setSwitchUuid(String var1) {
      this.switchUuid = var1;
   }

   public List<PhysicalNic> getPnic() {
      if (this.pnic == null) {
         this.pnic = new ArrayList();
      }

      return this.pnic;
   }
}
