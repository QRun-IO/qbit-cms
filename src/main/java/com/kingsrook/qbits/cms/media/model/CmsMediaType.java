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

package com.kingsrook.qbits.cms.media.model;


import java.time.Instant;
import com.kingsrook.qqq.backend.core.exceptions.QException;
import com.kingsrook.qqq.backend.core.model.data.QField;
import com.kingsrook.qqq.backend.core.model.data.QRecord;
import com.kingsrook.qqq.backend.core.model.data.QRecordEntity;
import com.kingsrook.qqq.backend.core.model.metadata.fields.DisplayFormat;
import com.kingsrook.qqq.backend.core.model.metadata.fields.DynamicDefaultValueBehavior;
import com.kingsrook.qqq.backend.core.model.metadata.fields.ValueTooLongBehavior;


/*******************************************************************************
 ** A kind of media file (image, video, document) with its upload rules,
 ** rendition settings, required text and cache and storage settings.
 **
 ** The physical table name is the configured prefix plus TABLE_NAME (for
 ** example cms_media_type); possible-value source names on the fields are
 ** logical and get the same prefix when the table is built.
 *******************************************************************************/
public class CmsMediaType extends QRecordEntity
{
   public static final String TABLE_NAME = "media_type";

   @QField(isEditable = false, isPrimaryKey = true)
   private Long id;

   @QField(isRequired = true, maxLength = 100, valueTooLongBehavior = ValueTooLongBehavior.ERROR)
   private String name;

   @QField(isRequired = true, maxLength = 50, valueTooLongBehavior = ValueTooLongBehavior.ERROR)
   private String code;

   @QField(maxLength = 500, valueTooLongBehavior = ValueTooLongBehavior.TRUNCATE)
   private String description;

   @QField(isRequired = true, defaultValue = "true")
   private Boolean isActive;

   @QField(isRequired = true, defaultValue = "0")
   private Integer sortOrder;

   @QField(maxLength = 1000, valueTooLongBehavior = ValueTooLongBehavior.ERROR, label = "Allowed MIME types")
   private String allowedMimeTypes;

   @QField(maxLength = 500, valueTooLongBehavior = ValueTooLongBehavior.ERROR, label = "Allowed file extensions")
   private String allowedExtensions;

   @QField(displayFormat = DisplayFormat.COMMAS, label = "Max file size (MB)")
   private Integer maxFileSizeMb;

   @QField(isRequired = true, defaultValue = "true", label = "Generate thumbnail")
   private Boolean thumbnailEnabled;

   @QField(label = "Thumbnail width (px)")
   private Integer thumbnailWidth;

   @QField(isRequired = true, maxLength = 10, defaultValue = "JPEG", possibleValueSourceName = "media_rendition_format", label = "Thumbnail format")
   private String thumbnailFormat;

   @QField(label = "Thumbnail quality (1-100)")
   private Integer thumbnailQuality;

   @QField(isRequired = true, defaultValue = "true", label = "Generate gallery image")
   private Boolean galleryEnabled;

   @QField(label = "Gallery width (px)")
   private Integer galleryWidth;

   @QField(isRequired = true, maxLength = 10, defaultValue = "JPEG", possibleValueSourceName = "media_rendition_format", label = "Gallery format")
   private String galleryFormat;

   @QField(label = "Gallery quality (1-100)")
   private Integer galleryQuality;

   @QField(isRequired = true, defaultValue = "true", label = "Generate slideshow image")
   private Boolean slideshowEnabled;

   @QField(label = "Slideshow width (px)")
   private Integer slideshowWidth;

   @QField(isRequired = true, maxLength = 10, defaultValue = "JPEG", possibleValueSourceName = "media_rendition_format", label = "Slideshow format")
   private String slideshowFormat;

   @QField(label = "Slideshow quality (1-100)")
   private Integer slideshowQuality;

   @QField(isRequired = true, defaultValue = "false", label = "Strip EXIF / GPS on upload")
   private Boolean stripMetadata;

   @QField(isRequired = true, defaultValue = "false", label = "Require alt text")
   private Boolean requireAltText;

   @QField(isRequired = true, defaultValue = "false", label = "Require caption")
   private Boolean requireCaption;

   @QField(maxLength = 500, valueTooLongBehavior = ValueTooLongBehavior.ERROR, label = "Default credit")
   private String defaultCredit;

