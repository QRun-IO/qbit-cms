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
import com.kingsrook.qqq.backend.core.model.metadata.fields.ValueTooLongBehavior;


/*******************************************************************************
 ** A folder of photo albums of a site; folders nest.
 **
 ** The physical table name is the configured prefix plus TABLE_NAME (for
 ** example cms_photo_album_folder); possible-value source names on the fields are
 ** logical and get the same prefix when the table is built.
 *******************************************************************************/
public class CmsPhotoAlbumFolder extends QRecordEntity
{
   public static final String TABLE_NAME = "photo_album_folder";

   @QField(isEditable = false, isPrimaryKey = true)
   private Long id;

   @QField(isRequired = true, possibleValueSourceName = "site", label = "Site")
   private Long siteId;

   @QField(possibleValueSourceName = "photo_album_folder", label = "Parent Folder")
   private Long parentId;

   @QField(isRequired = true, maxLength = 100, valueTooLongBehavior = ValueTooLongBehavior.ERROR)
   private String name;

   @QField(isRequired = true, maxLength = 100, valueTooLongBehavior = ValueTooLongBehavior.ERROR)
   private String slug;

   @QField(maxLength = 500, valueTooLongBehavior = ValueTooLongBehavior.ERROR, gridColumns = 12)
   private String description;

   @QField(maxLength = 500, valueTooLongBehavior = ValueTooLongBehavior.ERROR, gridColumns = 12, label = "Folder Image URL")
   private String folderImageUrl;

   @QField(isRequired = true, defaultValue = "false")
   private Boolean isPublished;

   @QField(isRequired = true, defaultValue = "0")
   private Integer sortOrder;

   @QField(maxLength = 255, valueTooLongBehavior = ValueTooLongBehavior.ERROR)
   private String metaTitle;

   @QField(maxLength = 500, valueTooLongBehavior = ValueTooLongBehavior.ERROR)
   private String metaDescription;

   @QField(isEditable = false, dynamicDefaultValueBehavior = DynamicDefaultValueBehavior.CREATE_DATE)
   private Instant createDate;

   @QField(isEditable = false, dynamicDefaultValueBehavior = DynamicDefaultValueBehavior.MODIFY_DATE)
   private Instant modifyDate;



   /*******************************************************************************
    ** Default constructor
    *******************************************************************************/
   public CmsPhotoAlbumFolder()
   {
   }



   /*******************************************************************************
    ** Constructor that takes a QRecord
    *******************************************************************************/
   public CmsPhotoAlbumFolder(QRecord record) throws QException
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
   public CmsPhotoAlbumFolder withId(Long id)
   {
      this.id = id;
      return (this);
   }



   /*******************************************************************************
    ** Getter for siteId
    *******************************************************************************/
   public Long getSiteId()
   {
      return (this.siteId);
   }



   /*******************************************************************************
    ** Setter for siteId
    *******************************************************************************/
   public void setSiteId(Long siteId)
   {
      this.siteId = siteId;
   }



   /*******************************************************************************
    ** Fluent setter for siteId
    *******************************************************************************/
   public CmsPhotoAlbumFolder withSiteId(Long siteId)
   {
      this.siteId = siteId;
      return (this);
   }



   /*******************************************************************************
    ** Getter for parentId
    *******************************************************************************/
   public Long getParentId()
   {
      return (this.parentId);
   }



   /*******************************************************************************
    ** Setter for parentId
    *******************************************************************************/
   public void setParentId(Long parentId)
   {
      this.parentId = parentId;
   }



   /*******************************************************************************
    ** Fluent setter for parentId
    *******************************************************************************/
   public CmsPhotoAlbumFolder withParentId(Long parentId)
   {
      this.parentId = parentId;
      return (this);
   }



   /*******************************************************************************
    ** Getter for name
    *******************************************************************************/
   public String getName()
   {
      return (this.name);
   }



   /*******************************************************************************
    ** Setter for name
    *******************************************************************************/
   public void setName(String name)
   {
      this.name = name;
   }



   /*******************************************************************************
    ** Fluent setter for name
    *******************************************************************************/
   public CmsPhotoAlbumFolder withName(String name)
   {
      this.name = name;
      return (this);
   }



