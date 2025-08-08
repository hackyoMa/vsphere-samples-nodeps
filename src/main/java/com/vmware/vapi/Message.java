package com.vmware.vapi;

import java.util.Arrays;
import org.apache.commons.lang.Validate;

public class Message {
   private String id;
   private String defMsg;
   private String[] args;

   public Message(String id, String defMsg, String... args) {
      Validate.notNull(id);
      Validate.notNull(defMsg);
      this.id = id;
      this.defMsg = defMsg;
      this.args = args == null ? new String[0] : args;
   }

   public String getId() {
      return this.id;
   }

   public String getDefaultMessage() {
      return this.defMsg;
   }

   public String[] getArgs() {
      return this.args;
   }

   public boolean equals(Object obj) {
      if (this == obj) {
         return true;
      } else if (!(obj instanceof Message)) {
         return false;
      } else {
         Message other = (Message)obj;
         return this.id.equals(other.id) && this.defMsg.equals(other.defMsg) && Arrays.equals(this.args, other.args);
      }
   }

   public int hashCode() {
      int result = 31 + this.id.hashCode();
      result = 31 * result + Arrays.hashCode(this.args);
      result = 31 * result + this.defMsg.hashCode();
      return result;
   }

   public String toString() {
      return this.defMsg;
   }
}
