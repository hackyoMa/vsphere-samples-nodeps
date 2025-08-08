package com.vmware.vapi.protocol.server.rpc.http.impl;

import com.vmware.vapi.protocol.server.rpc.http.Filter;
import java.util.Map;

public class FilterImpl implements Filter {
   private static final Filter.Dispatcher[] DEFAULT_DISPATCHERS;
   private Filter.Dispatcher[] _dispatchers;
   private String _path;
   private javax.servlet.Filter _filter;
   private Map<String, String> _params;

   public FilterImpl() {
      this._dispatchers = DEFAULT_DISPATCHERS;
   }

   public Filter.Dispatcher[] getDispatchers() {
      return this._dispatchers;
   }

   public void setDispatchers(Filter.Dispatcher[] dispatchers) {
      this._dispatchers = dispatchers;
   }

   public String getPath() {
      return this._path;
   }

   public void setPath(String path) {
      this._path = path;
   }

   public javax.servlet.Filter getFilter() {
      return this._filter;
   }

   public void setFilter(javax.servlet.Filter filter) {
      this._filter = filter;
   }

   public Map<String, String> getInitParameters() {
      return this._params;
   }

   public void setInitParameters(Map<String, String> params) {
      this._params = params;
   }

   static {
      DEFAULT_DISPATCHERS = new Filter.Dispatcher[]{Filter.Dispatcher.REQUEST};
   }
}
