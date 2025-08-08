package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlSeeAlso;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "VslmCreateSpecBackingSpec",
   propOrder = {"datastore", "path"}
)
@XmlSeeAlso({VslmCreateSpecRawDiskMappingBackingSpec.class, VslmCreateSpecDiskFileBackingSpec.class})
public class VslmCreateSpecBackingSpec extends DynamicData {
   @XmlElement(
      required = true
   )
   protected ManagedObjectReference datastore;
   protected String path;

   public ManagedObjectReference getDatastore() {
      return this.datastore;
   }

   public void setDatastore(ManagedObjectReference var1) {
      this.datastore = var1;
   }

   public String getPath() {
      return this.path;
   }

   public void setPath(String var1) {
      this.path = var1;
   }
}
