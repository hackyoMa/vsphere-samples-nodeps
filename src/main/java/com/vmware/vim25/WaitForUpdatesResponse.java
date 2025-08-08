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
   name = "WaitForUpdatesResponse"
)
public class WaitForUpdatesResponse {
   @XmlElement(
      required = true
   )
   protected UpdateSet returnval;

   public UpdateSet getReturnval() {
      return this.returnval;
   }

   public void setReturnval(UpdateSet var1) {
      this.returnval = var1;
   }
}
