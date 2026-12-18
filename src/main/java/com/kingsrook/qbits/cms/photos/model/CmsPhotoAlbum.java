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


import java.math.BigDecimal;
import java.time.Instant;
import com.kingsrook.qqq.backend.core.exceptions.QException;
import com.kingsrook.qqq.backend.core.model.data.QField;
import com.kingsrook.qqq.backend.core.model.data.QRecord;
import com.kingsrook.qqq.backend.core.model.data.QRecordEntity;
import com.kingsrook.qqq.backend.core.model.metadata.fields.DynamicDefaultValueBehavior;
import com.kingsrook.qqq.backend.core.model.metadata.fields.ValueTooLongBehavior;


/*******************************************************************************
 ** An album of photos of a site, optionally in a folder and optionally
 ** belonging to a project or a project update.
 **
 ** The physical table name is the configured prefix plus TABLE_NAME (for
 ** example cms_photo_album); possible-value source names on the fields are
 ** logical and get the same prefix when the table is built.
 *******************************************************************************/
public class CmsPhotoAlbum extends QRecordEntity
{
   public static final String TABLE_NAME = "photo_album";

   @QField(isEditable = false, isPrimaryKey = true)
   private Long id;

   @QField(isRequired = true, possibleValueSourceName = "site", label = "Site")
   private Long siteId;

   @QField(possibleValueSourceName = "photo_album_folder", label = "Folder")
   private Long photoAlbumFolderId;

   @QField(possibleValueSourceName = "project", label = "Project")
   private Long projectId;

   @QField(possibleValueSourceName = "project_update", label = "Project Update")
   private Long projectUpdateId;

   @QField(isRequired = true, maxLength = 100, valueTooLongBehavior = ValueTooLongBehavior.ERROR)
   private String name;

   @QField(isRequired = true, maxLength = 40, valueTooLongBehavior = ValueTooLongBehavior.ERROR)
   private String shortName;

   @QField(isRequired = true, maxLength = 100, valueTooLongBehavior = ValueTooLongBehavior.ERROR)
   private String slug;

   @QField(maxLength = 200, valueTooLongBehavior = ValueTooLongBehavior.ERROR)
   private String title;

   @QField(maxLength = 1000, valueTooLongBehavior = ValueTooLongBehavior.ERROR, gridColumns = 12)
   private String description;

   @QField(possibleValueSourceName = "photo", label = "Cover Photo")
   private Long coverPhotoId;

   @QField(maxLength = 500, valueTooLongBehavior = ValueTooLongBehavior.ERROR, gridColumns = 12, label = "Cover Image URL")
   private String coverImageUrl;

   @QField(isRequired = true, defaultValue = "false")
   private Boolean isPublished;

   @QField
   private Instant publishDate;

   @QField(isRequired = true, defaultValue = "0")
   private Integer sortOrder;

   @QField(maxLength = 200, valueTooLongBehavior = ValueTooLongBehavior.ERROR)
   private String location;

   @QField(label = "Latitude")
   private BigDecimal locationLatitude;

   @QField(label = "Longitude")
   private BigDecimal locationLongitude;

   @QField
   private Instant albumDate;

   @QField
   private Instant albumEndDate;

   @QField(maxLength = 100, valueTooLongBehavior = ValueTooLongBehavior.ERROR)
   private String primaryCamera;

   @QField(maxLength = 100, valueTooLongBehavior = ValueTooLongBehavior.ERROR)
   private String primaryLens;

   @QField(maxLength = 100, valueTooLongBehavior = ValueTooLongBehavior.ERROR)
   private String weather;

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
   public CmsPhotoAlbum()
   {
   }



   /*******************************************************************************
    ** Constructor that takes a QRecord
    *******************************************************************************/
   public CmsPhotoAlbum(QRecord record) throws QException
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
   public CmsPhotoAlbum withId(Long id)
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
   public CmsPhotoAlbum withSiteId(Long siteId)
   {
      this.siteId = siteId;
      return (this);
   }



   /*******************************************************************************
    ** Getter for photoAlbumFolderId
    *******************************************************************************/
   public Long getPhotoAlbumFolderId()
   {
      return (this.photoAlbumFolderId);
   }



   /*******************************************************************************
    ** Setter for photoAlbumFolderId
    *******************************************************************************/
   public void setPhotoAlbumFolderId(Long photoAlbumFolderId)
   {
      this.photoAlbumFolderId = photoAlbumFolderId;
   }



   /*******************************************************************************
    ** Fluent setter for photoAlbumFolderId
    *******************************************************************************/
   public CmsPhotoAlbum withPhotoAlbumFolderId(Long photoAlbumFolderId)
   {
      this.photoAlbumFolderId = photoAlbumFolderId;
      return (this);
   }



   /*******************************************************************************
    ** Getter for projectId
    *******************************************************************************/
   public Long getProjectId()
   {
      return (this.projectId);
   }



