package com.vmware.vim25;

import java.util.ArrayList;
import java.util.List;
import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "ObjectContent",
   propOrder = {"obj", "propSet", "missingSet"}
)
public class ObjectContent extends DynamicData {
   @XmlElement(
      required = true
   )
   protected ManagedObjectReference obj;
   protected List<DynamicProperty> propSet;
   protected List<MissingProperty> missingSet;

   public ManagedObjectReference getObj() {
      return this.obj;
   }

   public void setObj(ManagedObjectReference var1) {
      this.obj = var1;
   }

   public List<DynamicProperty> getPropSet() {
      if (this.propSet == null) {
         this.propSet = new ArrayList();
      }

      return this.propSet;
   }

   public List<MissingProperty> getMissingSet() {
      if (this.missingSet == null) {
         this.missingSet = new ArrayList();
      }

      return this.missingSet;
   }
}
