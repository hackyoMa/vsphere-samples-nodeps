package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlRootElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "",
   propOrder = {"returnval"}
)
@XmlRootElement(
   name = "DoesCustomizationSpecExistResponse"
)
public class DoesCustomizationSpecExistResponse {
   protected boolean returnval;

   public boolean isReturnval() {
      return this.returnval;
   }

   public void setReturnval(boolean var1) {
      this.returnval = var1;
   }
}
