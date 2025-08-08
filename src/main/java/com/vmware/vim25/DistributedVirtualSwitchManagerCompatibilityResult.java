package com.vmware.vim25;

import java.util.ArrayList;
import java.util.List;
import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "DistributedVirtualSwitchManagerCompatibilityResult",
   propOrder = {"host", "error"}
)
public class DistributedVirtualSwitchManagerCompatibilityResult extends DynamicData {
   @XmlElement(
      required = true
   )
   protected ManagedObjectReference host;
   protected List<LocalizedMethodFault> error;

   public ManagedObjectReference getHost() {
      return this.host;
   }

   public void setHost(ManagedObjectReference var1) {
      this.host = var1;
   }

   public List<LocalizedMethodFault> getError() {
      if (this.error == null) {
         this.error = new ArrayList();
      }

      return this.error;
   }
}
