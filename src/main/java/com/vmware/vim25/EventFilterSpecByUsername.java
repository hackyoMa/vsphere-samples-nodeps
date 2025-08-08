package com.vmware.vim25;

import java.util.ArrayList;
import java.util.List;
import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "EventFilterSpecByUsername",
   propOrder = {"systemUser", "userList"}
)
public class EventFilterSpecByUsername extends DynamicData {
   protected boolean systemUser;
   protected List<String> userList;

   public boolean isSystemUser() {
      return this.systemUser;
   }

   public void setSystemUser(boolean var1) {
      this.systemUser = var1;
   }

   public List<String> getUserList() {
      if (this.userList == null) {
         this.userList = new ArrayList();
      }

      return this.userList;
   }
}
