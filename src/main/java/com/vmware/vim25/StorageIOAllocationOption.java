package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "StorageIOAllocationOption",
   propOrder = {"limitOption", "sharesOption"}
)
public class StorageIOAllocationOption extends DynamicData {
   @XmlElement(
      required = true
   )
   protected LongOption limitOption;
   @XmlElement(
      required = true
   )
   protected SharesOption sharesOption;

   public LongOption getLimitOption() {
      return this.limitOption;
   }

   public void setLimitOption(LongOption var1) {
      this.limitOption = var1;
   }

   public SharesOption getSharesOption() {
      return this.sharesOption;
   }

   public void setSharesOption(SharesOption var1) {
      this.sharesOption = var1;
   }
}
