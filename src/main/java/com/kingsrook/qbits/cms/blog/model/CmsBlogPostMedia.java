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
 ** A media file attached to a post, in order, with the text shown with it.
 **
 ** The physical table name is the configured prefix plus TABLE_NAME (for
 ** example cms_blog_post_media); possible-value source names on the fields are
 ** logical and get the same prefix when the table is built.
 *******************************************************************************/
public class CmsBlogPostMedia extends QRecordEntity
{
   public static final String TABLE_NAME = "blog_post_media";

   @QField(isEditable = false, isPrimaryKey = true)
   private Long id;

   @QField(isRequired = true, possibleValueSourceName = "blog_post", label = "Blog Post")
   private Long blogPostId;

   @QField(isRequired = true, possibleValueSourceName = "media", label = "Media")
   private Long mediaId;

   @QField(isRequired = true, defaultValue = "0")
   private Integer sortOrder;

   @QField(maxLength = 1000, valueTooLongBehavior = ValueTooLongBehavior.ERROR, label = "Alt text")
   private String altText;

   @QField(maxLength = 2000, valueTooLongBehavior = ValueTooLongBehavior.ERROR)
   private String caption;

   @QField(isRequired = true, maxLength = 1000, valueTooLongBehavior = ValueTooLongBehavior.ERROR, gridColumns = 12, label = "URL")
   private String url;

   @QField(maxLength = 1000, valueTooLongBehavior = ValueTooLongBehavior.ERROR, gridColumns = 12, label = "Thumbnail URL")
   private String thumbnailUrl;

   @QField(displayFormat = DisplayFormat.COMMAS)
   private Integer width;

   @QField(displayFormat = DisplayFormat.COMMAS)
   private Integer height;

   @QField(isEditable = false, dynamicDefaultValueBehavior = DynamicDefaultValueBehavior.CREATE_DATE)
   private Instant createDate;

   @QField(isEditable = false, dynamicDefaultValueBehavior = DynamicDefaultValueBehavior.MODIFY_DATE)
   private Instant modifyDate;



   /*******************************************************************************
    ** Default constructor
    *******************************************************************************/
   public CmsBlogPostMedia()
   {
   }



   /*******************************************************************************
    ** Constructor that takes a QRecord
    *******************************************************************************/
   public CmsBlogPostMedia(QRecord record) throws QException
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
   public CmsBlogPostMedia withId(Long id)
   {
      this.id = id;
      return (this);
   }



   /*******************************************************************************
    ** Getter for blogPostId
    *******************************************************************************/
   public Long getBlogPostId()
   {
      return (this.blogPostId);
   }



   /*******************************************************************************
    ** Setter for blogPostId
    *******************************************************************************/
   public void setBlogPostId(Long blogPostId)
   {
      this.blogPostId = blogPostId;
   }



   /*******************************************************************************
    ** Fluent setter for blogPostId
    *******************************************************************************/
   public CmsBlogPostMedia withBlogPostId(Long blogPostId)
   {
      this.blogPostId = blogPostId;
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
   public CmsBlogPostMedia withMediaId(Long mediaId)
   {
      this.mediaId = mediaId;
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
   public CmsBlogPostMedia withSortOrder(Integer sortOrder)
   {
      this.sortOrder = sortOrder;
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
   public CmsBlogPostMedia withAltText(String altText)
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
   public CmsBlogPostMedia withCaption(String caption)
   {
      this.caption = caption;
      return (this);
   }



   /*******************************************************************************
    ** Getter for url
    *******************************************************************************/
   public String getUrl()
   {
      return (this.url);
   }



   /*******************************************************************************
    ** Setter for url
    *******************************************************************************/
   public void setUrl(String url)
   {
      this.url = url;
   }



   /*******************************************************************************
    ** Fluent setter for url
    *******************************************************************************/
   public CmsBlogPostMedia withUrl(String url)
   {
      this.url = url;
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
   public CmsBlogPostMedia withThumbnailUrl(String thumbnailUrl)
   {
      this.thumbnailUrl = thumbnailUrl;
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
   public CmsBlogPostMedia withWidth(Integer width)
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
   public CmsBlogPostMedia withHeight(Integer height)
   {
      this.height = height;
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
   public CmsBlogPostMedia withCreateDate(Instant createDate)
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
   public CmsBlogPostMedia withModifyDate(Instant modifyDate)
   {
      this.modifyDate = modifyDate;
      return (this);
   }

}
