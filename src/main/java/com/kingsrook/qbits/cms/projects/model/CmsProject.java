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

package com.kingsrook.qbits.cms.projects.model;


import java.time.Instant;
import com.kingsrook.qqq.backend.core.exceptions.QException;
import com.kingsrook.qqq.backend.core.model.data.QField;
import com.kingsrook.qqq.backend.core.model.data.QRecord;
import com.kingsrook.qqq.backend.core.model.data.QRecordEntity;
import com.kingsrook.qqq.backend.core.model.metadata.fields.DynamicDefaultValueBehavior;
import com.kingsrook.qqq.backend.core.model.metadata.fields.ValueTooLongBehavior;


/*******************************************************************************
 ** A project of a site: its page content, state, links, image and dates.
 **
 ** The physical table name is the configured prefix plus TABLE_NAME (for
 ** example cms_project); possible-value source names on the fields are
 ** logical and get the same prefix when the table is built.
 *******************************************************************************/
public class CmsProject extends QRecordEntity
{
   public static final String TABLE_NAME = "project";

   @QField(isEditable = false, isPrimaryKey = true)
   private Long id;

   @QField(isRequired = true, maxLength = 100, valueTooLongBehavior = ValueTooLongBehavior.ERROR)
   private String name;

   @QField(isRequired = true, maxLength = 20, valueTooLongBehavior = ValueTooLongBehavior.ERROR)
   private String shortName;

   @QField(isRequired = true, maxLength = 100, valueTooLongBehavior = ValueTooLongBehavior.ERROR)
   private String slug;

   @QField(isRequired = true, maxLength = 200, valueTooLongBehavior = ValueTooLongBehavior.ERROR)
   private String title;

   @QField(gridColumns = 12)
   private String description;

   @QField(gridColumns = 12)
   private String content;

   @QField(isRequired = true, maxLength = 20, defaultValue = "ACTIVE", possibleValueSourceName = "project_status", label = "Status")
   private String projectStatus;

   @QField(maxLength = 255, valueTooLongBehavior = ValueTooLongBehavior.ERROR, gridColumns = 12, label = "GitHub URL")
   private String githubUrl;

   @QField(maxLength = 255, valueTooLongBehavior = ValueTooLongBehavior.ERROR, gridColumns = 12, label = "Live URL")
   private String liveUrl;

   @QField(possibleValueSourceName = "media", label = "Featured Media")
   private Long featuredMediaId;

   @QField(maxLength = 255, valueTooLongBehavior = ValueTooLongBehavior.ERROR, gridColumns = 12, label = "Featured Image URL")
   private String featuredImage;

   @QField(maxLength = 500, valueTooLongBehavior = ValueTooLongBehavior.ERROR, label = "Image description")
   private String imageAlt;

   @QField(maxLength = 1000, valueTooLongBehavior = ValueTooLongBehavior.ERROR)
   private String imageCaption;

   @QField(defaultValue = "50", label = "Horizontal focal point (%)")
   private Integer imageFocalX;

   @QField(defaultValue = "50", label = "Vertical focal point (%)")
   private Integer imageFocalY;

   @QField
   private Instant startDate;

   @QField
   private Instant endDate;

   @QField(isRequired = true, defaultValue = "false")
   private Boolean isFeatured;

   @QField(isRequired = true, defaultValue = "0")
   private Integer sortOrder;

   @QField(isRequired = true, possibleValueSourceName = "site", label = "Site")
   private Long siteId;

   @QField(isRequired = true, possibleValueSourceName = "project_category", label = "Category")
   private Long categoryId;

   @QField(isRequired = true, defaultValue = "false")
   private Boolean isPublished;

   @QField
   private Instant publishDate;

   @QField(isEditable = false, dynamicDefaultValueBehavior = DynamicDefaultValueBehavior.CREATE_DATE)
   private Instant createDate;

   @QField(isEditable = false, dynamicDefaultValueBehavior = DynamicDefaultValueBehavior.MODIFY_DATE)
   private Instant modifyDate;



   /*******************************************************************************
    ** Default constructor
    *******************************************************************************/
   public CmsProject()
   {
   }



   /*******************************************************************************
    ** Constructor that takes a QRecord
    *******************************************************************************/
   public CmsProject(QRecord record) throws QException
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
   public CmsProject withId(Long id)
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
   public CmsProject withName(String name)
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
   public CmsProject withShortName(String shortName)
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
   public CmsProject withSlug(String slug)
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
   public CmsProject withTitle(String title)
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
   public CmsProject withDescription(String description)
   {
      this.description = description;
      return (this);
   }