   /*******************************************************************************
    ** Setter for projectId
    *******************************************************************************/
   public void setProjectId(Long projectId)
   {
      this.projectId = projectId;
   }



   /*******************************************************************************
    ** Fluent setter for projectId
    *******************************************************************************/
   public CmsPhotoAlbum withProjectId(Long projectId)
   {
      this.projectId = projectId;
      return (this);
   }



   /*******************************************************************************
    ** Getter for projectUpdateId
    *******************************************************************************/
   public Long getProjectUpdateId()
   {
      return (this.projectUpdateId);
   }



   /*******************************************************************************
    ** Setter for projectUpdateId
    *******************************************************************************/
   public void setProjectUpdateId(Long projectUpdateId)
   {
      this.projectUpdateId = projectUpdateId;
   }



   /*******************************************************************************
    ** Fluent setter for projectUpdateId
    *******************************************************************************/
   public CmsPhotoAlbum withProjectUpdateId(Long projectUpdateId)
   {
      this.projectUpdateId = projectUpdateId;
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
   public CmsPhotoAlbum withName(String name)
   {
      this.name = name;
      return (this);
   }



   /*******************************************************************************
    ** Getter for shortName
    *******************************************************************************/
   public String getShortName()
   {
      return (this.shortName);
   }



   /*******************************************************************************
    ** Setter for shortName
    *******************************************************************************/
   public void setShortName(String shortName)
   {
      this.shortName = shortName;
   }



   /*******************************************************************************
    ** Fluent setter for shortName
    *******************************************************************************/
   public CmsPhotoAlbum withShortName(String shortName)
   {
      this.shortName = shortName;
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
   public CmsPhotoAlbum withSlug(String slug)
   {
      this.slug = slug;
      return (this);
   }



   /*******************************************************************************
    ** Getter for title
    *******************************************************************************/
   public String getTitle()
   {
      return (this.title);
   }



   /*******************************************************************************
    ** Setter for title
    *******************************************************************************/
   public void setTitle(String title)
   {
      this.title = title;
   }



   /*******************************************************************************
    ** Fluent setter for title
    *******************************************************************************/
   public CmsPhotoAlbum withTitle(String title)
   {
      this.title = title;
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
   public CmsPhotoAlbum withDescription(String description)
   {
      this.description = description;
      return (this);
   }



   /*******************************************************************************
    ** Getter for coverPhotoId
    *******************************************************************************/
   public Long getCoverPhotoId()
   {
      return (this.coverPhotoId);
   }



   /*******************************************************************************
    ** Setter for coverPhotoId
    *******************************************************************************/
   public void setCoverPhotoId(Long coverPhotoId)
   {
      this.coverPhotoId = coverPhotoId;
   }



   /*******************************************************************************
    ** Fluent setter for coverPhotoId
    *******************************************************************************/
   public CmsPhotoAlbum withCoverPhotoId(Long coverPhotoId)
   {
      this.coverPhotoId = coverPhotoId;
      return (this);
   }



   /*******************************************************************************
    ** Getter for coverImageUrl
    *******************************************************************************/
   public String getCoverImageUrl()
   {
      return (this.coverImageUrl);
   }



   /*******************************************************************************
    ** Setter for coverImageUrl
    *******************************************************************************/
   public void setCoverImageUrl(String coverImageUrl)
   {
      this.coverImageUrl = coverImageUrl;
   }



   /*******************************************************************************
    ** Fluent setter for coverImageUrl
    *******************************************************************************/
   public CmsPhotoAlbum withCoverImageUrl(String coverImageUrl)
   {
      this.coverImageUrl = coverImageUrl;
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
   public CmsPhotoAlbum withIsPublished(Boolean isPublished)
   {
      this.isPublished = isPublished;
      return (this);
   }



   /*******************************************************************************
    ** Getter for publishDate
    *******************************************************************************/
   public Instant getPublishDate()
   {
      return (this.publishDate);
   }



   /*******************************************************************************
    ** Setter for publishDate
    *******************************************************************************/
   public void setPublishDate(Instant publishDate)
   {
      this.publishDate = publishDate;
   }



   /*******************************************************************************
    ** Fluent setter for publishDate
    *******************************************************************************/
   public CmsPhotoAlbum withPublishDate(Instant publishDate)
   {
      this.publishDate = publishDate;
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
   public CmsPhotoAlbum withSortOrder(Integer sortOrder)
   {
      this.sortOrder = sortOrder;
      return (this);
   }



   /*******************************************************************************
    ** Getter for location
    *******************************************************************************/
   public String getLocation()
   {
      return (this.location);
   }



   /*******************************************************************************
    ** Setter for location
    *******************************************************************************/
   public void setLocation(String location)
   {
      this.location = location;
   }



   /*******************************************************************************
    ** Fluent setter for location
    *******************************************************************************/
   public CmsPhotoAlbum withLocation(String location)
   {
      this.location = location;
      return (this);
   }



   /*******************************************************************************
    ** Getter for locationLatitude
    *******************************************************************************/
   public BigDecimal getLocationLatitude()
   {
      return (this.locationLatitude);
   }



   /*******************************************************************************
    ** Setter for locationLatitude
    *******************************************************************************/
   public void setLocationLatitude(BigDecimal locationLatitude)
   {
      this.locationLatitude = locationLatitude;
   }



   /*******************************************************************************
    ** Fluent setter for locationLatitude
    *******************************************************************************/
   public CmsPhotoAlbum withLocationLatitude(BigDecimal locationLatitude)
   {
      this.locationLatitude = locationLatitude;
      return (this);
   }



   /*******************************************************************************
    ** Getter for locationLongitude
    *******************************************************************************/
   public BigDecimal getLocationLongitude()
   {
      return (this.locationLongitude);
   }



   /*******************************************************************************
    ** Setter for locationLongitude
    *******************************************************************************/
   public void setLocationLongitude(BigDecimal locationLongitude)
   {
      this.locationLongitude = locationLongitude;
   }



   /*******************************************************************************
    ** Fluent setter for locationLongitude
    *******************************************************************************/
   public CmsPhotoAlbum withLocationLongitude(BigDecimal locationLongitude)
   {
      this.locationLongitude = locationLongitude;
      return (this);
   }



   /*******************************************************************************
    ** Getter for albumDate
    *******************************************************************************/
   public Instant getAlbumDate()
   {
      return (this.albumDate);
   }



   /*******************************************************************************
    ** Setter for albumDate
    *******************************************************************************/
   public void setAlbumDate(Instant albumDate)
   {
      this.albumDate = albumDate;
   }



   /*******************************************************************************
    ** Fluent setter for albumDate
    *******************************************************************************/
   public CmsPhotoAlbum withAlbumDate(Instant albumDate)
   {
      this.albumDate = albumDate;
      return (this);
   }



   /*******************************************************************************
    ** Getter for albumEndDate
    *******************************************************************************/
   public Instant getAlbumEndDate()
   {
      return (this.albumEndDate);
   }



   /*******************************************************************************
    ** Setter for albumEndDate
    *******************************************************************************/
   public void setAlbumEndDate(Instant albumEndDate)
   {
      this.albumEndDate = albumEndDate;
   }



   /*******************************************************************************
    ** Fluent setter for albumEndDate
    *******************************************************************************/
   public CmsPhotoAlbum withAlbumEndDate(Instant albumEndDate)
   {
      this.albumEndDate = albumEndDate;
      return (this);
   }



   /*******************************************************************************
    ** Getter for primaryCamera
    *******************************************************************************/
   public String getPrimaryCamera()
   {
      return (this.primaryCamera);
   }



   /*******************************************************************************
    ** Setter for primaryCamera
    *******************************************************************************/
   public void setPrimaryCamera(String primaryCamera)
   {
      this.primaryCamera = primaryCamera;
   }



   /*******************************************************************************
    ** Fluent setter for primaryCamera
    *******************************************************************************/
   public CmsPhotoAlbum withPrimaryCamera(String primaryCamera)
   {
      this.primaryCamera = primaryCamera;
      return (this);
   }



   /*******************************************************************************
    ** Getter for primaryLens
    *******************************************************************************/
   public String getPrimaryLens()
   {
      return (this.primaryLens);
   }



   /*******************************************************************************
    ** Setter for primaryLens
    *******************************************************************************/
   public void setPrimaryLens(String primaryLens)
   {
      this.primaryLens = primaryLens;
   }



   /*******************************************************************************
    ** Fluent setter for primaryLens
    *******************************************************************************/
   public CmsPhotoAlbum withPrimaryLens(String primaryLens)
   {
      this.primaryLens = primaryLens;
      return (this);
   }



   /*******************************************************************************
    ** Getter for weather
    *******************************************************************************/
   public String getWeather()
   {
      return (this.weather);
   }



   /*******************************************************************************
    ** Setter for weather
    *******************************************************************************/
   public void setWeather(String weather)
   {
      this.weather = weather;
   }



   /*******************************************************************************
    ** Fluent setter for weather
    *******************************************************************************/
   public CmsPhotoAlbum withWeather(String weather)
   {
      this.weather = weather;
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
   public CmsPhotoAlbum withMetaTitle(String metaTitle)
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
   public CmsPhotoAlbum withMetaDescription(String metaDescription)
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
   public CmsPhotoAlbum withCreateDate(Instant createDate)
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
   public CmsPhotoAlbum withModifyDate(Instant modifyDate)
   {
      this.modifyDate = modifyDate;
      return (this);
   }

}
