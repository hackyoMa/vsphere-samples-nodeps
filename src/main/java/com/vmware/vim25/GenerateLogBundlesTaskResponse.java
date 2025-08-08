package com.vmware.vim25;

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
   name = "GenerateLogBundles_TaskResponse"
)
public class GenerateLogBundlesTaskResponse {
   @XmlElement(
      required = true
   )
   protected ManagedObjectReference returnval;

   public ManagedObjectReference getReturnval() {
      return this.returnval;
   }

   public void setReturnval(ManagedObjectReference var1) {
      this.returnval = var1;
   }
}