   /*******************************************************************************
    ** Getter for content
    *******************************************************************************/
   public String getContent()
   {
      return (this.content);
   }



   /*******************************************************************************
    ** Setter for content
    *******************************************************************************/
   public void setContent(String content)
   {
      this.content = content;
   }



   /*******************************************************************************
    ** Fluent setter for content
    *******************************************************************************/
   public CmsProject withContent(String content)
   {
      this.content = content;
      return (this);
   }



   /*******************************************************************************
    ** Getter for projectStatus
    *******************************************************************************/
   public String getProjectStatus()
   {
      return (this.projectStatus);
   }



   /*******************************************************************************
    ** Setter for projectStatus
    *******************************************************************************/
   public void setProjectStatus(String projectStatus)
   {
      this.projectStatus = projectStatus;
   }



   /*******************************************************************************
    ** Fluent setter for projectStatus
    *******************************************************************************/
   public CmsProject withProjectStatus(String projectStatus)
   {
      this.projectStatus = projectStatus;
      return (this);
   }



   /*******************************************************************************
    ** Getter for githubUrl
    *******************************************************************************/
   public String getGithubUrl()
   {
      return (this.githubUrl);
   }



   /*******************************************************************************
    ** Setter for githubUrl
    *******************************************************************************/
   public void setGithubUrl(String githubUrl)
   {
      this.githubUrl = githubUrl;
   }



   /*******************************************************************************
    ** Fluent setter for githubUrl
    *******************************************************************************/
   public CmsProject withGithubUrl(String githubUrl)
   {
      this.githubUrl = githubUrl;
      return (this);
   }



   /*******************************************************************************
    ** Getter for liveUrl
    *******************************************************************************/
   public String getLiveUrl()
   {
      return (this.liveUrl);
   }



   /*******************************************************************************
    ** Setter for liveUrl
    *******************************************************************************/
   public void setLiveUrl(String liveUrl)
   {
      this.liveUrl = liveUrl;
   }



   /*******************************************************************************
    ** Fluent setter for liveUrl
    *******************************************************************************/
   public CmsProject withLiveUrl(String liveUrl)
   {
      this.liveUrl = liveUrl;
      return (this);
   }



   /*******************************************************************************
    ** Getter for featuredMediaId
    *******************************************************************************/
   public Long getFeaturedMediaId()
   {
      return (this.featuredMediaId);
   }



   /*******************************************************************************
    ** Setter for featuredMediaId
    *******************************************************************************/
   public void setFeaturedMediaId(Long featuredMediaId)
   {
      this.featuredMediaId = featuredMediaId;
   }



   /*******************************************************************************
    ** Fluent setter for featuredMediaId
    *******************************************************************************/
   public CmsProject withFeaturedMediaId(Long featuredMediaId)
   {
      this.featuredMediaId = featuredMediaId;
      return (this);
   }



   /*******************************************************************************
    ** Getter for featuredImage
    *******************************************************************************/
   public String getFeaturedImage()
   {
      return (this.featuredImage);
   }



   /*******************************************************************************
    ** Setter for featuredImage
    *******************************************************************************/
   public void setFeaturedImage(String featuredImage)
   {
      this.featuredImage = featuredImage;
   }



   /*******************************************************************************
    ** Fluent setter for featuredImage
    *******************************************************************************/
   public CmsProject withFeaturedImage(String featuredImage)
   {
      this.featuredImage = featuredImage;
      return (this);
   }



   /*******************************************************************************
    ** Getter for imageAlt
    *******************************************************************************/
   public String getImageAlt()
   {
      return (this.imageAlt);
   }



   /*******************************************************************************
    ** Setter for imageAlt
    *******************************************************************************/
   public void setImageAlt(String imageAlt)
   {
      this.imageAlt = imageAlt;
   }



   /*******************************************************************************
    ** Fluent setter for imageAlt
    *******************************************************************************/
   public CmsProject withImageAlt(String imageAlt)
   {
      this.imageAlt = imageAlt;
      return (this);
   }



   /*******************************************************************************
    ** Getter for imageCaption
    *******************************************************************************/
   public String getImageCaption()
   {
      return (this.imageCaption);
   }



