package com.vmware.vim25;

import java.util.ArrayList;
import java.util.List;
import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "ObjectSpec",
   propOrder = {"obj", "skip", "selectSet"}
)
public class ObjectSpec extends DynamicData {
   @XmlElement(
      required = true
   )
   protected ManagedObjectReference obj;
   protected Boolean skip;
   protected List<SelectionSpec> selectSet;

   public ManagedObjectReference getObj() {
      return this.obj;
   }

   public void setObj(ManagedObjectReference var1) {
      this.obj = var1;
   }

   public Boolean isSkip() {
      return this.skip;
   }

   public void setSkip(Boolean var1) {
      this.skip = var1;
   }

   public List<SelectionSpec> getSelectSet() {
      if (this.selectSet == null) {
         this.selectSet = new ArrayList();
      }

      return this.selectSet;
   }
}
