package com.vmware.vcenter.deployment;

import com.vmware.vapi.bindings.Service;
import com.vmware.vapi.bindings.client.AsyncCallback;
import com.vmware.vapi.bindings.client.InvocationConfig;

public interface Question extends Service, QuestionTypes {
   QuestionTypes.Info get();

   QuestionTypes.Info get(InvocationConfig var1);

   void get(AsyncCallback<QuestionTypes.Info> var1);

   void get(AsyncCallback<QuestionTypes.Info> var1, InvocationConfig var2);

   void answer(QuestionTypes.AnswerSpec var1);

   void answer(QuestionTypes.AnswerSpec var1, InvocationConfig var2);

   void answer(QuestionTypes.AnswerSpec var1, AsyncCallback<Void> var2);

   void answer(QuestionTypes.AnswerSpec var1, AsyncCallback<Void> var2, InvocationConfig var3);
}
