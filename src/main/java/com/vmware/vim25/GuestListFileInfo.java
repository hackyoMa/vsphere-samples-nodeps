package com.vmware.vim25;

import java.util.ArrayList;
import java.util.List;
import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "GuestListFileInfo",
   propOrder = {"files", "remaining"}
)
public class GuestListFileInfo extends DynamicData {
   protected List<GuestFileInfo> files;
   protected int remaining;

   public List<GuestFileInfo> getFiles() {
      if (this.files == null) {
         this.files = new ArrayList();
      }

      return this.files;
   }

   public int getRemaining() {
      return this.remaining;
   }

   public void setRemaining(int var1) {
      this.remaining = var1;
   }
}
