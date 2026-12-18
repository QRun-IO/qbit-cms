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
import com.kingsrook.qqq.backend.core.model.metadata.fields.DisplayFormat;
import com.kingsrook.qqq.backend.core.model.metadata.fields.DynamicDefaultValueBehavior;
import com.kingsrook.qqq.backend.core.model.metadata.fields.ValueTooLongBehavior;


/*******************************************************************************
 ** A post of a blog: its content, author, publication state and search
 ** engine text.
 **
 ** The physical table name is the configured prefix plus TABLE_NAME (for
 ** example cms_blog_post); possible-value source names on the fields are
 ** logical and get the same prefix when the table is built.
 *******************************************************************************/
public class CmsBlogPost extends QRecordEntity
{
   public static final String TABLE_NAME = "blog_post";

   @QField(isEditable = false, isPrimaryKey = true)
   private Long id;

   @QField(isRequired = true, maxLength = 40, valueTooLongBehavior = ValueTooLongBehavior.ERROR)
   private String name;

   @QField(isRequired = true, maxLength = 20, valueTooLongBehavior = ValueTooLongBehavior.ERROR)
   private String shortName;

   @QField(maxLength = 255, valueTooLongBehavior = ValueTooLongBehavior.ERROR, gridColumns = 12)
   private String description;

   @QField(isRequired = true, maxLength = 100, valueTooLongBehavior = ValueTooLongBehavior.ERROR)
   private String title;

   @QField(isRequired = true, maxLength = 100, valueTooLongBehavior = ValueTooLongBehavior.ERROR)
   private String slug;

   @QField(isRequired = true, gridColumns = 12)
   private String content;

   @QField(isRequired = true, possibleValueSourceName = "author", label = "Author")
   private Long authorId;

   @QField(isRequired = true, possibleValueSourceName = "blog", label = "Blog")
   private Long blogId;

   @QField(isRequired = true, defaultValue = "false")
   private Boolean isPublished;

   @QField
   private Instant publishDate;

   @QField(possibleValueSourceName = "media", label = "Featured Media")
   private Long featuredMediaId;

   @QField(maxLength = 255, valueTooLongBehavior = ValueTooLongBehavior.ERROR, gridColumns = 12, label = "Featured Image URL")
   private String featuredImage;

   @QField(maxLength = 255, valueTooLongBehavior = ValueTooLongBehavior.ERROR, gridColumns = 12)
   private String metaTitle;

   @QField(maxLength = 500, valueTooLongBehavior = ValueTooLongBehavior.ERROR, gridColumns = 12)
   private String metaDescription;

   @QField(maxLength = 255, valueTooLongBehavior = ValueTooLongBehavior.ERROR, gridColumns = 12)
   private String metaKeywords;

   @QField(isRequired = true, defaultValue = "4", label = "Read time (minutes)")
   private Integer readTime;

   @QField(isEditable = false, defaultValue = "0", displayFormat = DisplayFormat.COMMAS)
   private Long viewCount;

   @QField(isRequired = true, defaultValue = "false")
   private Boolean isFeatured;

   @QField(gridColumns = 12)
   private String excerpt;

   @QField(isEditable = false, dynamicDefaultValueBehavior = DynamicDefaultValueBehavior.CREATE_DATE)
   private Instant createDate;

   @QField(isEditable = false, dynamicDefaultValueBehavior = DynamicDefaultValueBehavior.MODIFY_DATE)
   private Instant modifyDate;



   /*******************************************************************************
    ** Default constructor
    *******************************************************************************/
   public CmsBlogPost()
   {
   }



   /*******************************************************************************
    ** Constructor that takes a QRecord
    *******************************************************************************/
   public CmsBlogPost(QRecord record) throws QException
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
   public CmsBlogPost withId(Long id)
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
   public CmsBlogPost withName(String name)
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
   public CmsBlogPost withShortName(String shortName)
   {
      this.shortName = shortName;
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
   public CmsBlogPost withDescription(String description)
   {
      this.description = description;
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
   public CmsBlogPost withTitle(String title)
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
   public CmsBlogPost withSlug(String slug)
   {
      this.slug = slug;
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
   public CmsBlogPost withContent(String content)
   {
      this.content = content;
      return (this);
   }



   /*******************************************************************************
    ** Getter for authorId
    *******************************************************************************/
   public Long getAuthorId()
   {
      return (this.authorId);
   }



   /*******************************************************************************
    ** Setter for authorId
    *******************************************************************************/
   public void setAuthorId(Long authorId)
   {
      this.authorId = authorId;
   }



   /*******************************************************************************
    ** Fluent setter for authorId
    *******************************************************************************/
   public CmsBlogPost withAuthorId(Long authorId)
   {
      this.authorId = authorId;
      return (this);
   }



   /*******************************************************************************
    ** Getter for blogId
    *******************************************************************************/
   public Long getBlogId()
   {
      return (this.blogId);
   }



   /*******************************************************************************
    ** Setter for blogId
    *******************************************************************************/
   public void setBlogId(Long blogId)
   {
      this.blogId = blogId;
   }



   /*******************************************************************************
    ** Fluent setter for blogId
    *******************************************************************************/
   public CmsBlogPost withBlogId(Long blogId)
   {
      this.blogId = blogId;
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
   public CmsBlogPost withIsPublished(Boolean isPublished)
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
   public CmsBlogPost withPublishDate(Instant publishDate)
   {
      this.publishDate = publishDate;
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
   public CmsBlogPost withFeaturedMediaId(Long featuredMediaId)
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
   public CmsBlogPost withFeaturedImage(String featuredImage)
   {
      this.featuredImage = featuredImage;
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
   public CmsBlogPost withMetaTitle(String metaTitle)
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
   public CmsBlogPost withMetaDescription(String metaDescription)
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
   public CmsBlogPost withMetaKeywords(String metaKeywords)
   {
      this.metaKeywords = metaKeywords;
      return (this);
   }



   /*******************************************************************************
    ** Getter for readTime
    *******************************************************************************/
   public Integer getReadTime()
   {
      return (this.readTime);
   }



   /*******************************************************************************
    ** Setter for readTime
    *******************************************************************************/
   public void setReadTime(Integer readTime)
   {
      this.readTime = readTime;
   }



   /*******************************************************************************
    ** Fluent setter for readTime
    *******************************************************************************/
   public CmsBlogPost withReadTime(Integer readTime)
   {
      this.readTime = readTime;
      return (this);
   }



   /*******************************************************************************
    ** Getter for viewCount
    *******************************************************************************/
   public Long getViewCount()
   {
      return (this.viewCount);
   }



   /*******************************************************************************
    ** Setter for viewCount
    *******************************************************************************/
   public void setViewCount(Long viewCount)
   {
      this.viewCount = viewCount;
   }



   /*******************************************************************************
    ** Fluent setter for viewCount
    *******************************************************************************/
   public CmsBlogPost withViewCount(Long viewCount)
   {
      this.viewCount = viewCount;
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
   public CmsBlogPost withIsFeatured(Boolean isFeatured)
   {
      this.isFeatured = isFeatured;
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
   public CmsBlogPost withExcerpt(String excerpt)
   {
      this.excerpt = excerpt;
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
   public CmsBlogPost withCreateDate(Instant createDate)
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
   public CmsBlogPost withModifyDate(Instant modifyDate)
   {
      this.modifyDate = modifyDate;
      return (this);
   }

}
