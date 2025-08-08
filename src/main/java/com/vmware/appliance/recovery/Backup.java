package com.vmware.appliance.recovery;

import com.vmware.vapi.bindings.Service;
import com.vmware.vapi.bindings.client.AsyncCallback;
import com.vmware.vapi.bindings.client.InvocationConfig;

public interface Backup extends Service, BackupTypes {
   BackupTypes.ReturnResult validate(BackupTypes.BackupRequest var1);

   BackupTypes.ReturnResult validate(BackupTypes.BackupRequest var1, InvocationConfig var2);

   void validate(BackupTypes.BackupRequest var1, AsyncCallback<BackupTypes.ReturnResult> var2);

   void validate(BackupTypes.BackupRequest var1, AsyncCallback<BackupTypes.ReturnResult> var2, InvocationConfig var3);
}
