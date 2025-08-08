package com.vmware.vapi.core;

import com.vmware.vapi.data.DataDefinition;
import com.vmware.vapi.data.ErrorDefinition;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

public class MethodDefinition {
   private MethodIdentifier id;
   private DataDefinition input;
   private DataDefinition output;
   private Set<ErrorDefinition> errorDefs;
   private Map<String, ErrorDefinition> errorDefsMap;
   private MethodDefinition.TaskSupport taskSupport;

   public MethodDefinition(MethodIdentifier id, DataDefinition input, DataDefinition output, Set<ErrorDefinition> errors) {
      this(id, input, output, errors, MethodDefinition.TaskSupport.NONE);
   }

   public MethodDefinition(MethodIdentifier id, DataDefinition input, DataDefinition output, Set<ErrorDefinition> errors, MethodDefinition.TaskSupport taskSupport) {
      if (id == null) {
         throw new IllegalArgumentException("Method identifier is required.");
      } else if (input == null) {
         throw new IllegalArgumentException("Data definition of the method input is required.");
      } else if (output == null) {
         throw new IllegalArgumentException("Data definition of the method output is required.");
      } else {
         if (errors == null) {
            this.errorDefs = Collections.emptySet();
            this.errorDefsMap = Collections.emptyMap();
         } else {
            this.errorDefs = Collections.unmodifiableSet(new HashSet(errors));
            this.errorDefsMap = Collections.unmodifiableMap(createErrorMap(errors));
         }

         this.id = id;
         this.input = input;
         this.output = output;
         this.taskSupport = taskSupport;
      }
   }

   public MethodIdentifier getIdentifier() {
      return this.id;
   }

   public DataDefinition getInputDefinition() {
      return this.input;
   }

   public DataDefinition getOutputDefinition() {
      return this.output;
   }

   public Set<ErrorDefinition> getErrorDefinitions() {
      return Collections.unmodifiableSet(this.errorDefs);
   }

   public ErrorDefinition getErrorDefinition(String errorName) {
      if (errorName == null) {
         throw new NullPointerException();
      } else {
         return (ErrorDefinition)this.errorDefsMap.get(errorName);
      }
   }

   public MethodDefinition.TaskSupport getTaskSupport() {
      return this.taskSupport;
   }

   private static Map<String, ErrorDefinition> createErrorMap(Set<ErrorDefinition> errorDefs) {
      Map<String, ErrorDefinition> errorMap = new HashMap();
      Iterator i$ = errorDefs.iterator();

      while(i$.hasNext()) {
         ErrorDefinition def = (ErrorDefinition)i$.next();
         errorMap.put(def.getName(), def);
      }

      return errorMap;
   }

   public String toString() {
      return "Method id: " + this.id.toString() + "\n" + " Input: " + this.input.toString() + "\n" + " Output: " + this.output.toString() + "\n" + " Errors: " + this.errorDefs.toString() + "\n" + " taskSupport: " + this.taskSupport.name();
   }

   public boolean equals(Object obj) {
      if (this == obj) {
         return true;
      } else if (!(obj instanceof MethodDefinition)) {
         return false;
      } else {
         MethodDefinition other = (MethodDefinition)obj;
         return this.getIdentifier().equals(other.getIdentifier()) && this.getInputDefinition().equals(other.getInputDefinition()) && this.getOutputDefinition().equals(other.getOutputDefinition()) && this.getErrorDefinitions().equals(other.getErrorDefinitions()) && this.getTaskSupport() == other.getTaskSupport();
      }
   }

   public int hashCode() {
      int hash = 31 + this.getIdentifier().hashCode();
      hash = hash * 31 + this.getInputDefinition().hashCode();
      hash = hash * 31 + this.getOutputDefinition().hashCode();
      hash = hash * 31 + this.getErrorDefinitions().hashCode();
      hash = hash * 31 + this.getTaskSupport().hashCode();
      return hash;
   }

   public static enum TaskSupport {
      NONE,
      TASK_ENABLED,
      TASK_ONLY;
   }
}