   /*******************************************************************************
    ** Getter for slug
    *******************************************************************************/
   public String getSlug()
   {
      return (this.slug);
   }



   /*******************************************************************************
    ** Setter for slug
    *******************************************************************************/
   public void setSlug(String slug)
   {
      this.slug = slug;
   }



   /*******************************************************************************
    ** Fluent setter for slug
    *******************************************************************************/
   public CmsPhotoAlbumFolder withSlug(String slug)
   {
      this.slug = slug;
      return (this);
   }



   /*******************************************************************************
    ** Getter for description
    *******************************************************************************/
   public String getDescription()
   {
      return (this.description);
   }



   /*******************************************************************************
    ** Setter for description
    *******************************************************************************/
   public void setDescription(String description)
   {
      this.description = description;
   }



   /*******************************************************************************
    ** Fluent setter for description
    *******************************************************************************/
   public CmsPhotoAlbumFolder withDescription(String description)
   {
      this.description = description;
      return (this);
   }



   /*******************************************************************************
    ** Getter for folderImageUrl
    *******************************************************************************/
   public String getFolderImageUrl()
   {
      return (this.folderImageUrl);
   }



   /*******************************************************************************
    ** Setter for folderImageUrl
    *******************************************************************************/
   public void setFolderImageUrl(String folderImageUrl)
   {
      this.folderImageUrl = folderImageUrl;
   }



   /*******************************************************************************
    ** Fluent setter for folderImageUrl
    *******************************************************************************/
   public CmsPhotoAlbumFolder withFolderImageUrl(String folderImageUrl)
   {
      this.folderImageUrl = folderImageUrl;
      return (this);
   }



   /*******************************************************************************
    ** Getter for isPublished
    *******************************************************************************/
   public Boolean getIsPublished()
   {
      return (this.isPublished);
   }



   /*******************************************************************************
    ** Setter for isPublished
    *******************************************************************************/
   public void setIsPublished(Boolean isPublished)
   {
      this.isPublished = isPublished;
   }



   /*******************************************************************************
    ** Fluent setter for isPublished
    *******************************************************************************/
   public CmsPhotoAlbumFolder withIsPublished(Boolean isPublished)
   {
      this.isPublished = isPublished;
      return (this);
   }



   /*******************************************************************************
    ** Getter for sortOrder
    *******************************************************************************/
   public Integer getSortOrder()
   {
      return (this.sortOrder);
   }



   /*******************************************************************************
    ** Setter for sortOrder
    *******************************************************************************/
   public void setSortOrder(Integer sortOrder)
   {
      this.sortOrder = sortOrder;
   }



   /*******************************************************************************
    ** Fluent setter for sortOrder
    *******************************************************************************/
   public CmsPhotoAlbumFolder withSortOrder(Integer sortOrder)
   {
      this.sortOrder = sortOrder;
      return (this);
   }



   /*******************************************************************************
    ** Getter for metaTitle
    *******************************************************************************/
   public String getMetaTitle()
   {
      return (this.metaTitle);
   }



   /*******************************************************************************
    ** Setter for metaTitle
    *******************************************************************************/
   public void setMetaTitle(String metaTitle)
   {
      this.metaTitle = metaTitle;
   }



   /*******************************************************************************
    ** Fluent setter for metaTitle
    *******************************************************************************/
   public CmsPhotoAlbumFolder withMetaTitle(String metaTitle)
   {
      this.metaTitle = metaTitle;
      return (this);
   }



   /*******************************************************************************
    ** Getter for metaDescription
    *******************************************************************************/
   public String getMetaDescription()
   {
      return (this.metaDescription);
   }



   /*******************************************************************************
    ** Setter for metaDescription
    *******************************************************************************/
   public void setMetaDescription(String metaDescription)
   {
      this.metaDescription = metaDescription;
   }



   /*******************************************************************************
    ** Fluent setter for metaDescription
    *******************************************************************************/
   public CmsPhotoAlbumFolder withMetaDescription(String metaDescription)
   {
      this.metaDescription = metaDescription;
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
   public CmsPhotoAlbumFolder withCreateDate(Instant createDate)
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
   public CmsPhotoAlbumFolder withModifyDate(Instant modifyDate)
   {
      this.modifyDate = modifyDate;
      return (this);
   }

}
