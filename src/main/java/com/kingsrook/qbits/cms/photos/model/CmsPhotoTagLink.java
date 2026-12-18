/*
 * Copyright (c) 2026 Kingsrook, LLC
 * SPDX-License-Identifier: Apache-2.0
 */

/*
 * Copyright 2026 Kingsrook, LLC
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 *     http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */

package com.kingsrook.qbits.cms.photos.model;


import java.time.Instant;
import com.kingsrook.qqq.backend.core.exceptions.QException;
import com.kingsrook.qqq.backend.core.model.data.QField;
import com.kingsrook.qqq.backend.core.model.data.QRecord;
import com.kingsrook.qqq.backend.core.model.data.QRecordEntity;
import com.kingsrook.qqq.backend.core.model.metadata.fields.DynamicDefaultValueBehavior;


/*******************************************************************************
 ** One tag on one photo.
 **
 ** The physical table name is the configured prefix plus TABLE_NAME (for
 ** example cms_photo_tag_int); possible-value source names on the fields are
 ** logical and get the same prefix when the table is built.
 *******************************************************************************/
public class CmsPhotoTagLink extends QRecordEntity
{
   public static final String TABLE_NAME = "photo_tag_int";

   @QField(isEditable = false, isPrimaryKey = true)
   private Long id;

   @QField(isRequired = true, possibleValueSourceName = "photo", label = "Photo")
   private Long photoId;

   @QField(isRequired = true, possibleValueSourceName = "photo_tag", label = "Photo Tag")
   private Long photoTagId;

   @QField(isEditable = false, dynamicDefaultValueBehavior = DynamicDefaultValueBehavior.CREATE_DATE)
   private Instant createDate;

   @QField(isEditable = false, dynamicDefaultValueBehavior = DynamicDefaultValueBehavior.MODIFY_DATE)
   private Instant modifyDate;



   /*******************************************************************************
    ** Default constructor
    *******************************************************************************/
   public CmsPhotoTagLink()
   {
   }



   /*******************************************************************************
    ** Constructor that takes a QRecord
    *******************************************************************************/
   public CmsPhotoTagLink(QRecord record) throws QException
   {
      populateFromQRecord(record);
   }



   /*******************************************************************************
    ** Getter for id
    *******************************************************************************/
   public Long getId()
   {
      return (this.id);
   }



   /*******************************************************************************
    ** Setter for id
    *******************************************************************************/
   public void setId(Long id)
   {
      this.id = id;
   }



   /*******************************************************************************
    ** Fluent setter for id
    *******************************************************************************/
   public CmsPhotoTagLink withId(Long id)
   {
      this.id = id;
      return (this);
   }



   /*******************************************************************************
    ** Getter for photoId
    *******************************************************************************/
   public Long getPhotoId()
   {
      return (this.photoId);
   }



   /*******************************************************************************
    ** Setter for photoId
    *******************************************************************************/
   public void setPhotoId(Long photoId)
   {
      this.photoId = photoId;
   }



   /*******************************************************************************
    ** Fluent setter for photoId
    *******************************************************************************/
   public CmsPhotoTagLink withPhotoId(Long photoId)
   {
      this.photoId = photoId;
      return (this);
   }



   /*******************************************************************************
    ** Getter for photoTagId
    *******************************************************************************/
   public Long getPhotoTagId()
   {
      return (this.photoTagId);
   }



   /*******************************************************************************
    ** Setter for photoTagId
    *******************************************************************************/
   public void setPhotoTagId(Long photoTagId)
   {
      this.photoTagId = photoTagId;
   }



   /*******************************************************************************
    ** Fluent setter for photoTagId
    *******************************************************************************/
   public CmsPhotoTagLink withPhotoTagId(Long photoTagId)
   {
      this.photoTagId = photoTagId;
      return (this);
   }



   /*******************************************************************************
    ** Getter for createDate
    *******************************************************************************/
   public Instant getCreateDate()
   {
      return (this.createDate);
   }



   /*******************************************************************************
    ** Setter for createDate
    *******************************************************************************/
   public void setCreateDate(Instant createDate)
   {
      this.createDate = createDate;
   }



   /*******************************************************************************
    ** Fluent setter for createDate
    *******************************************************************************/
   public CmsPhotoTagLink withCreateDate(Instant createDate)
   {
      this.createDate = createDate;
      return (this);
   }



   /*******************************************************************************
    ** Getter for modifyDate
    *******************************************************************************/
   public Instant getModifyDate()
   {
      return (this.modifyDate);
   }



   /*******************************************************************************
    ** Setter for modifyDate
    *******************************************************************************/
   public void setModifyDate(Instant modifyDate)
   {
      this.modifyDate = modifyDate;
   }



   /*******************************************************************************
    ** Fluent setter for modifyDate
    *******************************************************************************/
   public CmsPhotoTagLink withModifyDate(Instant modifyDate)
   {
      this.modifyDate = modifyDate;
      return (this);
   }

}
