package com.vmware.vapi.internal.util;

import com.vmware.vapi.bindings.server.InvocationContext;

public class TaskUtil {
   public static final String TASK = "$task";

   public static boolean isTaskInvocation(InvocationContext ctx) {
      return ctx.isTask();
   }

   public static boolean isTaskInvocation(String methodName) {
      return methodName.endsWith("$task");
   }
}
