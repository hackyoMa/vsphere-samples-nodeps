package com.vmware.vim25;

import java.util.ArrayList;
import java.util.List;
import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "VirtualMachinePropertyRelation",
   propOrder = {"key", "relations"}
)
public class VirtualMachinePropertyRelation extends DynamicData {
   @XmlElement(
      required = true
   )
   protected DynamicProperty key;
   protected List<DynamicProperty> relations;

   public DynamicProperty getKey() {
      return this.key;
   }

   public void setKey(DynamicProperty var1) {
      this.key = var1;
   }

   public List<DynamicProperty> getRelations() {
      if (this.relations == null) {
         this.relations = new ArrayList();
      }

      return this.relations;
   }
}
