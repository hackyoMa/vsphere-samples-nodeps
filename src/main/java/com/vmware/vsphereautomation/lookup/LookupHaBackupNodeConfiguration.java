package com.vmware.vsphereautomation.lookup;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "LookupHaBackupNodeConfiguration",
   propOrder = {"dbType", "dbJdbcUrl", "dbUser", "dbPass"}
)
public class LookupHaBackupNodeConfiguration extends DynamicData {
   @XmlElement(
      required = true
   )
   protected String dbType;
   @XmlElement(
      required = true
   )
   protected String dbJdbcUrl;
   @XmlElement(
      required = true
   )
   protected String dbUser;
   @XmlElement(
      required = true
   )
   protected String dbPass;

   public String getDbType() {
      return this.dbType;
   }

   public void setDbType(String var1) {
      this.dbType = var1;
   }

   public String getDbJdbcUrl() {
      return this.dbJdbcUrl;
   }

   public void setDbJdbcUrl(String var1) {
      this.dbJdbcUrl = var1;
   }

   public String getDbUser() {
      return this.dbUser;
   }

   public void setDbUser(String var1) {
      this.dbUser = var1;
   }

   public String getDbPass() {
      return this.dbPass;
   }

   public void setDbPass(String var1) {
      this.dbPass = var1;
   }
}
