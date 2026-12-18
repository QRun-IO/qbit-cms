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
import com.kingsrook.qqq.backend.core.model.metadata.fields.DisplayFormat;
import com.kingsrook.qqq.backend.core.model.metadata.fields.DynamicDefaultValueBehavior;
import com.kingsrook.qqq.backend.core.model.metadata.fields.ValueTooLongBehavior;


/*******************************************************************************
 ** A photo in an album: its renditions, file facts, camera data and tags.
 **
 ** The physical table name is the configured prefix plus TABLE_NAME (for
 ** example cms_photo); possible-value source names on the fields are
 ** logical and get the same prefix when the table is built.
 *******************************************************************************/
public class CmsPhoto extends QRecordEntity
{
   public static final String TABLE_NAME = "photo";

   @QField(isEditable = false, isPrimaryKey = true)
   private Long id;

   @QField(isRequired = true, possibleValueSourceName = "photo_album", label = "Album")
   private Long photoAlbumId;

   @QField(possibleValueSourceName = "media", label = "Media")
   private Long mediaId;

   @QField(isRequired = true, maxLength = 200, valueTooLongBehavior = ValueTooLongBehavior.ERROR)
   private String title;

   @QField(isRequired = true, maxLength = 100, valueTooLongBehavior = ValueTooLongBehavior.ERROR)
   private String slug;

   @QField(maxLength = 500, valueTooLongBehavior = ValueTooLongBehavior.ERROR)
   private String caption;

   @QField(maxLength = 1000, valueTooLongBehavior = ValueTooLongBehavior.ERROR, gridColumns = 12)
   private String description;

   @QField
   private Integer score;

   @QField(isRequired = true, defaultValue = "false")
   private Boolean isFavorite;

   @QField(isRequired = true, defaultValue = "false")
   private Boolean isAlbumCover;

   @QField(isRequired = true, defaultValue = "0")
   private Integer sortOrder;

   @QField(isRequired = true, defaultValue = "false")
   private Boolean isPublished;

   @QField
   private Instant publishDate;

   @QField(maxLength = 500, valueTooLongBehavior = ValueTooLongBehavior.ERROR, gridColumns = 12, label = "Original URL")
   private String originalUrl;

   @QField(maxLength = 500, valueTooLongBehavior = ValueTooLongBehavior.ERROR, gridColumns = 12, label = "Gallery URL")
   private String galleryUrl;

   @QField(maxLength = 500, valueTooLongBehavior = ValueTooLongBehavior.ERROR, gridColumns = 12, label = "Slideshow URL")
   private String slideshowUrl;

   @QField(maxLength = 500, valueTooLongBehavior = ValueTooLongBehavior.ERROR, gridColumns = 12, label = "Thumbnail URL")
   private String thumbnailUrl;

   @QField(isEditable = false, maxLength = 255, valueTooLongBehavior = ValueTooLongBehavior.ERROR)
   private String originalFilename;

   @QField(isEditable = false, maxLength = 500, valueTooLongBehavior = ValueTooLongBehavior.ERROR)
   private String storageKey;

   @QField(maxLength = 100, valueTooLongBehavior = ValueTooLongBehavior.ERROR, label = "MIME type")
   private String mimeType;

   @QField(isEditable = false, displayFormat = DisplayFormat.COMMAS)
   private Long fileSize;

   @QField(isEditable = false, displayFormat = DisplayFormat.COMMAS)
   private Integer width;

   @QField(isEditable = false, displayFormat = DisplayFormat.COMMAS)
   private Integer height;

   @QField(label = "Date taken")
   private Instant exifDateTaken;

   @QField(maxLength = 100, valueTooLongBehavior = ValueTooLongBehavior.ERROR, label = "Camera make")
   private String exifCameraMake;

   @QField(maxLength = 100, valueTooLongBehavior = ValueTooLongBehavior.ERROR, label = "Camera model")
   private String exifCameraModel;

   @QField(maxLength = 200, valueTooLongBehavior = ValueTooLongBehavior.ERROR, label = "Lens")
   private String exifLensModel;

   @QField(maxLength = 20, valueTooLongBehavior = ValueTooLongBehavior.ERROR, label = "Focal length")
   private String exifFocalLength;

   @QField(maxLength = 20, valueTooLongBehavior = ValueTooLongBehavior.ERROR, label = "Aperture")
   private String exifAperture;

   @QField(maxLength = 20, valueTooLongBehavior = ValueTooLongBehavior.ERROR, label = "Shutter speed")
   private String exifShutterSpeed;

   @QField(label = "ISO")
   private Integer exifIso;

   @QField(maxLength = 50, valueTooLongBehavior = ValueTooLongBehavior.ERROR, label = "White balance")
   private String exifWhiteBalance;

