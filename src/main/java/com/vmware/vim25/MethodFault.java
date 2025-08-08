package com.vmware.vim25;

import java.util.ArrayList;
import java.util.List;
import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlSeeAlso;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "MethodFault",
   propOrder = {"faultCause", "faultMessage"}
)
@XmlSeeAlso({InvalidProperty.class, InvalidCollectorVersion.class, RuntimeFault.class, VimFault.class})
public class MethodFault {
   protected LocalizedMethodFault faultCause;
   protected List<LocalizableMessage> faultMessage;

   public LocalizedMethodFault getFaultCause() {
      return this.faultCause;
   }

   public void setFaultCause(LocalizedMethodFault var1) {
      this.faultCause = var1;
   }

   public List<LocalizableMessage> getFaultMessage() {
      if (this.faultMessage == null) {
         this.faultMessage = new ArrayList();
      }

      return this.faultMessage;
   }
}
