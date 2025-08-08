package com.vmware.cis.tagging;

import com.vmware.vapi.bindings.Service;
import com.vmware.vapi.bindings.client.AsyncCallback;
import com.vmware.vapi.bindings.client.InvocationConfig;
import com.vmware.vapi.std.DynamicID;
import java.util.List;

public interface TagAssociation extends Service, TagAssociationTypes {
   void attach(String var1, DynamicID var2);

   void attach(String var1, DynamicID var2, InvocationConfig var3);

   void attach(String var1, DynamicID var2, AsyncCallback<Void> var3);

   void attach(String var1, DynamicID var2, AsyncCallback<Void> var3, InvocationConfig var4);

   TagAssociationTypes.BatchResult attachMultipleTagsToObject(DynamicID var1, List<String> var2);

   TagAssociationTypes.BatchResult attachMultipleTagsToObject(DynamicID var1, List<String> var2, InvocationConfig var3);

   void attachMultipleTagsToObject(DynamicID var1, List<String> var2, AsyncCallback<TagAssociationTypes.BatchResult> var3);

   void attachMultipleTagsToObject(DynamicID var1, List<String> var2, AsyncCallback<TagAssociationTypes.BatchResult> var3, InvocationConfig var4);

   TagAssociationTypes.BatchResult attachTagToMultipleObjects(String var1, List<DynamicID> var2);

   TagAssociationTypes.BatchResult attachTagToMultipleObjects(String var1, List<DynamicID> var2, InvocationConfig var3);

   void attachTagToMultipleObjects(String var1, List<DynamicID> var2, AsyncCallback<TagAssociationTypes.BatchResult> var3);

   void attachTagToMultipleObjects(String var1, List<DynamicID> var2, AsyncCallback<TagAssociationTypes.BatchResult> var3, InvocationConfig var4);

   void detach(String var1, DynamicID var2);

   void detach(String var1, DynamicID var2, InvocationConfig var3);

   void detach(String var1, DynamicID var2, AsyncCallback<Void> var3);

   void detach(String var1, DynamicID var2, AsyncCallback<Void> var3, InvocationConfig var4);

   TagAssociationTypes.BatchResult detachMultipleTagsFromObject(DynamicID var1, List<String> var2);

   TagAssociationTypes.BatchResult detachMultipleTagsFromObject(DynamicID var1, List<String> var2, InvocationConfig var3);

   void detachMultipleTagsFromObject(DynamicID var1, List<String> var2, AsyncCallback<TagAssociationTypes.BatchResult> var3);

   void detachMultipleTagsFromObject(DynamicID var1, List<String> var2, AsyncCallback<TagAssociationTypes.BatchResult> var3, InvocationConfig var4);

   TagAssociationTypes.BatchResult detachTagFromMultipleObjects(String var1, List<DynamicID> var2);

   TagAssociationTypes.BatchResult detachTagFromMultipleObjects(String var1, List<DynamicID> var2, InvocationConfig var3);

   void detachTagFromMultipleObjects(String var1, List<DynamicID> var2, AsyncCallback<TagAssociationTypes.BatchResult> var3);

   void detachTagFromMultipleObjects(String var1, List<DynamicID> var2, AsyncCallback<TagAssociationTypes.BatchResult> var3, InvocationConfig var4);

   List<DynamicID> listAttachedObjects(String var1);

   List<DynamicID> listAttachedObjects(String var1, InvocationConfig var2);

   void listAttachedObjects(String var1, AsyncCallback<List<DynamicID>> var2);

   void listAttachedObjects(String var1, AsyncCallback<List<DynamicID>> var2, InvocationConfig var3);

   List<TagAssociationTypes.TagToObjects> listAttachedObjectsOnTags(List<String> var1);

   List<TagAssociationTypes.TagToObjects> listAttachedObjectsOnTags(List<String> var1, InvocationConfig var2);

   void listAttachedObjectsOnTags(List<String> var1, AsyncCallback<List<TagAssociationTypes.TagToObjects>> var2);

   void listAttachedObjectsOnTags(List<String> var1, AsyncCallback<List<TagAssociationTypes.TagToObjects>> var2, InvocationConfig var3);

   List<String> listAttachedTags(DynamicID var1);

   List<String> listAttachedTags(DynamicID var1, InvocationConfig var2);

   void listAttachedTags(DynamicID var1, AsyncCallback<List<String>> var2);

   void listAttachedTags(DynamicID var1, AsyncCallback<List<String>> var2, InvocationConfig var3);

   List<TagAssociationTypes.ObjectToTags> listAttachedTagsOnObjects(List<DynamicID> var1);

   List<TagAssociationTypes.ObjectToTags> listAttachedTagsOnObjects(List<DynamicID> var1, InvocationConfig var2);

   void listAttachedTagsOnObjects(List<DynamicID> var1, AsyncCallback<List<TagAssociationTypes.ObjectToTags>> var2);

   void listAttachedTagsOnObjects(List<DynamicID> var1, AsyncCallback<List<TagAssociationTypes.ObjectToTags>> var2, InvocationConfig var3);

   List<String> listAttachableTags(DynamicID var1);

   List<String> listAttachableTags(DynamicID var1, InvocationConfig var2);

   void listAttachableTags(DynamicID var1, AsyncCallback<List<String>> var2);

   void listAttachableTags(DynamicID var1, AsyncCallback<List<String>> var2, InvocationConfig var3);
}
