package com.vmware.vim25;

import java.util.ArrayList;
import java.util.List;
import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "UpdateDVSLacpGroupConfigRequestType",
   propOrder = {"_this", "lacpGroupSpec"}
)
public class UpdateDVSLacpGroupConfigRequestType {
   @XmlElement(
      required = true
   )
   protected ManagedObjectReference _this;
   @XmlElement(
      required = true
   )
   protected List<VMwareDvsLacpGroupSpec> lacpGroupSpec;

   public ManagedObjectReference getThis() {
      return this._this;
   }

   public void setThis(ManagedObjectReference var1) {
      this._this = var1;
   }

   public List<VMwareDvsLacpGroupSpec> getLacpGroupSpec() {
      if (this.lacpGroupSpec == null) {
         this.lacpGroupSpec = new ArrayList();
      }

      return this.lacpGroupSpec;
   }
}