   @QField(maxLength = 50, valueTooLongBehavior = ValueTooLongBehavior.ERROR, label = "Flash")
   private String exifFlash;

   @QField(label = "GPS latitude")
   private BigDecimal exifGpsLatitude;

   @QField(label = "GPS longitude")
   private BigDecimal exifGpsLongitude;

   @QField(isEditable = false, dynamicDefaultValueBehavior = DynamicDefaultValueBehavior.CREATE_DATE)
   private Instant createDate;

   @QField(isEditable = false, dynamicDefaultValueBehavior = DynamicDefaultValueBehavior.MODIFY_DATE)
   private Instant modifyDate;



   /*******************************************************************************
    ** Default constructor
    *******************************************************************************/
   public CmsPhoto()
   {
   }



   /*******************************************************************************
    ** Constructor that takes a QRecord
    *******************************************************************************/
   public CmsPhoto(QRecord record) throws QException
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
   public CmsPhoto withId(Long id)
   {
      this.id = id;
      return (this);
   }



   /*******************************************************************************
    ** Getter for photoAlbumId
    *******************************************************************************/
   public Long getPhotoAlbumId()
   {
      return (this.photoAlbumId);
   }



   /*******************************************************************************
    ** Setter for photoAlbumId
    *******************************************************************************/
   public void setPhotoAlbumId(Long photoAlbumId)
   {
      this.photoAlbumId = photoAlbumId;
   }



   /*******************************************************************************
    ** Fluent setter for photoAlbumId
    *******************************************************************************/
   public CmsPhoto withPhotoAlbumId(Long photoAlbumId)
   {
      this.photoAlbumId = photoAlbumId;
      return (this);
   }



   /*******************************************************************************
    ** Getter for mediaId
    *******************************************************************************/
   public Long getMediaId()
   {
      return (this.mediaId);
   }



   /*******************************************************************************
    ** Setter for mediaId
    *******************************************************************************/
   public void setMediaId(Long mediaId)
   {
      this.mediaId = mediaId;
   }



