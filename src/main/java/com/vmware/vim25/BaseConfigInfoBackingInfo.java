package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlSeeAlso;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "BaseConfigInfoBackingInfo",
   propOrder = {"datastore"}
)
@XmlSeeAlso({BaseConfigInfoFileBackingInfo.class})
public class BaseConfigInfoBackingInfo extends DynamicData {
   @XmlElement(
      required = true
   )
   protected ManagedObjectReference datastore;

   public ManagedObjectReference getDatastore() {
      return this.datastore;
   }

   public void setDatastore(ManagedObjectReference var1) {
      this.datastore = var1;
   }
}
