package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "RetrieveUserGroupsRequestType",
   propOrder = {"_this", "domain", "searchStr", "belongsToGroup", "belongsToUser", "exactMatch", "findUsers", "findGroups"}
)
public class RetrieveUserGroupsRequestType {
   @XmlElement(
      required = true
   )
   protected ManagedObjectReference _this;
   protected String domain;
   @XmlElement(
      required = true
   )
   protected String searchStr;
   protected String belongsToGroup;
   protected String belongsToUser;
   protected boolean exactMatch;
   protected boolean findUsers;
   protected boolean findGroups;

   public ManagedObjectReference getThis() {
      return this._this;
   }

   public void setThis(ManagedObjectReference var1) {
      this._this = var1;
   }

   public String getDomain() {
      return this.domain;
   }

   public void setDomain(String var1) {
      this.domain = var1;
   }

   public String getSearchStr() {
      return this.searchStr;
   }

   public void setSearchStr(String var1) {
      this.searchStr = var1;
   }

   public String getBelongsToGroup() {
      return this.belongsToGroup;
   }

   public void setBelongsToGroup(String var1) {
      this.belongsToGroup = var1;
   }

   public String getBelongsToUser() {
      return this.belongsToUser;
   }

   public void setBelongsToUser(String var1) {
      this.belongsToUser = var1;
   }

   public boolean isExactMatch() {
      return this.exactMatch;
   }

   public void setExactMatch(boolean var1) {
      this.exactMatch = var1;
   }

   public boolean isFindUsers() {
      return this.findUsers;
   }

   public void setFindUsers(boolean var1) {
      this.findUsers = var1;
   }

   public boolean isFindGroups() {
      return this.findGroups;
   }

   public void setFindGroups(boolean var1) {
      this.findGroups = var1;
   }
}
