package com.vmware.vim25;

import java.util.ArrayList;
import java.util.List;
import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "HostProfileManagerCompositionResultResultElement",
   propOrder = {"target", "status", "errors"}
)
public class HostProfileManagerCompositionResultResultElement extends DynamicData {
   @XmlElement(
      required = true
   )
   protected ManagedObjectReference target;
   @XmlElement(
      required = true
   )
   protected String status;
   protected List<LocalizableMessage> errors;

   public ManagedObjectReference getTarget() {
      return this.target;
   }

   public void setTarget(ManagedObjectReference var1) {
      this.target = var1;
   }

   public String getStatus() {
      return this.status;
   }

   public void setStatus(String var1) {
      this.status = var1;
   }

   public List<LocalizableMessage> getErrors() {
      if (this.errors == null) {
         this.errors = new ArrayList();
      }

      return this.errors;
   }
}
