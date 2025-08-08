package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "HostInternetScsiHbaDigestProperties",
   propOrder = {"headerDigestType", "headerDigestInherited", "dataDigestType", "dataDigestInherited"}
)
public class HostInternetScsiHbaDigestProperties extends DynamicData {
   protected String headerDigestType;
   protected Boolean headerDigestInherited;
   protected String dataDigestType;
   protected Boolean dataDigestInherited;

   public String getHeaderDigestType() {
      return this.headerDigestType;
   }

   public void setHeaderDigestType(String var1) {
      this.headerDigestType = var1;
   }

   public Boolean isHeaderDigestInherited() {
      return this.headerDigestInherited;
   }

   public void setHeaderDigestInherited(Boolean var1) {
      this.headerDigestInherited = var1;
   }

   public String getDataDigestType() {
      return this.dataDigestType;
   }

   public void setDataDigestType(String var1) {
      this.dataDigestType = var1;
   }

   public Boolean isDataDigestInherited() {
      return this.dataDigestInherited;
   }

   public void setDataDigestInherited(Boolean var1) {
      this.dataDigestInherited = var1;
   }
}
