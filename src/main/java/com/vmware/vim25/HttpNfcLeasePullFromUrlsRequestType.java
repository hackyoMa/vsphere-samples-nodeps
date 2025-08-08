package com.vmware.vim25;

import java.util.ArrayList;
import java.util.List;
import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "HttpNfcLeasePullFromUrlsRequestType",
   propOrder = {"_this", "files"}
)
public class HttpNfcLeasePullFromUrlsRequestType {
   @XmlElement(
      required = true
   )
   protected ManagedObjectReference _this;
   protected List<HttpNfcLeaseSourceFile> files;

   public ManagedObjectReference getThis() {
      return this._this;
   }

   public void setThis(ManagedObjectReference var1) {
      this._this = var1;
   }

   public List<HttpNfcLeaseSourceFile> getFiles() {
      if (this.files == null) {
         this.files = new ArrayList();
      }

      return this.files;
   }
}