   @QField(maxLength = 500, valueTooLongBehavior = ValueTooLongBehavior.ERROR, label = "Default license")
   private String defaultLicense;

   @QField(isRequired = true, maxLength = 20, defaultValue = "MUTABLE", possibleValueSourceName = "media_cache_class", label = "Cache class")
   private String cacheClass;

   @QField(isRequired = true, maxLength = 100, valueTooLongBehavior = ValueTooLongBehavior.ERROR, defaultValue = "media", label = "Storage prefix")
   private String storagePrefix;

   @QField(isEditable = false, dynamicDefaultValueBehavior = DynamicDefaultValueBehavior.CREATE_DATE)
   private Instant createDate;

   @QField(isEditable = false, dynamicDefaultValueBehavior = DynamicDefaultValueBehavior.MODIFY_DATE)
   private Instant modifyDate;



   /*******************************************************************************
    ** Default constructor
    *******************************************************************************/
   public CmsMediaType()
   {
   }



   /*******************************************************************************
    ** Constructor that takes a QRecord
    *******************************************************************************/
   public CmsMediaType(QRecord record) throws QException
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
   public CmsMediaType withId(Long id)
   {
      this.id = id;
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
   public CmsMediaType withName(String name)
   {
      this.name = name;
      return (this);
   }



   /*******************************************************************************
    ** Getter for code
    *******************************************************************************/
   public String getCode()
   {
      return (this.code);
   }



   /*******************************************************************************
    ** Setter for code
    *******************************************************************************/
   public void setCode(String code)
   {
      this.code = code;
   }



   /*******************************************************************************
    ** Fluent setter for code
    *******************************************************************************/
   public CmsMediaType withCode(String code)
   {
      this.code = code;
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
   public CmsMediaType withDescription(String description)
   {
      this.description = description;
      return (this);
   }



   /*******************************************************************************
    ** Getter for isActive
    *******************************************************************************/
   public Boolean getIsActive()
   {
      return (this.isActive);
   }



   /*******************************************************************************
    ** Setter for isActive
    *******************************************************************************/
   public void setIsActive(Boolean isActive)
   {
      this.isActive = isActive;
   }



   /*******************************************************************************
    ** Fluent setter for isActive
    *******************************************************************************/
   public CmsMediaType withIsActive(Boolean isActive)
   {
      this.isActive = isActive;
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
   public CmsMediaType withSortOrder(Integer sortOrder)
   {
      this.sortOrder = sortOrder;
      return (this);
   }



   /*******************************************************************************
    ** Getter for allowedMimeTypes
    *******************************************************************************/
   public String getAllowedMimeTypes()
   {
      return (this.allowedMimeTypes);
   }



   /*******************************************************************************
    ** Setter for allowedMimeTypes
    *******************************************************************************/
   public void setAllowedMimeTypes(String allowedMimeTypes)
   {
      this.allowedMimeTypes = allowedMimeTypes;
   }



   /*******************************************************************************
    ** Fluent setter for allowedMimeTypes
    *******************************************************************************/
   public CmsMediaType withAllowedMimeTypes(String allowedMimeTypes)
   {
      this.allowedMimeTypes = allowedMimeTypes;
      return (this);
   }



   /*******************************************************************************
    ** Getter for allowedExtensions
    *******************************************************************************/
   public String getAllowedExtensions()
   {
      return (this.allowedExtensions);
   }



   /*******************************************************************************
    ** Setter for allowedExtensions
    *******************************************************************************/
   public void setAllowedExtensions(String allowedExtensions)
   {
      this.allowedExtensions = allowedExtensions;
   }



   /*******************************************************************************
    ** Fluent setter for allowedExtensions
    *******************************************************************************/
   public CmsMediaType withAllowedExtensions(String allowedExtensions)
   {
      this.allowedExtensions = allowedExtensions;
      return (this);
   }



   /*******************************************************************************
    ** Getter for maxFileSizeMb
    *******************************************************************************/
   public Integer getMaxFileSizeMb()
   {
      return (this.maxFileSizeMb);
   }



   /*******************************************************************************
    ** Setter for maxFileSizeMb
    *******************************************************************************/
   public void setMaxFileSizeMb(Integer maxFileSizeMb)
   {
      this.maxFileSizeMb = maxFileSizeMb;
   }



   /*******************************************************************************
    ** Fluent setter for maxFileSizeMb
    *******************************************************************************/
   public CmsMediaType withMaxFileSizeMb(Integer maxFileSizeMb)
   {
      this.maxFileSizeMb = maxFileSizeMb;
      return (this);
   }



   /*******************************************************************************
    ** Getter for thumbnailEnabled
    *******************************************************************************/
   public Boolean getThumbnailEnabled()
   {
      return (this.thumbnailEnabled);
   }



   /*******************************************************************************
    ** Setter for thumbnailEnabled
    *******************************************************************************/
   public void setThumbnailEnabled(Boolean thumbnailEnabled)
   {
      this.thumbnailEnabled = thumbnailEnabled;
   }



   /*******************************************************************************
    ** Fluent setter for thumbnailEnabled
    *******************************************************************************/
   public CmsMediaType withThumbnailEnabled(Boolean thumbnailEnabled)
   {
      this.thumbnailEnabled = thumbnailEnabled;
      return (this);
   }



   /*******************************************************************************
    ** Getter for thumbnailWidth
    *******************************************************************************/
   public Integer getThumbnailWidth()
   {
      return (this.thumbnailWidth);
   }



   /*******************************************************************************
    ** Setter for thumbnailWidth
    *******************************************************************************/
   public void setThumbnailWidth(Integer thumbnailWidth)
   {
      this.thumbnailWidth = thumbnailWidth;
   }



   /*******************************************************************************
    ** Fluent setter for thumbnailWidth
    *******************************************************************************/
   public CmsMediaType withThumbnailWidth(Integer thumbnailWidth)
   {
      this.thumbnailWidth = thumbnailWidth;
      return (this);
   }



   /*******************************************************************************
    ** Getter for thumbnailFormat
    *******************************************************************************/
   public String getThumbnailFormat()
   {
      return (this.thumbnailFormat);
   }



   /*******************************************************************************
    ** Setter for thumbnailFormat
    *******************************************************************************/
   public void setThumbnailFormat(String thumbnailFormat)
   {
      this.thumbnailFormat = thumbnailFormat;
   }



   /*******************************************************************************
    ** Fluent setter for thumbnailFormat
    *******************************************************************************/
   public CmsMediaType withThumbnailFormat(String thumbnailFormat)
   {
      this.thumbnailFormat = thumbnailFormat;
      return (this);
   }



   /*******************************************************************************
    ** Getter for thumbnailQuality
    *******************************************************************************/
   public Integer getThumbnailQuality()
   {
      return (this.thumbnailQuality);
   }



   /*******************************************************************************
    ** Setter for thumbnailQuality
    *******************************************************************************/
   public void setThumbnailQuality(Integer thumbnailQuality)
   {
      this.thumbnailQuality = thumbnailQuality;
   }



   /*******************************************************************************
    ** Fluent setter for thumbnailQuality
    *******************************************************************************/
   public CmsMediaType withThumbnailQuality(Integer thumbnailQuality)
   {
      this.thumbnailQuality = thumbnailQuality;
      return (this);
   }



   /*******************************************************************************
    ** Getter for galleryEnabled
    *******************************************************************************/
   public Boolean getGalleryEnabled()
   {
      return (this.galleryEnabled);
   }



   /*******************************************************************************
    ** Setter for galleryEnabled
    *******************************************************************************/
   public void setGalleryEnabled(Boolean galleryEnabled)
   {
      this.galleryEnabled = galleryEnabled;
   }



   /*******************************************************************************
    ** Fluent setter for galleryEnabled
    *******************************************************************************/
   public CmsMediaType withGalleryEnabled(Boolean galleryEnabled)
   {
      this.galleryEnabled = galleryEnabled;
      return (this);
   }



   /*******************************************************************************
    ** Getter for galleryWidth
    *******************************************************************************/
   public Integer getGalleryWidth()
   {
      return (this.galleryWidth);
   }



   /*******************************************************************************
    ** Setter for galleryWidth
    *******************************************************************************/
   public void setGalleryWidth(Integer galleryWidth)
   {
      this.galleryWidth = galleryWidth;
   }



   /*******************************************************************************
    ** Fluent setter for galleryWidth
    *******************************************************************************/
   public CmsMediaType withGalleryWidth(Integer galleryWidth)
   {
      this.galleryWidth = galleryWidth;
      return (this);
   }



   /*******************************************************************************
    ** Getter for galleryFormat
    *******************************************************************************/
   public String getGalleryFormat()
   {
      return (this.galleryFormat);
   }



   /*******************************************************************************
    ** Setter for galleryFormat
    *******************************************************************************/
   public void setGalleryFormat(String galleryFormat)
   {
      this.galleryFormat = galleryFormat;
   }



   /*******************************************************************************
    ** Fluent setter for galleryFormat
    *******************************************************************************/
   public CmsMediaType withGalleryFormat(String galleryFormat)
   {
      this.galleryFormat = galleryFormat;
      return (this);
   }



   /*******************************************************************************
    ** Getter for galleryQuality
    *******************************************************************************/
   public Integer getGalleryQuality()
   {
      return (this.galleryQuality);
   }



   /*******************************************************************************
    ** Setter for galleryQuality
    *******************************************************************************/
   public void setGalleryQuality(Integer galleryQuality)
   {
      this.galleryQuality = galleryQuality;
   }



   /*******************************************************************************
    ** Fluent setter for galleryQuality
    *******************************************************************************/
   public CmsMediaType withGalleryQuality(Integer galleryQuality)
   {
      this.galleryQuality = galleryQuality;
      return (this);
   }



   /*******************************************************************************
    ** Getter for slideshowEnabled
    *******************************************************************************/
   public Boolean getSlideshowEnabled()
   {
      return (this.slideshowEnabled);
   }



   /*******************************************************************************
    ** Setter for slideshowEnabled
    *******************************************************************************/
   public void setSlideshowEnabled(Boolean slideshowEnabled)
   {
      this.slideshowEnabled = slideshowEnabled;
   }



   /*******************************************************************************
    ** Fluent setter for slideshowEnabled
    *******************************************************************************/
   public CmsMediaType withSlideshowEnabled(Boolean slideshowEnabled)
   {
      this.slideshowEnabled = slideshowEnabled;
      return (this);
   }



   /*******************************************************************************
    ** Getter for slideshowWidth
    *******************************************************************************/
   public Integer getSlideshowWidth()
   {
      return (this.slideshowWidth);
   }



   /*******************************************************************************
    ** Setter for slideshowWidth
    *******************************************************************************/
   public void setSlideshowWidth(Integer slideshowWidth)
   {
      this.slideshowWidth = slideshowWidth;
   }



   /*******************************************************************************
    ** Fluent setter for slideshowWidth
    *******************************************************************************/
   public CmsMediaType withSlideshowWidth(Integer slideshowWidth)
   {
      this.slideshowWidth = slideshowWidth;
      return (this);
   }



   /*******************************************************************************
    ** Getter for slideshowFormat
    *******************************************************************************/
   public String getSlideshowFormat()
   {
      return (this.slideshowFormat);
   }



   /*******************************************************************************
    ** Setter for slideshowFormat
    *******************************************************************************/
   public void setSlideshowFormat(String slideshowFormat)
   {
      this.slideshowFormat = slideshowFormat;
   }



   /*******************************************************************************
    ** Fluent setter for slideshowFormat
    *******************************************************************************/
   public CmsMediaType withSlideshowFormat(String slideshowFormat)
   {
      this.slideshowFormat = slideshowFormat;
      return (this);
   }



   /*******************************************************************************
    ** Getter for slideshowQuality
    *******************************************************************************/
   public Integer getSlideshowQuality()
   {
      return (this.slideshowQuality);
   }



   /*******************************************************************************
    ** Setter for slideshowQuality
    *******************************************************************************/
   public void setSlideshowQuality(Integer slideshowQuality)
   {
      this.slideshowQuality = slideshowQuality;
   }



   /*******************************************************************************
    ** Fluent setter for slideshowQuality
    *******************************************************************************/
   public CmsMediaType withSlideshowQuality(Integer slideshowQuality)
   {
      this.slideshowQuality = slideshowQuality;
      return (this);
   }



   /*******************************************************************************
    ** Getter for stripMetadata
    *******************************************************************************/
   public Boolean getStripMetadata()
   {
      return (this.stripMetadata);
   }



   /*******************************************************************************
    ** Setter for stripMetadata
    *******************************************************************************/
   public void setStripMetadata(Boolean stripMetadata)
   {
      this.stripMetadata = stripMetadata;
   }



   /*******************************************************************************
    ** Fluent setter for stripMetadata
    *******************************************************************************/
   public CmsMediaType withStripMetadata(Boolean stripMetadata)
   {
      this.stripMetadata = stripMetadata;
      return (this);
   }



   /*******************************************************************************
    ** Getter for requireAltText
    *******************************************************************************/
   public Boolean getRequireAltText()
   {
      return (this.requireAltText);
   }



   /*******************************************************************************
    ** Setter for requireAltText
    *******************************************************************************/
   public void setRequireAltText(Boolean requireAltText)
   {
      this.requireAltText = requireAltText;
   }



   /*******************************************************************************
    ** Fluent setter for requireAltText
    *******************************************************************************/
   public CmsMediaType withRequireAltText(Boolean requireAltText)
   {
      this.requireAltText = requireAltText;
      return (this);
   }



   /*******************************************************************************
    ** Getter for requireCaption
    *******************************************************************************/
   public Boolean getRequireCaption()
   {
      return (this.requireCaption);
   }



   /*******************************************************************************
    ** Setter for requireCaption
    *******************************************************************************/
   public void setRequireCaption(Boolean requireCaption)
   {
      this.requireCaption = requireCaption;
   }



   /*******************************************************************************
    ** Fluent setter for requireCaption
    *******************************************************************************/
   public CmsMediaType withRequireCaption(Boolean requireCaption)
   {
      this.requireCaption = requireCaption;
      return (this);
   }



   /*******************************************************************************
    ** Getter for defaultCredit
    *******************************************************************************/
   public String getDefaultCredit()
   {
      return (this.defaultCredit);
   }



   /*******************************************************************************
    ** Setter for defaultCredit
    *******************************************************************************/
   public void setDefaultCredit(String defaultCredit)
   {
      this.defaultCredit = defaultCredit;
   }



   /*******************************************************************************
    ** Fluent setter for defaultCredit
    *******************************************************************************/
   public CmsMediaType withDefaultCredit(String defaultCredit)
   {
      this.defaultCredit = defaultCredit;
      return (this);
   }



   /*******************************************************************************
    ** Getter for defaultLicense
    *******************************************************************************/
   public String getDefaultLicense()
   {
      return (this.defaultLicense);
   }



   /*******************************************************************************
    ** Setter for defaultLicense
    *******************************************************************************/
   public void setDefaultLicense(String defaultLicense)
   {
      this.defaultLicense = defaultLicense;
   }



   /*******************************************************************************
    ** Fluent setter for defaultLicense
    *******************************************************************************/
   public CmsMediaType withDefaultLicense(String defaultLicense)
   {
      this.defaultLicense = defaultLicense;
      return (this);
   }



   /*******************************************************************************
    ** Getter for cacheClass
    *******************************************************************************/
   public String getCacheClass()
   {
      return (this.cacheClass);
   }



   /*******************************************************************************
    ** Setter for cacheClass
    *******************************************************************************/
   public void setCacheClass(String cacheClass)
   {
      this.cacheClass = cacheClass;
   }



   /*******************************************************************************
    ** Fluent setter for cacheClass
    *******************************************************************************/
   public CmsMediaType withCacheClass(String cacheClass)
   {
      this.cacheClass = cacheClass;
      return (this);
   }



   /*******************************************************************************
    ** Getter for storagePrefix
    *******************************************************************************/
   public String getStoragePrefix()
   {
      return (this.storagePrefix);
   }



   /*******************************************************************************
    ** Setter for storagePrefix
    *******************************************************************************/
   public void setStoragePrefix(String storagePrefix)
   {
      this.storagePrefix = storagePrefix;
   }



   /*******************************************************************************
    ** Fluent setter for storagePrefix
    *******************************************************************************/
   public CmsMediaType withStoragePrefix(String storagePrefix)
   {
      this.storagePrefix = storagePrefix;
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
   public CmsMediaType withCreateDate(Instant createDate)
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
   public CmsMediaType withModifyDate(Instant modifyDate)
   {
      this.modifyDate = modifyDate;
      return (this);
   }

}