   /*******************************************************************************
    ** Setter for imageCaption
    *******************************************************************************/
   public void setImageCaption(String imageCaption)
   {
      this.imageCaption = imageCaption;
   }



   /*******************************************************************************
    ** Fluent setter for imageCaption
    *******************************************************************************/
   public CmsProject withImageCaption(String imageCaption)
   {
      this.imageCaption = imageCaption;
      return (this);
   }



   /*******************************************************************************
    ** Getter for imageFocalX
    *******************************************************************************/
   public Integer getImageFocalX()
   {
      return (this.imageFocalX);
   }



   /*******************************************************************************
    ** Setter for imageFocalX
    *******************************************************************************/
   public void setImageFocalX(Integer imageFocalX)
   {
      this.imageFocalX = imageFocalX;
   }



   /*******************************************************************************
    ** Fluent setter for imageFocalX
    *******************************************************************************/
   public CmsProject withImageFocalX(Integer imageFocalX)
   {
      this.imageFocalX = imageFocalX;
      return (this);
   }



   /*******************************************************************************
    ** Getter for imageFocalY
    *******************************************************************************/
   public Integer getImageFocalY()
   {
      return (this.imageFocalY);
   }



   /*******************************************************************************
    ** Setter for imageFocalY
    *******************************************************************************/
   public void setImageFocalY(Integer imageFocalY)
   {
      this.imageFocalY = imageFocalY;
   }



   /*******************************************************************************
    ** Fluent setter for imageFocalY
    *******************************************************************************/
   public CmsProject withImageFocalY(Integer imageFocalY)
   {
      this.imageFocalY = imageFocalY;
      return (this);
   }



   /*******************************************************************************
    ** Getter for startDate
    *******************************************************************************/
   public Instant getStartDate()
   {
      return (this.startDate);
   }



   /*******************************************************************************
    ** Setter for startDate
    *******************************************************************************/
   public void setStartDate(Instant startDate)
   {
      this.startDate = startDate;
   }



   /*******************************************************************************
    ** Fluent setter for startDate
    *******************************************************************************/
   public CmsProject withStartDate(Instant startDate)
   {
      this.startDate = startDate;
      return (this);
   }



   /*******************************************************************************
    ** Getter for endDate
    *******************************************************************************/
   public Instant getEndDate()
   {
      return (this.endDate);
   }



   /*******************************************************************************
    ** Setter for endDate
    *******************************************************************************/
   public void setEndDate(Instant endDate)
   {
      this.endDate = endDate;
   }



   /*******************************************************************************
    ** Fluent setter for endDate
    *******************************************************************************/
   public CmsProject withEndDate(Instant endDate)
   {
      this.endDate = endDate;
      return (this);
   }



   /*******************************************************************************
    ** Getter for isFeatured
    *******************************************************************************/
   public Boolean getIsFeatured()
   {
      return (this.isFeatured);
   }



   /*******************************************************************************
    ** Setter for isFeatured
    *******************************************************************************/
   public void setIsFeatured(Boolean isFeatured)
   {
      this.isFeatured = isFeatured;
   }



   /*******************************************************************************
    ** Fluent setter for isFeatured
    *******************************************************************************/
   public CmsProject withIsFeatured(Boolean isFeatured)
   {
      this.isFeatured = isFeatured;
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
   public CmsProject withSortOrder(Integer sortOrder)
   {
      this.sortOrder = sortOrder;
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
   public CmsProject withSiteId(Long siteId)
   {
      this.siteId = siteId;
      return (this);
   }



   /*******************************************************************************
    ** Getter for categoryId
    *******************************************************************************/
   public Long getCategoryId()
   {
      return (this.categoryId);
   }



   /*******************************************************************************
    ** Setter for categoryId
    *******************************************************************************/
   public void setCategoryId(Long categoryId)
   {
      this.categoryId = categoryId;
   }



   /*******************************************************************************
    ** Fluent setter for categoryId
    *******************************************************************************/
   public CmsProject withCategoryId(Long categoryId)
   {
      this.categoryId = categoryId;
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
   public CmsProject withIsPublished(Boolean isPublished)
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
   public CmsProject withPublishDate(Instant publishDate)
   {
      this.publishDate = publishDate;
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
   public CmsProject withCreateDate(Instant createDate)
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
   public CmsProject withModifyDate(Instant modifyDate)
   {
      this.modifyDate = modifyDate;
      return (this);
   }

}
