package com.vmware.vim25;

import java.util.ArrayList;
import java.util.List;
import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "MoveDVPortRequestType",
   propOrder = {"_this", "portKey", "destinationPortgroupKey"}
)
public class MoveDVPortRequestType {
   @XmlElement(
      required = true
   )
   protected ManagedObjectReference _this;
   @XmlElement(
      required = true
   )
   protected List<String> portKey;
   protected String destinationPortgroupKey;

   public ManagedObjectReference getThis() {
      return this._this;
   }

   public void setThis(ManagedObjectReference var1) {
      this._this = var1;
   }

   public List<String> getPortKey() {
      if (this.portKey == null) {
         this.portKey = new ArrayList();
      }

      return this.portKey;
   }

   public String getDestinationPortgroupKey() {
      return this.destinationPortgroupKey;
   }

   public void setDestinationPortgroupKey(String var1) {
      this.destinationPortgroupKey = var1;
   }
}
