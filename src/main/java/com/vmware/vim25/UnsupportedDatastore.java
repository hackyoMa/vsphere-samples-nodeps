package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlSeeAlso;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "UnsupportedDatastore",
   propOrder = {"datastore"}
)
@XmlSeeAlso({UnSupportedDatastoreForVFlash.class, MemoryFileFormatNotSupportedByDatastore.class})
public class UnsupportedDatastore extends VmConfigFault {
   protected ManagedObjectReference datastore;

   public ManagedObjectReference getDatastore() {
      return this.datastore;
   }

   public void setDatastore(ManagedObjectReference var1) {
      this.datastore = var1;
   }
}
