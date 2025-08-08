package com.vmware.vim25;

import java.util.ArrayList;
import java.util.List;
import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "VsanUpgradeSystemUpgradeStatus",
   propOrder = {"inProgress", "history", "aborted", "completed", "progress"}
)
public class VsanUpgradeSystemUpgradeStatus extends DynamicData {
   protected boolean inProgress;
   protected List<VsanUpgradeSystemUpgradeHistoryItem> history;
   protected Boolean aborted;
   protected Boolean completed;
   protected Integer progress;

   public boolean isInProgress() {
      return this.inProgress;
   }

   public void setInProgress(boolean var1) {
      this.inProgress = var1;
   }

   public List<VsanUpgradeSystemUpgradeHistoryItem> getHistory() {
      if (this.history == null) {
         this.history = new ArrayList();
      }

      return this.history;
   }

   public Boolean isAborted() {
      return this.aborted;
   }

   public void setAborted(Boolean var1) {
      this.aborted = var1;
   }

   public Boolean isCompleted() {
      return this.completed;
   }

   public void setCompleted(Boolean var1) {
      this.completed = var1;
   }

   public Integer getProgress() {
      return this.progress;
   }

   public void setProgress(Integer var1) {
      this.progress = var1;
   }
}
