package com.vmware.vim25;

import java.util.ArrayList;
import java.util.List;
import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "RetrieveVStorageObjectAssociationsRequestType",
   propOrder = {"_this", "ids"}
)
public class RetrieveVStorageObjectAssociationsRequestType {
   @XmlElement(
      required = true
   )
   protected ManagedObjectReference _this;
   protected List<RetrieveVStorageObjSpec> ids;

   public ManagedObjectReference getThis() {
      return this._this;
   }

   public void setThis(ManagedObjectReference var1) {
      this._this = var1;
   }

   public List<RetrieveVStorageObjSpec> getIds() {
      if (this.ids == null) {
         this.ids = new ArrayList();
      }

      return this.ids;
   }
}
