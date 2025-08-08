package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "GuestProcessNotFound",
   propOrder = {"pid"}
)
public class GuestProcessNotFound extends GuestOperationsFault {
   protected long pid;

   public long getPid() {
      return this.pid;
   }

   public void setPid(long var1) {
      this.pid = var1;
   }
}