   /*******************************************************************************
    ** Fluent setter for mediaId
    *******************************************************************************/
   public CmsPhoto withMediaId(Long mediaId)
   {
      this.mediaId = mediaId;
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
   public CmsPhoto withTitle(String title)
   {
      this.title = title;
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
   public CmsPhoto withSlug(String slug)
   {
      this.slug = slug;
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
   public CmsPhoto withCaption(String caption)
   {
      this.caption = caption;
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
   public CmsPhoto withDescription(String description)
   {
      this.description = description;
      return (this);
   }



   /*******************************************************************************
    ** Getter for score
    *******************************************************************************/
   public Integer getScore()
   {
      return (this.score);
   }



   /*******************************************************************************
    ** Setter for score
    *******************************************************************************/
   public void setScore(Integer score)
   {
      this.score = score;
   }



   /*******************************************************************************
    ** Fluent setter for score
    *******************************************************************************/
   public CmsPhoto withScore(Integer score)
   {
      this.score = score;
      return (this);
   }



   /*******************************************************************************
    ** Getter for isFavorite
    *******************************************************************************/
   public Boolean getIsFavorite()
   {
      return (this.isFavorite);
   }



   /*******************************************************************************
    ** Setter for isFavorite
    *******************************************************************************/
   public void setIsFavorite(Boolean isFavorite)
   {
      this.isFavorite = isFavorite;
   }



   /*******************************************************************************
    ** Fluent setter for isFavorite
    *******************************************************************************/
   public CmsPhoto withIsFavorite(Boolean isFavorite)
   {
      this.isFavorite = isFavorite;
      return (this);
   }



   /*******************************************************************************
    ** Getter for isAlbumCover
    *******************************************************************************/
   public Boolean getIsAlbumCover()
   {
      return (this.isAlbumCover);
   }



   /*******************************************************************************
    ** Setter for isAlbumCover
    *******************************************************************************/
   public void setIsAlbumCover(Boolean isAlbumCover)
   {
      this.isAlbumCover = isAlbumCover;
   }



   /*******************************************************************************
    ** Fluent setter for isAlbumCover
    *******************************************************************************/
   public CmsPhoto withIsAlbumCover(Boolean isAlbumCover)
   {
      this.isAlbumCover = isAlbumCover;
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
   public CmsPhoto withSortOrder(Integer sortOrder)
   {
      this.sortOrder = sortOrder;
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
   public CmsPhoto withIsPublished(Boolean isPublished)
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
   public CmsPhoto withPublishDate(Instant publishDate)
   {
      this.publishDate = publishDate;
      return (this);
   }



   /*******************************************************************************
    ** Getter for originalUrl
    *******************************************************************************/
   public String getOriginalUrl()
   {
      return (this.originalUrl);
   }



   /*******************************************************************************
    ** Setter for originalUrl
    *******************************************************************************/
   public void setOriginalUrl(String originalUrl)
   {
      this.originalUrl = originalUrl;
   }



   /*******************************************************************************
    ** Fluent setter for originalUrl
    *******************************************************************************/
   public CmsPhoto withOriginalUrl(String originalUrl)
   {
      this.originalUrl = originalUrl;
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
   public CmsPhoto withGalleryUrl(String galleryUrl)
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
   public CmsPhoto withSlideshowUrl(String slideshowUrl)
   {
      this.slideshowUrl = slideshowUrl;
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
   public CmsPhoto withThumbnailUrl(String thumbnailUrl)
   {
      this.thumbnailUrl = thumbnailUrl;
      return (this);
   }



   /*******************************************************************************
    ** Getter for originalFilename
    *******************************************************************************/
   public String getOriginalFilename()
   {
      return (this.originalFilename);
   }



   /*******************************************************************************
    ** Setter for originalFilename
    *******************************************************************************/
   public void setOriginalFilename(String originalFilename)
   {
      this.originalFilename = originalFilename;
   }



   /*******************************************************************************
    ** Fluent setter for originalFilename
    *******************************************************************************/
   public CmsPhoto withOriginalFilename(String originalFilename)
   {
      this.originalFilename = originalFilename;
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
   public CmsPhoto withStorageKey(String storageKey)
   {
      this.storageKey = storageKey;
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
   public CmsPhoto withMimeType(String mimeType)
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
   public CmsPhoto withFileSize(Long fileSize)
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
   public CmsPhoto withWidth(Integer width)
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
   public CmsPhoto withHeight(Integer height)
   {
      this.height = height;
      return (this);
   }



   /*******************************************************************************
    ** Getter for exifDateTaken
    *******************************************************************************/
   public Instant getExifDateTaken()
   {
      return (this.exifDateTaken);
   }



   /*******************************************************************************
    ** Setter for exifDateTaken
    *******************************************************************************/
   public void setExifDateTaken(Instant exifDateTaken)
   {
      this.exifDateTaken = exifDateTaken;
   }



   /*******************************************************************************
    ** Fluent setter for exifDateTaken
    *******************************************************************************/
   public CmsPhoto withExifDateTaken(Instant exifDateTaken)
   {
      this.exifDateTaken = exifDateTaken;
      return (this);
   }



   /*******************************************************************************
    ** Getter for exifCameraMake
    *******************************************************************************/
   public String getExifCameraMake()
   {
      return (this.exifCameraMake);
   }



   /*******************************************************************************
    ** Setter for exifCameraMake
    *******************************************************************************/
   public void setExifCameraMake(String exifCameraMake)
   {
      this.exifCameraMake = exifCameraMake;
   }



   /*******************************************************************************
    ** Fluent setter for exifCameraMake
    *******************************************************************************/
   public CmsPhoto withExifCameraMake(String exifCameraMake)
   {
      this.exifCameraMake = exifCameraMake;
      return (this);
   }



   /*******************************************************************************
    ** Getter for exifCameraModel
    *******************************************************************************/
   public String getExifCameraModel()
   {
      return (this.exifCameraModel);
   }



   /*******************************************************************************
    ** Setter for exifCameraModel
    *******************************************************************************/
   public void setExifCameraModel(String exifCameraModel)
   {
      this.exifCameraModel = exifCameraModel;
   }



   /*******************************************************************************
    ** Fluent setter for exifCameraModel
    *******************************************************************************/
   public CmsPhoto withExifCameraModel(String exifCameraModel)
   {
      this.exifCameraModel = exifCameraModel;
      return (this);
   }



   /*******************************************************************************
    ** Getter for exifLensModel
    *******************************************************************************/
   public String getExifLensModel()
   {
      return (this.exifLensModel);
   }



   /*******************************************************************************
    ** Setter for exifLensModel
    *******************************************************************************/
   public void setExifLensModel(String exifLensModel)
   {
      this.exifLensModel = exifLensModel;
   }



   /*******************************************************************************
    ** Fluent setter for exifLensModel
    *******************************************************************************/
   public CmsPhoto withExifLensModel(String exifLensModel)
   {
      this.exifLensModel = exifLensModel;
      return (this);
   }



   /*******************************************************************************
    ** Getter for exifFocalLength
    *******************************************************************************/
   public String getExifFocalLength()
   {
      return (this.exifFocalLength);
   }



   /*******************************************************************************
    ** Setter for exifFocalLength
    *******************************************************************************/
   public void setExifFocalLength(String exifFocalLength)
   {
      this.exifFocalLength = exifFocalLength;
   }



   /*******************************************************************************
    ** Fluent setter for exifFocalLength
    *******************************************************************************/
   public CmsPhoto withExifFocalLength(String exifFocalLength)
   {
      this.exifFocalLength = exifFocalLength;
      return (this);
   }



   /*******************************************************************************
    ** Getter for exifAperture
    *******************************************************************************/
   public String getExifAperture()
   {
      return (this.exifAperture);
   }



   /*******************************************************************************
    ** Setter for exifAperture
    *******************************************************************************/
   public void setExifAperture(String exifAperture)
   {
      this.exifAperture = exifAperture;
   }



   /*******************************************************************************
    ** Fluent setter for exifAperture
    *******************************************************************************/
   public CmsPhoto withExifAperture(String exifAperture)
   {
      this.exifAperture = exifAperture;
      return (this);
   }



   /*******************************************************************************
    ** Getter for exifShutterSpeed
    *******************************************************************************/
   public String getExifShutterSpeed()
   {
      return (this.exifShutterSpeed);
   }



   /*******************************************************************************
    ** Setter for exifShutterSpeed
    *******************************************************************************/
   public void setExifShutterSpeed(String exifShutterSpeed)
   {
      this.exifShutterSpeed = exifShutterSpeed;
   }



   /*******************************************************************************
    ** Fluent setter for exifShutterSpeed
    *******************************************************************************/
   public CmsPhoto withExifShutterSpeed(String exifShutterSpeed)
   {
      this.exifShutterSpeed = exifShutterSpeed;
      return (this);
   }



   /*******************************************************************************
    ** Getter for exifIso
    *******************************************************************************/
   public Integer getExifIso()
   {
      return (this.exifIso);
   }



   /*******************************************************************************
    ** Setter for exifIso
    *******************************************************************************/
   public void setExifIso(Integer exifIso)
   {
      this.exifIso = exifIso;
   }



   /*******************************************************************************
    ** Fluent setter for exifIso
    *******************************************************************************/
   public CmsPhoto withExifIso(Integer exifIso)
   {
      this.exifIso = exifIso;
      return (this);
   }



   /*******************************************************************************
    ** Getter for exifWhiteBalance
    *******************************************************************************/
   public String getExifWhiteBalance()
   {
      return (this.exifWhiteBalance);
   }



   /*******************************************************************************
    ** Setter for exifWhiteBalance
    *******************************************************************************/
   public void setExifWhiteBalance(String exifWhiteBalance)
   {
      this.exifWhiteBalance = exifWhiteBalance;
   }



   /*******************************************************************************
    ** Fluent setter for exifWhiteBalance
    *******************************************************************************/
   public CmsPhoto withExifWhiteBalance(String exifWhiteBalance)
   {
      this.exifWhiteBalance = exifWhiteBalance;
      return (this);
   }



   /*******************************************************************************
    ** Getter for exifFlash
    *******************************************************************************/
   public String getExifFlash()
   {
      return (this.exifFlash);
   }



   /*******************************************************************************
    ** Setter for exifFlash
    *******************************************************************************/
   public void setExifFlash(String exifFlash)
   {
      this.exifFlash = exifFlash;
   }



   /*******************************************************************************
    ** Fluent setter for exifFlash
    *******************************************************************************/
   public CmsPhoto withExifFlash(String exifFlash)
   {
      this.exifFlash = exifFlash;
      return (this);
   }



   /*******************************************************************************
    ** Getter for exifGpsLatitude
    *******************************************************************************/
   public BigDecimal getExifGpsLatitude()
   {
      return (this.exifGpsLatitude);
   }



   /*******************************************************************************
    ** Setter for exifGpsLatitude
    *******************************************************************************/
   public void setExifGpsLatitude(BigDecimal exifGpsLatitude)
   {
      this.exifGpsLatitude = exifGpsLatitude;
   }



   /*******************************************************************************
    ** Fluent setter for exifGpsLatitude
    *******************************************************************************/
   public CmsPhoto withExifGpsLatitude(BigDecimal exifGpsLatitude)
   {
      this.exifGpsLatitude = exifGpsLatitude;
      return (this);
   }



   /*******************************************************************************
    ** Getter for exifGpsLongitude
    *******************************************************************************/
   public BigDecimal getExifGpsLongitude()
   {
      return (this.exifGpsLongitude);
   }



   /*******************************************************************************
    ** Setter for exifGpsLongitude
    *******************************************************************************/
   public void setExifGpsLongitude(BigDecimal exifGpsLongitude)
   {
      this.exifGpsLongitude = exifGpsLongitude;
   }



   /*******************************************************************************
    ** Fluent setter for exifGpsLongitude
    *******************************************************************************/
   public CmsPhoto withExifGpsLongitude(BigDecimal exifGpsLongitude)
   {
      this.exifGpsLongitude = exifGpsLongitude;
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
   public CmsPhoto withCreateDate(Instant createDate)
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
   public CmsPhoto withModifyDate(Instant modifyDate)
   {
      this.modifyDate = modifyDate;
      return (this);
   }

}
