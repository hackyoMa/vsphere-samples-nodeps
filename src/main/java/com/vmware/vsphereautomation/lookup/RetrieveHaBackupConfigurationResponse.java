package com.vmware.vsphereautomation.lookup;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlRootElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "",
   propOrder = {"returnval"}
)
@XmlRootElement(
   name = "RetrieveHaBackupConfigurationResponse"
)
public class RetrieveHaBackupConfigurationResponse {
   @XmlElement(
      required = true
   )
   protected LookupHaBackupNodeConfiguration returnval;

   public LookupHaBackupNodeConfiguration getReturnval() {
      return this.returnval;
   }

   public void setReturnval(LookupHaBackupNodeConfiguration var1) {
      this.returnval = var1;
   }
}
