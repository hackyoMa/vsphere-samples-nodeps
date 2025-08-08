package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "ResourceNotAvailable",
   propOrder = {"containerType", "containerName", "type"}
)
public class ResourceNotAvailable extends VimFault {
   protected String containerType;
   protected String containerName;
   protected String type;

   public String getContainerType() {
      return this.containerType;
   }

   public void setContainerType(String var1) {
      this.containerType = var1;
   }

   public String getContainerName() {
      return this.containerName;
   }

   public void setContainerName(String var1) {
      this.containerName = var1;
   }

   public String getType() {
      return this.type;
   }

   public void setType(String var1) {
      this.type = var1;
   }
}
