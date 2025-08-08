package com.vmware.vapi.internal.diagnostics;

import java.lang.management.ManagementFactory;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map.Entry;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import java.util.concurrent.atomic.AtomicLong;
import javax.management.Attribute;
import javax.management.AttributeList;
import javax.management.AttributeNotFoundException;
import javax.management.DynamicMBean;
import javax.management.InvalidAttributeValueException;
import javax.management.MBeanAttributeInfo;
import javax.management.MBeanConstructorInfo;
import javax.management.MBeanException;
import javax.management.MBeanInfo;
import javax.management.MBeanNotificationInfo;
import javax.management.MBeanOperationInfo;
import javax.management.MBeanServer;
import javax.management.MalformedObjectNameException;
import javax.management.ObjectName;
import javax.management.ReflectionException;
import org.apache.commons.lang.Validate;
import org.apache.commons.lang.time.StopWatch;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public final class DiagnosticsManager implements DynamicMBean {
   private static final Logger logger = LoggerFactory.getLogger(DiagnosticsManager.class);
   private static final String ROOT_COMPONENT = "com.vmware.vapi";
   private static final String OBJECT_FORMAT = "com.vmware.vapi:type=%s,id=%s";
   private final ConcurrentMap<String, AtomicLong> counters;
   private final List<AtomicLong> stopwatchSamples;
   private final DiagnosticsKey key;
   private int samples = 1;

   public static DiagnosticsManager createAndExport(DiagnosticsKey diagnosticsKey) {
      Validate.notNull(diagnosticsKey);
      DiagnosticsManager bean = new DiagnosticsManager(diagnosticsKey);
      MBeanServer server = ManagementFactory.getPlatformMBeanServer();

      try {
         ObjectName name = createObjectName(bean);
         server.registerMBean(bean, name);
      } catch (Exception var5) {
         logger.warn((String)String.format("Could not export diagnostics JMX bean '%s'", diagnosticsKey), (Throwable)var5);
      }

      return bean;
   }

   private DiagnosticsManager(DiagnosticsKey diagnosticsKey) {
      this.key = diagnosticsKey;
      this.counters = new ConcurrentHashMap();
      String[] arr$ = this.key.getComponentCounters();
      int len$ = arr$.length;

      for(int i$ = 0; i$ < len$; ++i$) {
         String counter = arr$[i$];
         this.counters.put(counter, new AtomicLong(0L));
      }

      this.stopwatchSamples = new ArrayList();
   }

   public void setSamples(int samples) {
      this.samples = samples;
   }

   public void increment(String counter) {
      if (this.counters.containsKey(counter)) {
         AtomicLong val = (AtomicLong)this.counters.get(counter);
         val.addAndGet(1L);
      }

   }

   public void decrement(String counter) {
      if (!this.counters.containsKey(counter)) {
         logger.error("Unable to find counter " + counter);
      } else {
         AtomicLong val = (AtomicLong)this.counters.get(counter);
         val.addAndGet(-1L);
      }

   }

   private synchronized AtomicLong getAverageTime() {
      long totalTime = 0L;

      AtomicLong time;
      for(Iterator i$ = this.stopwatchSamples.iterator(); i$.hasNext(); totalTime += time.get()) {
         time = (AtomicLong)i$.next();
      }

      return new AtomicLong(totalTime / (long)this.stopwatchSamples.size());
   }

   private synchronized void addSample(AtomicLong sample) {
      if (this.stopwatchSamples.size() == this.samples) {
         this.stopwatchSamples.remove(0);
      }

      this.stopwatchSamples.add(sample);
   }

   public StopWatch createStopWatch(final String key) {
      return new StopWatch() {
         public void stop() {
            AtomicLong elapsedTime = new AtomicLong(this.getTime());
            DiagnosticsManager.this.addSample(elapsedTime);
            DiagnosticsManager.this.counters.put(key, DiagnosticsManager.this.getAverageTime());
            this.reset();
         }
      };
   }

   public Object getAttribute(String counter) throws AttributeNotFoundException, MBeanException, ReflectionException {
      return this.counters.get(counter);
   }

   public AttributeList getAttributes(String[] keys) {
      AttributeList list = new AttributeList();
      String[] arr$ = keys;
      int len$ = keys.length;

      for(int i$ = 0; i$ < len$; ++i$) {
         String key = arr$[i$];
         list.add(new Attribute(key, this.counters.get(key)));
      }

      return list;
   }

   public MBeanInfo getMBeanInfo() {
      List<MBeanAttributeInfo> mbeanAttributes = new ArrayList();
      Iterator i$ = this.counters.entrySet().iterator();

      while(i$.hasNext()) {
         Entry<String, AtomicLong> entry = (Entry)i$.next();
         String id = (String)entry.getKey();
         MBeanAttributeInfo mbai = new MBeanAttributeInfo(id, ((AtomicLong)entry.getValue()).getClass().getName(), id, true, false, false);
         mbeanAttributes.add(mbai);
      }

      return new MBeanInfo(this.getClass().getName(), this.key.getComponentId(), (MBeanAttributeInfo[])mbeanAttributes.toArray(new MBeanAttributeInfo[0]), (MBeanConstructorInfo[])null, (MBeanOperationInfo[])null, (MBeanNotificationInfo[])null);
   }

   public Object invoke(String arg0, Object[] arg1, String[] arg2) throws MBeanException, ReflectionException {
      return this.getAttributes(new String[0]);
   }

   public void setAttribute(Attribute arg0) throws AttributeNotFoundException, InvalidAttributeValueException, MBeanException, ReflectionException {
   }

   public AttributeList setAttributes(AttributeList arg0) {
      return new AttributeList();
   }

   private static ObjectName createObjectName(DiagnosticsManager bean) throws MalformedObjectNameException {
      String objectName = String.format("com.vmware.vapi:type=%s,id=%s", bean.key.getComponentId(), System.identityHashCode(bean));
      return new ObjectName(objectName);
   }
}
