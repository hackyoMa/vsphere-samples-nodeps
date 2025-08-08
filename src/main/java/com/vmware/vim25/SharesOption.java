package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "SharesOption",
   propOrder = {"sharesOption", "defaultLevel"}
)
public class SharesOption extends DynamicData {
   @XmlElement(
      required = true
   )
   protected IntOption sharesOption;
   @XmlElement(
      required = true
   )
   protected SharesLevel defaultLevel;

   public IntOption getSharesOption() {
      return this.sharesOption;
   }

   public void setSharesOption(IntOption var1) {
      this.sharesOption = var1;
   }

   public SharesLevel getDefaultLevel() {
      return this.defaultLevel;
   }

   public void setDefaultLevel(SharesLevel var1) {
      this.defaultLevel = var1;
   }
}
