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
 ** A file in a site's media library: where it is, what it is, and the text
 ** that goes with it (alternative text, caption, credit and license).
 **
 ** The physical table name is the configured prefix plus TABLE_NAME (for
 ** example cms_media); possible-value source names on the fields are
 ** logical and get the same prefix when the table is built.
 *******************************************************************************/
public class CmsMedia extends QRecordEntity
{
   public static final String TABLE_NAME = "media";

   @QField(isEditable = false, isPrimaryKey = true)
   private Long id;

   @QField(isRequired = true, maxLength = 200, valueTooLongBehavior = ValueTooLongBehavior.ERROR)
   private String name;

   @QField(maxLength = 100, valueTooLongBehavior = ValueTooLongBehavior.ERROR)
   private String slug;

   @QField(maxLength = 500, valueTooLongBehavior = ValueTooLongBehavior.TRUNCATE)
   private String description;

   @QField(maxLength = 1000, valueTooLongBehavior = ValueTooLongBehavior.ERROR, label = "Alt text")
   private String altText;

   @QField(maxLength = 2000, valueTooLongBehavior = ValueTooLongBehavior.ERROR)
   private String caption;

   @QField(maxLength = 500, valueTooLongBehavior = ValueTooLongBehavior.ERROR)
   private String credit;

   @QField(maxLength = 500, valueTooLongBehavior = ValueTooLongBehavior.ERROR)
   private String license;

   @QField(isRequired = true, possibleValueSourceName = "media_type", label = "Media Type")
   private Long mediaTypeId;

   @QField(isEditable = false, maxLength = 255, valueTooLongBehavior = ValueTooLongBehavior.ERROR)
   private String fileName;

   @QField(isEditable = false, maxLength = 20, valueTooLongBehavior = ValueTooLongBehavior.ERROR)
   private String fileExtension;

   @QField(maxLength = 100, valueTooLongBehavior = ValueTooLongBehavior.ERROR, label = "MIME type")
   private String mimeType;

   @QField(isEditable = false, displayFormat = DisplayFormat.COMMAS)
   private Long fileSize;

   @QField(isEditable = false, displayFormat = DisplayFormat.COMMAS)
   private Integer width;

   @QField(isEditable = false, displayFormat = DisplayFormat.COMMAS)
   private Integer height;

   @QField(isEditable = false, displayFormat = DisplayFormat.COMMAS)
   private Integer duration;

   @QField(isEditable = false, maxLength = 64, valueTooLongBehavior = ValueTooLongBehavior.ERROR)
   private String checksum;

   @QField(isRequired = true, defaultValue = "true")
   private Boolean isActive;

   @QField(maxLength = 500, valueTooLongBehavior = ValueTooLongBehavior.ERROR, gridColumns = 12, label = "Public URL")
   private String publicUrl;

   @QField(isEditable = false, maxLength = 500, valueTooLongBehavior = ValueTooLongBehavior.TRUNCATE)
   private String storageKey;

   @QField(maxLength = 500, valueTooLongBehavior = ValueTooLongBehavior.ERROR, gridColumns = 12, label = "Thumbnail URL")
   private String thumbnailUrl;

   @QField(maxLength = 500, valueTooLongBehavior = ValueTooLongBehavior.ERROR, gridColumns = 12, label = "Gallery URL")
   private String galleryUrl;

   @QField(maxLength = 500, valueTooLongBehavior = ValueTooLongBehavior.ERROR, gridColumns = 12, label = "Slideshow URL")
   private String slideshowUrl;

   @QField(isRequired = true, possibleValueSourceName = "site", label = "Site")
   private Long siteId;

   @QField(isEditable = false, dynamicDefaultValueBehavior = DynamicDefaultValueBehavior.CREATE_DATE)
   private Instant createDate;

   @QField(isEditable = false, dynamicDefaultValueBehavior = DynamicDefaultValueBehavior.MODIFY_DATE)
   private Instant modifyDate;



   /*******************************************************************************
    ** Default constructor
    *******************************************************************************/
   public CmsMedia()
   {
   }



   /*******************************************************************************
    ** Constructor that takes a QRecord
    *******************************************************************************/
   public CmsMedia(QRecord record) throws QException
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
   public CmsMedia withId(Long id)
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
   public CmsMedia withName(String name)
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
   public CmsMedia withSlug(String slug)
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
   public CmsMedia withDescription(String description)
   {
      this.description = description;
      return (this);
   }



   /*******************************************************************************
    ** Getter for altText
    *******************************************************************************/
   public String getAltText()
   {
      return (this.altText);
   }



   /*******************************************************************************
    ** Setter for altText
    *******************************************************************************/
   public void setAltText(String altText)
   {
      this.altText = altText;
   }



   /*******************************************************************************
    ** Fluent setter for altText
    *******************************************************************************/
   public CmsMedia withAltText(String altText)
   {
      this.altText = altText;
      return (this);
   }



