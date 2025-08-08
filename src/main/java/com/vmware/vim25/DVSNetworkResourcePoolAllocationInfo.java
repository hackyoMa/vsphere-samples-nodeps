package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "DVSNetworkResourcePoolAllocationInfo",
   propOrder = {"limit", "shares", "priorityTag"}
)
public class DVSNetworkResourcePoolAllocationInfo extends DynamicData {
   protected Long limit;
   protected SharesInfo shares;
   protected Integer priorityTag;

   public Long getLimit() {
      return this.limit;
   }

   public void setLimit(Long var1) {
      this.limit = var1;
   }

   public SharesInfo getShares() {
      return this.shares;
   }

   public void setShares(SharesInfo var1) {
      this.shares = var1;
   }

   public Integer getPriorityTag() {
      return this.priorityTag;
   }

   public void setPriorityTag(Integer var1) {
      this.priorityTag = var1;
   }
}
