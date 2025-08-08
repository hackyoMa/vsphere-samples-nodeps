package com.vmware.vim25;

import java.util.ArrayList;
import java.util.List;
import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "AddKeysRequestType",
   propOrder = {"_this", "keys"}
)
public class AddKeysRequestType {
   @XmlElement(
      required = true
   )
   protected ManagedObjectReference _this;
   protected List<CryptoKeyPlain> keys;

   public ManagedObjectReference getThis() {
      return this._this;
   }

   public void setThis(ManagedObjectReference var1) {
      this._this = var1;
   }

   public List<CryptoKeyPlain> getKeys() {
      if (this.keys == null) {
         this.keys = new ArrayList();
      }

      return this.keys;
   }
}
