package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "FaultToleranceMetaSpec",
   propOrder = {"metaDataDatastore"}
)
public class FaultToleranceMetaSpec extends DynamicData {
   @XmlElement(
      required = true
   )
   protected ManagedObjectReference metaDataDatastore;

   public ManagedObjectReference getMetaDataDatastore() {
      return this.metaDataDatastore;
   }

   public void setMetaDataDatastore(ManagedObjectReference var1) {
      this.metaDataDatastore = var1;
   }
}
