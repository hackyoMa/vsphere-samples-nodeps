package vmware.samples.common.vim.helpers;

import com.vmware.vim25.InvalidCollectorVersionFaultMsg;
import com.vmware.vim25.InvalidPropertyFaultMsg;
import com.vmware.vim25.LocalizedMethodFault;
import com.vmware.vim25.ManagedObjectReference;
import com.vmware.vim25.ObjectSpec;
import com.vmware.vim25.ObjectUpdate;
import com.vmware.vim25.ObjectUpdateKind;
import com.vmware.vim25.PropertyChange;
import com.vmware.vim25.PropertyChangeOp;
import com.vmware.vim25.PropertyFilterSpec;
import com.vmware.vim25.PropertyFilterUpdate;
import com.vmware.vim25.PropertySpec;
import com.vmware.vim25.RuntimeFaultFaultMsg;
import com.vmware.vim25.ServiceContent;
import com.vmware.vim25.TaskInfoState;
import com.vmware.vim25.UpdateSet;
import com.vmware.vim25.VimPortType;
import com.vmware.vim25.WaitOptions;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;

public class WaitForValues {
   private final VimPortType vimPort;
   private final ServiceContent serviceContent;

   public WaitForValues(VimPortType vimPort, ServiceContent serviceContent) {
      this.vimPort = vimPort;
      this.serviceContent = serviceContent;
   }

   public boolean getTaskResultAfterDone(ManagedObjectReference task) throws InvalidPropertyFaultMsg, RuntimeFaultFaultMsg, InvalidCollectorVersionFaultMsg {
      boolean retVal = false;
      Object[] result = this.wait(task, new String[]{"info.state", "info.error"}, new String[]{"state"}, new Object[][]{{TaskInfoState.SUCCESS, TaskInfoState.ERROR}});
      if (result[0].equals(TaskInfoState.SUCCESS)) {
         retVal = true;
      }

      if (result[1] instanceof LocalizedMethodFault) {
         throw new RuntimeException(((LocalizedMethodFault)result[1]).getLocalizedMessage());
      } else {
         return retVal;
      }
   }

   public Object[] wait(ManagedObjectReference objmor, String[] filterProps, String[] endWaitProps, Object[][] expectedVals) throws InvalidPropertyFaultMsg, RuntimeFaultFaultMsg, InvalidCollectorVersionFaultMsg {
      String version = "";
      Object[] endVals = new Object[endWaitProps.length];
      Object[] filterVals = new Object[filterProps.length];
      PropertyFilterSpec spec = this.propertyFilterSpec(objmor, filterProps);
      ManagedObjectReference filterSpecRef = this.vimPort.createFilter(this.serviceContent.getPropertyCollector(), spec, true);
      boolean reached = false;
      UpdateSet updateset = null;
      List<PropertyFilterUpdate> filtupary = null;
      List<ObjectUpdate> objupary = null;
      List propchgary = null;

      while(true) {
         do {
            do {
               if (reached) {
                  this.vimPort.destroyPropertyFilter(filterSpecRef);
                  return filterVals;
               }

               updateset = this.vimPort.waitForUpdatesEx(this.serviceContent.getPropertyCollector(), version, new WaitOptions());
            } while(updateset == null);
         } while(updateset.getFilterSet() == null);

         version = updateset.getVersion();
         filtupary = updateset.getFilterSet();
         Iterator expctdval = filtupary.iterator();

         label66:
         while(expctdval.hasNext()) {
            PropertyFilterUpdate filtup = (PropertyFilterUpdate)expctdval.next();
            objupary = filtup.getObjectSet();
            Iterator var17 = objupary.iterator();

            while(true) {
               ObjectUpdate objup;
               do {
                  if (!var17.hasNext()) {
                     continue label66;
                  }

                  objup = (ObjectUpdate)var17.next();
               } while(objup.getKind() != ObjectUpdateKind.MODIFY && objup.getKind() != ObjectUpdateKind.ENTER && objup.getKind() != ObjectUpdateKind.LEAVE);

               propchgary = objup.getChangeSet();
               Iterator var19 = propchgary.iterator();

               while(var19.hasNext()) {
                  PropertyChange propchg = (PropertyChange)var19.next();
                  this.updateValues(endWaitProps, endVals, propchg);
                  this.updateValues(filterProps, filterVals, propchg);
               }
            }
         }

         for(int chgi = 0; chgi < endVals.length && !reached; ++chgi) {
            for(int vali = 0; vali < expectedVals[chgi].length && !reached; ++vali) {
               Object expctdval1 = expectedVals[chgi][vali];
               reached = expctdval1.equals(endVals[chgi]) || reached;
            }
         }
      }
   }

   private PropertyFilterSpec propertyFilterSpec(ManagedObjectReference objmor, String[] filterProps) {
      PropertyFilterSpec spec = new PropertyFilterSpec();
      ObjectSpec oSpec = new ObjectSpec();
      oSpec.setObj(objmor);
      oSpec.setSkip(Boolean.FALSE);
      spec.getObjectSet().add(oSpec);
      PropertySpec pSpec = new PropertySpec();
      pSpec.getPathSet().addAll(Arrays.asList(filterProps));
      pSpec.setType(objmor.getType());
      spec.getPropSet().add(pSpec);
      return spec;
   }

   private void updateValues(String[] props, Object[] vals, PropertyChange propchg) {
      for(int findi = 0; findi < props.length; ++findi) {
         if (propchg.getName().lastIndexOf(props[findi]) >= 0) {
            if (propchg.getOp() == PropertyChangeOp.REMOVE) {
               vals[findi] = "";
            } else {
               vals[findi] = propchg.getVal();
            }
         }
      }

   }
}
