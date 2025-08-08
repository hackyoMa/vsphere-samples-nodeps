package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlSeeAlso;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "InaccessibleDatastore",
   propOrder = {"detail"}
)
@XmlSeeAlso({InaccessibleFTMetadataDatastore.class})
public class InaccessibleDatastore extends InvalidDatastore {
   protected String detail;

   public String getDetail() {
      return this.detail;
   }

   public void setDetail(String var1) {
      this.detail = var1;
   }
}
