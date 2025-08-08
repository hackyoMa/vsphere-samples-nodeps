package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "CustomizationUserData",
   propOrder = {"fullName", "orgName", "computerName", "productId"}
)
public class CustomizationUserData extends DynamicData {
   @XmlElement(
      required = true
   )
   protected String fullName;
   @XmlElement(
      required = true
   )
   protected String orgName;
   @XmlElement(
      required = true
   )
   protected CustomizationName computerName;
   @XmlElement(
      required = true
   )
   protected String productId;

   public String getFullName() {
      return this.fullName;
   }

   public void setFullName(String var1) {
      this.fullName = var1;
   }

   public String getOrgName() {
      return this.orgName;
   }

   public void setOrgName(String var1) {
      this.orgName = var1;
   }

   public CustomizationName getComputerName() {
      return this.computerName;
   }

   public void setComputerName(CustomizationName var1) {
      this.computerName = var1;
   }

   public String getProductId() {
      return this.productId;
   }

   public void setProductId(String var1) {
      this.productId = var1;
   }
}
