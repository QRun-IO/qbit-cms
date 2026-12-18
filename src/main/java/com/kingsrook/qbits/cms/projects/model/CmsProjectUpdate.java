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
 ** A dated update on a project.
 **
 ** The physical table name is the configured prefix plus TABLE_NAME (for
 ** example cms_project_update); possible-value source names on the fields are
 ** logical and get the same prefix when the table is built.
 *******************************************************************************/
public class CmsProjectUpdate extends QRecordEntity
{
   public static final String TABLE_NAME = "project_update";

   @QField(isEditable = false, isPrimaryKey = true)
   private Long id;

   @QField(isRequired = true, possibleValueSourceName = "project", label = "Project")
   private Long projectId;

   @QField(isRequired = true, maxLength = 100, valueTooLongBehavior = ValueTooLongBehavior.ERROR)
   private String slug;

   @QField(isRequired = true, maxLength = 200, valueTooLongBehavior = ValueTooLongBehavior.ERROR)
   private String title;

   @QField(maxLength = 1000, valueTooLongBehavior = ValueTooLongBehavior.ERROR, gridColumns = 12)
   private String excerpt;

   @QField(isRequired = true, gridColumns = 12)
   private String content;

   @QField(isRequired = true)
   private Instant updateDate;

   @QField(isRequired = true, defaultValue = "false")
   private Boolean isPublished;

   @QField
   private Instant publishDate;

   @QField(isRequired = true, defaultValue = "0")
   private Integer sortOrder;

   @QField(possibleValueSourceName = "media", label = "Featured Media")
   private Long featuredMediaId;

   @QField(maxLength = 500, valueTooLongBehavior = ValueTooLongBehavior.ERROR, gridColumns = 12, label = "Featured Image URL")
   private String featuredImage;

   @QField(isEditable = false, dynamicDefaultValueBehavior = DynamicDefaultValueBehavior.CREATE_DATE)
   private Instant createDate;

   @QField(isEditable = false, dynamicDefaultValueBehavior = DynamicDefaultValueBehavior.MODIFY_DATE)
   private Instant modifyDate;



   /*******************************************************************************
    ** Default constructor
    *******************************************************************************/
   public CmsProjectUpdate()
   {
   }



   /*******************************************************************************
    ** Constructor that takes a QRecord
    *******************************************************************************/
   public CmsProjectUpdate(QRecord record) throws QException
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
   public CmsProjectUpdate withId(Long id)
   {
      this.id = id;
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
   public CmsProjectUpdate withProjectId(Long projectId)
   {
      this.projectId = projectId;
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
   public CmsProjectUpdate withSlug(String slug)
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
   public CmsProjectUpdate withTitle(String title)
   {
      this.title = title;
      return (this);
   }



   /*******************************************************************************
    ** Getter for excerpt
    *******************************************************************************/
   public String getExcerpt()
   {
      return (this.excerpt);
   }



   /*******************************************************************************
    ** Setter for excerpt
    *******************************************************************************/
   public void setExcerpt(String excerpt)
   {
      this.excerpt = excerpt;
   }



   /*******************************************************************************
    ** Fluent setter for excerpt
    *******************************************************************************/
   public CmsProjectUpdate withExcerpt(String excerpt)
   {
      this.excerpt = excerpt;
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
   public CmsProjectUpdate withContent(String content)
   {
      this.content = content;
      return (this);
   }



   /*******************************************************************************
    ** Getter for updateDate
    *******************************************************************************/
   public Instant getUpdateDate()
   {
      return (this.updateDate);
   }



   /*******************************************************************************
    ** Setter for updateDate
    *******************************************************************************/
   public void setUpdateDate(Instant updateDate)
   {
      this.updateDate = updateDate;
   }



   /*******************************************************************************
    ** Fluent setter for updateDate
    *******************************************************************************/
   public CmsProjectUpdate withUpdateDate(Instant updateDate)
   {
      this.updateDate = updateDate;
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
   public CmsProjectUpdate withIsPublished(Boolean isPublished)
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
   public CmsProjectUpdate withPublishDate(Instant publishDate)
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
   public CmsProjectUpdate withSortOrder(Integer sortOrder)
   {
      this.sortOrder = sortOrder;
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
   public CmsProjectUpdate withFeaturedMediaId(Long featuredMediaId)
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
   public CmsProjectUpdate withFeaturedImage(String featuredImage)
   {
      this.featuredImage = featuredImage;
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
   public CmsProjectUpdate withCreateDate(Instant createDate)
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
   public CmsProjectUpdate withModifyDate(Instant modifyDate)
   {
      this.modifyDate = modifyDate;
      return (this);
   }

}
