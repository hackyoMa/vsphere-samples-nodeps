package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "InvalidDasConfigArgument",
   propOrder = {"entry", "clusterName"}
)
public class InvalidDasConfigArgument extends InvalidArgument {
   protected String entry;
   protected String clusterName;

   public String getEntry() {
      return this.entry;
   }

   public void setEntry(String var1) {
      this.entry = var1;
   }

   public String getClusterName() {
      return this.clusterName;
   }

   public void setClusterName(String var1) {
      this.clusterName = var1;
   }
}
