package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "GuestFileInfo",
   propOrder = {"path", "type", "size", "attributes"}
)
public class GuestFileInfo extends DynamicData {
   @XmlElement(
      required = true
   )
   protected String path;
   @XmlElement(
      required = true
   )
   protected String type;
   protected long size;
   @XmlElement(
      required = true
   )
   protected GuestFileAttributes attributes;

   public String getPath() {
      return this.path;
   }

   public void setPath(String var1) {
      this.path = var1;
   }

   public String getType() {
      return this.type;
   }

   public void setType(String var1) {
      this.type = var1;
   }

   public long getSize() {
      return this.size;
   }

   public void setSize(long var1) {
      this.size = var1;
   }

   public GuestFileAttributes getAttributes() {
      return this.attributes;
   }

   public void setAttributes(GuestFileAttributes var1) {
      this.attributes = var1;
   }
}
