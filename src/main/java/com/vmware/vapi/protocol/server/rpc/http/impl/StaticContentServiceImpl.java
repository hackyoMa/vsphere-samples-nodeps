package com.vmware.vapi.protocol.server.rpc.http.impl;

import com.vmware.vapi.protocol.server.rpc.http.StaticContentService;
import java.io.File;
import java.io.IOException;
import java.util.Map;
import javax.servlet.Servlet;
import org.springframework.core.io.Resource;

public class StaticContentServiceImpl extends ServiceImpl implements StaticContentService {
   private Resource _contentBase;
   private String _contentBasePath;
   private boolean _dirListing;

   public void setInitParameters(Map<String, String> params) {
      throw new UnsupportedOperationException("Setting init parameters is not allowed");
   }

   public void setServlet(Servlet servlet) {
      throw new UnsupportedOperationException("Setting servlet instance is not allowed");
   }

   public void setContentBase(Resource contentBase) throws IOException {
      File baseFile = contentBase.getFile();
      if (!baseFile.isDirectory()) {
         throw new IOException("contentBase should denote a directory");
      } else {
         this._contentBasePath = baseFile.getAbsolutePath();
         this._contentBase = contentBase;
      }
   }

   public Resource getContentBase() {
      return this._contentBase;
   }

   public String getContentBasePath() {
      return this._contentBasePath;
   }

   public void setDirListing(boolean dirListing) {
      this._dirListing = dirListing;
   }

   public boolean getDirListing() {
      return this._dirListing;
   }
}
