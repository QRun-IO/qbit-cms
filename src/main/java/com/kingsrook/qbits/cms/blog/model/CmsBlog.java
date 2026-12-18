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

package com.kingsrook.qbits.cms.blog.model;


import java.time.Instant;
import com.kingsrook.qqq.backend.core.exceptions.QException;
import com.kingsrook.qqq.backend.core.model.data.QField;
import com.kingsrook.qqq.backend.core.model.data.QRecord;
import com.kingsrook.qqq.backend.core.model.data.QRecordEntity;
import com.kingsrook.qqq.backend.core.model.metadata.fields.DynamicDefaultValueBehavior;
import com.kingsrook.qqq.backend.core.model.metadata.fields.ValueTooLongBehavior;


/*******************************************************************************
 ** A blog of a site: a named stream of posts with its own tags.
 **
 ** The physical table name is the configured prefix plus TABLE_NAME (for
 ** example cms_blog); possible-value source names on the fields are
 ** logical and get the same prefix when the table is built.
 *******************************************************************************/
public class CmsBlog extends QRecordEntity
{
   public static final String TABLE_NAME = "blog";

   @QField(isEditable = false, isPrimaryKey = true)
   private Long id;

   @QField(isRequired = true, maxLength = 20, valueTooLongBehavior = ValueTooLongBehavior.ERROR)
   private String shortName;

   @QField(isRequired = true, maxLength = 40, valueTooLongBehavior = ValueTooLongBehavior.ERROR)
   private String name;

   @QField(maxLength = 255, valueTooLongBehavior = ValueTooLongBehavior.ERROR, gridColumns = 12)
   private String description;

   @QField(isRequired = true, maxLength = 40, valueTooLongBehavior = ValueTooLongBehavior.ERROR)
   private String slug;

   @QField(isRequired = true, possibleValueSourceName = "blog_type", label = "Blog Type")
   private Long blogTypeId;

   @QField(maxLength = 255, valueTooLongBehavior = ValueTooLongBehavior.ERROR)
   private String metaTitle;

   @QField(maxLength = 500, valueTooLongBehavior = ValueTooLongBehavior.ERROR)
   private String metaDescription;

   @QField(maxLength = 255, valueTooLongBehavior = ValueTooLongBehavior.ERROR)
   private String metaKeywords;

   @QField(isRequired = true, possibleValueSourceName = "site", label = "Site")
   private Long siteId;

   @QField(isEditable = false, dynamicDefaultValueBehavior = DynamicDefaultValueBehavior.CREATE_DATE)
   private Instant createDate;

   @QField(isEditable = false, dynamicDefaultValueBehavior = DynamicDefaultValueBehavior.MODIFY_DATE)
   private Instant modifyDate;



   /*******************************************************************************
    ** Default constructor
    *******************************************************************************/
   public CmsBlog()
   {
   }



   /*******************************************************************************
    ** Constructor that takes a QRecord
    *******************************************************************************/
   public CmsBlog(QRecord record) throws QException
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
   public CmsBlog withId(Long id)
   {
      this.id = id;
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
   public CmsBlog withShortName(String shortName)
   {
      this.shortName = shortName;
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
   public CmsBlog withName(String name)
   {
      this.name = name;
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
   public CmsBlog withDescription(String description)
   {
      this.description = description;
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
   public CmsBlog withSlug(String slug)
   {
      this.slug = slug;
      return (this);
   }



   /*******************************************************************************
    ** Getter for blogTypeId
    *******************************************************************************/
   public Long getBlogTypeId()
   {
      return (this.blogTypeId);
   }



   /*******************************************************************************
    ** Setter for blogTypeId
    *******************************************************************************/
   public void setBlogTypeId(Long blogTypeId)
   {
      this.blogTypeId = blogTypeId;
   }



   /*******************************************************************************
    ** Fluent setter for blogTypeId
    *******************************************************************************/
   public CmsBlog withBlogTypeId(Long blogTypeId)
   {
      this.blogTypeId = blogTypeId;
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
   public CmsBlog withMetaTitle(String metaTitle)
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
   public CmsBlog withMetaDescription(String metaDescription)
   {
      this.metaDescription = metaDescription;
      return (this);
   }



   /*******************************************************************************
    ** Getter for metaKeywords
    *******************************************************************************/
   public String getMetaKeywords()
   {
      return (this.metaKeywords);
   }



   /*******************************************************************************
    ** Setter for metaKeywords
    *******************************************************************************/
   public void setMetaKeywords(String metaKeywords)
   {
      this.metaKeywords = metaKeywords;
   }



   /*******************************************************************************
    ** Fluent setter for metaKeywords
    *******************************************************************************/
   public CmsBlog withMetaKeywords(String metaKeywords)
   {
      this.metaKeywords = metaKeywords;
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
   public CmsBlog withSiteId(Long siteId)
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
   public CmsBlog withCreateDate(Instant createDate)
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
   public CmsBlog withModifyDate(Instant modifyDate)
   {
      this.modifyDate = modifyDate;
      return (this);
   }

}
