package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "SharesInfo",
   propOrder = {"shares", "level"}
)
public class SharesInfo extends DynamicData {
   protected int shares;
   @XmlElement(
      required = true
   )
   protected SharesLevel level;

   public int getShares() {
      return this.shares;
   }

   public void setShares(int var1) {
      this.shares = var1;
   }

   public SharesLevel getLevel() {
      return this.level;
   }

   public void setLevel(SharesLevel var1) {
      this.level = var1;
   }
}
