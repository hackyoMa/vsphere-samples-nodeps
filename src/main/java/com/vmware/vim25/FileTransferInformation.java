package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "FileTransferInformation",
   propOrder = {"attributes", "size", "url"}
)
public class FileTransferInformation extends DynamicData {
   @XmlElement(
      required = true
   )
   protected GuestFileAttributes attributes;
   protected long size;
   @XmlElement(
      required = true
   )
   protected String url;

   public GuestFileAttributes getAttributes() {
      return this.attributes;
   }

   public void setAttributes(GuestFileAttributes var1) {
      this.attributes = var1;
   }

   public long getSize() {
      return this.size;
   }

   public void setSize(long var1) {
      this.size = var1;
   }

   public String getUrl() {
      return this.url;
   }

   public void setUrl(String var1) {
      this.url = var1;
   }
}