   /*******************************************************************************
    ** Getter for caption
    *******************************************************************************/
   public String getCaption()
   {
      return (this.caption);
   }



   /*******************************************************************************
    ** Setter for caption
    *******************************************************************************/
   public void setCaption(String caption)
   {
      this.caption = caption;
   }



   /*******************************************************************************
    ** Fluent setter for caption
    *******************************************************************************/
   public CmsMedia withCaption(String caption)
   {
      this.caption = caption;
      return (this);
   }



   /*******************************************************************************
    ** Getter for credit
    *******************************************************************************/
   public String getCredit()
   {
      return (this.credit);
   }



   /*******************************************************************************
    ** Setter for credit
    *******************************************************************************/
   public void setCredit(String credit)
   {
      this.credit = credit;
   }



   /*******************************************************************************
    ** Fluent setter for credit
    *******************************************************************************/
   public CmsMedia withCredit(String credit)
   {
      this.credit = credit;
      return (this);
   }



   /*******************************************************************************
    ** Getter for license
    *******************************************************************************/
   public String getLicense()
   {
      return (this.license);
   }



   /*******************************************************************************
    ** Setter for license
    *******************************************************************************/
   public void setLicense(String license)
   {
      this.license = license;
   }



   /*******************************************************************************
    ** Fluent setter for license
    *******************************************************************************/
   public CmsMedia withLicense(String license)
   {
      this.license = license;
      return (this);
   }



   /*******************************************************************************
    ** Getter for mediaTypeId
    *******************************************************************************/
   public Long getMediaTypeId()
   {
      return (this.mediaTypeId);
   }



   /*******************************************************************************
    ** Setter for mediaTypeId
    *******************************************************************************/
   public void setMediaTypeId(Long mediaTypeId)
   {
      this.mediaTypeId = mediaTypeId;
   }



   /*******************************************************************************
    ** Fluent setter for mediaTypeId
    *******************************************************************************/
   public CmsMedia withMediaTypeId(Long mediaTypeId)
   {
      this.mediaTypeId = mediaTypeId;
      return (this);
   }



   /*******************************************************************************
    ** Getter for fileName
    *******************************************************************************/
   public String getFileName()
   {
      return (this.fileName);
   }



   /*******************************************************************************
    ** Setter for fileName
    *******************************************************************************/
   public void setFileName(String fileName)
   {
      this.fileName = fileName;
   }



   /*******************************************************************************
    ** Fluent setter for fileName
    *******************************************************************************/
   public CmsMedia withFileName(String fileName)
   {
      this.fileName = fileName;
      return (this);
   }



   /*******************************************************************************
    ** Getter for fileExtension
    *******************************************************************************/
   public String getFileExtension()
   {
      return (this.fileExtension);
   }



   /*******************************************************************************
    ** Setter for fileExtension
    *******************************************************************************/
   public void setFileExtension(String fileExtension)
   {
      this.fileExtension = fileExtension;
   }



   /*******************************************************************************
    ** Fluent setter for fileExtension
    *******************************************************************************/
   public CmsMedia withFileExtension(String fileExtension)
   {
      this.fileExtension = fileExtension;
      return (this);
   }



   /*******************************************************************************
    ** Getter for mimeType
    *******************************************************************************/
   public String getMimeType()
   {
      return (this.mimeType);
   }



   /*******************************************************************************
    ** Setter for mimeType
    *******************************************************************************/
   public void setMimeType(String mimeType)
   {
      this.mimeType = mimeType;
   }



   /*******************************************************************************
    ** Fluent setter for mimeType
    *******************************************************************************/
   public CmsMedia withMimeType(String mimeType)
   {
      this.mimeType = mimeType;
      return (this);
   }



   /*******************************************************************************
    ** Getter for fileSize
    *******************************************************************************/
   public Long getFileSize()
   {
      return (this.fileSize);
   }



   /*******************************************************************************
    ** Setter for fileSize
    *******************************************************************************/
   public void setFileSize(Long fileSize)
   {
      this.fileSize = fileSize;
   }



   /*******************************************************************************
    ** Fluent setter for fileSize
    *******************************************************************************/
   public CmsMedia withFileSize(Long fileSize)
   {
      this.fileSize = fileSize;
      return (this);
   }



   /*******************************************************************************
    ** Getter for width
    *******************************************************************************/
   public Integer getWidth()
   {
      return (this.width);
   }



   /*******************************************************************************
    ** Setter for width
    *******************************************************************************/
   public void setWidth(Integer width)
   {
      this.width = width;
   }



   /*******************************************************************************
    ** Fluent setter for width
    *******************************************************************************/
   public CmsMedia withWidth(Integer width)
   {
      this.width = width;
      return (this);
   }



   /*******************************************************************************
    ** Getter for height
    *******************************************************************************/
   public Integer getHeight()
   {
      return (this.height);
   }



