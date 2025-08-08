package com.vmware.vim25;

import java.util.ArrayList;
import java.util.List;
import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "QueryDvsCheckCompatibilityRequestType",
   propOrder = {"_this", "hostContainer", "dvsProductSpec", "hostFilterSpec"}
)
public class QueryDvsCheckCompatibilityRequestType {
   @XmlElement(
      required = true
   )
   protected ManagedObjectReference _this;
   @XmlElement(
      required = true
   )
   protected DistributedVirtualSwitchManagerHostContainer hostContainer;
   protected DistributedVirtualSwitchManagerDvsProductSpec dvsProductSpec;
   protected List<DistributedVirtualSwitchManagerHostDvsFilterSpec> hostFilterSpec;

   public ManagedObjectReference getThis() {
      return this._this;
   }

   public void setThis(ManagedObjectReference var1) {
      this._this = var1;
   }

   public DistributedVirtualSwitchManagerHostContainer getHostContainer() {
      return this.hostContainer;
   }

   public void setHostContainer(DistributedVirtualSwitchManagerHostContainer var1) {
      this.hostContainer = var1;
   }

   public DistributedVirtualSwitchManagerDvsProductSpec getDvsProductSpec() {
      return this.dvsProductSpec;
   }

   public void setDvsProductSpec(DistributedVirtualSwitchManagerDvsProductSpec var1) {
      this.dvsProductSpec = var1;
   }

   public List<DistributedVirtualSwitchManagerHostDvsFilterSpec> getHostFilterSpec() {
      if (this.hostFilterSpec == null) {
         this.hostFilterSpec = new ArrayList();
      }

      return this.hostFilterSpec;
   }
}
