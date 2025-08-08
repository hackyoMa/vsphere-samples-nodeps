package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "PlaceVmRequestType",
   propOrder = {"_this", "placementSpec"}
)
public class PlaceVmRequestType {
   @XmlElement(
      required = true
   )
   protected ManagedObjectReference _this;
   @XmlElement(
      required = true
   )
   protected PlacementSpec placementSpec;

   public ManagedObjectReference getThis() {
      return this._this;
   }

   public void setThis(ManagedObjectReference var1) {
      this._this = var1;
   }

   public PlacementSpec getPlacementSpec() {
      return this.placementSpec;
   }

   public void setPlacementSpec(PlacementSpec var1) {
      this.placementSpec = var1;
   }
}