   /*******************************************************************************
    ** Setter for height
    *******************************************************************************/
   public void setHeight(Integer height)
   {
      this.height = height;
   }



   /*******************************************************************************
    ** Fluent setter for height
    *******************************************************************************/
   public CmsMedia withHeight(Integer height)
   {
      this.height = height;
      return (this);
   }



   /*******************************************************************************
    ** Getter for duration
    *******************************************************************************/
   public Integer getDuration()
   {
      return (this.duration);
   }



   /*******************************************************************************
    ** Setter for duration
    *******************************************************************************/
   public void setDuration(Integer duration)
   {
      this.duration = duration;
   }



   /*******************************************************************************
    ** Fluent setter for duration
    *******************************************************************************/
   public CmsMedia withDuration(Integer duration)
   {
      this.duration = duration;
      return (this);
   }



   /*******************************************************************************
    ** Getter for checksum
    *******************************************************************************/
   public String getChecksum()
   {
      return (this.checksum);
   }



   /*******************************************************************************
    ** Setter for checksum
    *******************************************************************************/
   public void setChecksum(String checksum)
   {
      this.checksum = checksum;
   }



   /*******************************************************************************
    ** Fluent setter for checksum
    *******************************************************************************/
   public CmsMedia withChecksum(String checksum)
   {
      this.checksum = checksum;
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
   public CmsMedia withIsActive(Boolean isActive)
   {
      this.isActive = isActive;
      return (this);
   }



   /*******************************************************************************
    ** Getter for publicUrl
    *******************************************************************************/
   public String getPublicUrl()
   {
      return (this.publicUrl);
   }



   /*******************************************************************************
    ** Setter for publicUrl
    *******************************************************************************/
   public void setPublicUrl(String publicUrl)
   {
      this.publicUrl = publicUrl;
   }



   /*******************************************************************************
    ** Fluent setter for publicUrl
    *******************************************************************************/
   public CmsMedia withPublicUrl(String publicUrl)
   {
      this.publicUrl = publicUrl;
      return (this);
   }



   /*******************************************************************************
    ** Getter for storageKey
    *******************************************************************************/
   public String getStorageKey()
   {
      return (this.storageKey);
   }



   /*******************************************************************************
    ** Setter for storageKey
    *******************************************************************************/
   public void setStorageKey(String storageKey)
   {
      this.storageKey = storageKey;
   }



   /*******************************************************************************
    ** Fluent setter for storageKey
    *******************************************************************************/
   public CmsMedia withStorageKey(String storageKey)
   {
      this.storageKey = storageKey;
      return (this);
   }



   /*******************************************************************************
    ** Getter for thumbnailUrl
    *******************************************************************************/
   public String getThumbnailUrl()
   {
      return (this.thumbnailUrl);
   }



   /*******************************************************************************
    ** Setter for thumbnailUrl
    *******************************************************************************/
   public void setThumbnailUrl(String thumbnailUrl)
   {
      this.thumbnailUrl = thumbnailUrl;
   }



   /*******************************************************************************
    ** Fluent setter for thumbnailUrl
    *******************************************************************************/
   public CmsMedia withThumbnailUrl(String thumbnailUrl)
   {
      this.thumbnailUrl = thumbnailUrl;
      return (this);
   }



   /*******************************************************************************
    ** Getter for galleryUrl
    *******************************************************************************/
   public String getGalleryUrl()
   {
      return (this.galleryUrl);
   }



   /*******************************************************************************
    ** Setter for galleryUrl
    *******************************************************************************/
   public void setGalleryUrl(String galleryUrl)
   {
      this.galleryUrl = galleryUrl;
   }



   /*******************************************************************************
    ** Fluent setter for galleryUrl
    *******************************************************************************/
   public CmsMedia withGalleryUrl(String galleryUrl)
   {
      this.galleryUrl = galleryUrl;
      return (this);
   }



   /*******************************************************************************
    ** Getter for slideshowUrl
    *******************************************************************************/
   public String getSlideshowUrl()
   {
      return (this.slideshowUrl);
   }



   /*******************************************************************************
    ** Setter for slideshowUrl
    *******************************************************************************/
   public void setSlideshowUrl(String slideshowUrl)
   {
      this.slideshowUrl = slideshowUrl;
   }



   /*******************************************************************************
    ** Fluent setter for slideshowUrl
    *******************************************************************************/
   public CmsMedia withSlideshowUrl(String slideshowUrl)
   {
      this.slideshowUrl = slideshowUrl;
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
   public CmsMedia withSiteId(Long siteId)
   {
      this.siteId = siteId;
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
   public CmsMedia withCreateDate(Instant createDate)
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
   public CmsMedia withModifyDate(Instant modifyDate)
   {
      this.modifyDate = modifyDate;
      return (this);
   }

}
