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
 ** A version of a piece of content written for another channel (LinkedIn,
 ** Medium and so on). It belongs to one post, one project or one project
 ** update.
 **
 ** The physical table name is the configured prefix plus TABLE_NAME (for
 ** example cms_blog_post_version); possible-value source names on the fields are
 ** logical and get the same prefix when the table is built.
 *******************************************************************************/
public class CmsBlogPostVersion extends QRecordEntity
{
   public static final String TABLE_NAME = "blog_post_version";

   @QField(isEditable = false, isPrimaryKey = true)
   private Long id;

   @QField(possibleValueSourceName = "blog_post", label = "Blog Post")
   private Long blogPostId;

   @QField(possibleValueSourceName = "project", label = "Project")
   private Long projectId;

   @QField(possibleValueSourceName = "project_update", label = "Project Update")
   private Long projectUpdateId;

   @QField(isRequired = true, maxLength = 100, valueTooLongBehavior = ValueTooLongBehavior.ERROR)
   private String name;

   @QField(isRequired = true, maxLength = 100, valueTooLongBehavior = ValueTooLongBehavior.ERROR)
   private String variantKey;

   @QField(isRequired = true, maxLength = 40, valueTooLongBehavior = ValueTooLongBehavior.ERROR, possibleValueSourceName = "content_channel")
   private String channel;

   @QField(maxLength = 200, valueTooLongBehavior = ValueTooLongBehavior.ERROR)
   private String title;

   @QField(isRequired = true, gridColumns = 12)
   private String content;

   @QField(isRequired = true, maxLength = 20, defaultValue = "MARKDOWN", possibleValueSourceName = "content_format")
   private String contentFormat;

   @QField(isRequired = true, maxLength = 20, defaultValue = "DRAFT", possibleValueSourceName = "content_version_status")
   private String status;

   @QField(maxLength = 64, valueTooLongBehavior = ValueTooLongBehavior.ERROR)
   private String sourceDigest;

   @QField(maxLength = 64, valueTooLongBehavior = ValueTooLongBehavior.ERROR)
   private String sourceCommit;

   @QField(maxLength = 2000, valueTooLongBehavior = ValueTooLongBehavior.ERROR, gridColumns = 12, label = "Published URL")
   private String publishedUrl;

   @QField
   private Instant publishedDate;

   @QField(isEditable = false, dynamicDefaultValueBehavior = DynamicDefaultValueBehavior.CREATE_DATE)
   private Instant createDate;

   @QField(isEditable = false, dynamicDefaultValueBehavior = DynamicDefaultValueBehavior.MODIFY_DATE)
   private Instant modifyDate;



   /*******************************************************************************
    ** Default constructor
    *******************************************************************************/
   public CmsBlogPostVersion()
   {
   }



   /*******************************************************************************
    ** Constructor that takes a QRecord
    *******************************************************************************/
   public CmsBlogPostVersion(QRecord record) throws QException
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
   public CmsBlogPostVersion withId(Long id)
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
   public CmsBlogPostVersion withBlogPostId(Long blogPostId)
   {
      this.blogPostId = blogPostId;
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
   public CmsBlogPostVersion withProjectId(Long projectId)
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
   public CmsBlogPostVersion withProjectUpdateId(Long projectUpdateId)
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
   public CmsBlogPostVersion withName(String name)
   {
      this.name = name;
      return (this);
   }



   /*******************************************************************************
    ** Getter for variantKey
    *******************************************************************************/
   public String getVariantKey()
   {
      return (this.variantKey);
   }



   /*******************************************************************************
    ** Setter for variantKey
    *******************************************************************************/
   public void setVariantKey(String variantKey)
   {
      this.variantKey = variantKey;
   }



   /*******************************************************************************
    ** Fluent setter for variantKey
    *******************************************************************************/
   public CmsBlogPostVersion withVariantKey(String variantKey)
   {
      this.variantKey = variantKey;
      return (this);
   }



   /*******************************************************************************
    ** Getter for channel
    *******************************************************************************/
   public String getChannel()
   {
      return (this.channel);
   }



   /*******************************************************************************
    ** Setter for channel
    *******************************************************************************/
   public void setChannel(String channel)
   {
      this.channel = channel;
   }



   /*******************************************************************************
    ** Fluent setter for channel
    *******************************************************************************/
   public CmsBlogPostVersion withChannel(String channel)
   {
      this.channel = channel;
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
   public CmsBlogPostVersion withTitle(String title)
   {
      this.title = title;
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
   public CmsBlogPostVersion withContent(String content)
   {
      this.content = content;
      return (this);
   }



   /*******************************************************************************
    ** Getter for contentFormat
    *******************************************************************************/
   public String getContentFormat()
   {
      return (this.contentFormat);
   }



   /*******************************************************************************
    ** Setter for contentFormat
    *******************************************************************************/
   public void setContentFormat(String contentFormat)
   {
      this.contentFormat = contentFormat;
   }



   /*******************************************************************************
    ** Fluent setter for contentFormat
    *******************************************************************************/
   public CmsBlogPostVersion withContentFormat(String contentFormat)
   {
      this.contentFormat = contentFormat;
      return (this);
   }



   /*******************************************************************************
    ** Getter for status
    *******************************************************************************/
   public String getStatus()
   {
      return (this.status);
   }



   /*******************************************************************************
    ** Setter for status
    *******************************************************************************/
   public void setStatus(String status)
   {
      this.status = status;
   }



   /*******************************************************************************
    ** Fluent setter for status
    *******************************************************************************/
   public CmsBlogPostVersion withStatus(String status)
   {
      this.status = status;
      return (this);
   }



   /*******************************************************************************
    ** Getter for sourceDigest
    *******************************************************************************/
   public String getSourceDigest()
   {
      return (this.sourceDigest);
   }



   /*******************************************************************************
    ** Setter for sourceDigest
    *******************************************************************************/
   public void setSourceDigest(String sourceDigest)
   {
      this.sourceDigest = sourceDigest;
   }



   /*******************************************************************************
    ** Fluent setter for sourceDigest
    *******************************************************************************/
   public CmsBlogPostVersion withSourceDigest(String sourceDigest)
   {
      this.sourceDigest = sourceDigest;
      return (this);
   }



   /*******************************************************************************
    ** Getter for sourceCommit
    *******************************************************************************/
   public String getSourceCommit()
   {
      return (this.sourceCommit);
   }



   /*******************************************************************************
    ** Setter for sourceCommit
    *******************************************************************************/
   public void setSourceCommit(String sourceCommit)
   {
      this.sourceCommit = sourceCommit;
   }



   /*******************************************************************************
    ** Fluent setter for sourceCommit
    *******************************************************************************/
   public CmsBlogPostVersion withSourceCommit(String sourceCommit)
   {
      this.sourceCommit = sourceCommit;
      return (this);
   }



   /*******************************************************************************
    ** Getter for publishedUrl
    *******************************************************************************/
   public String getPublishedUrl()
   {
      return (this.publishedUrl);
   }



   /*******************************************************************************
    ** Setter for publishedUrl
    *******************************************************************************/
   public void setPublishedUrl(String publishedUrl)
   {
      this.publishedUrl = publishedUrl;
   }



   /*******************************************************************************
    ** Fluent setter for publishedUrl
    *******************************************************************************/
   public CmsBlogPostVersion withPublishedUrl(String publishedUrl)
   {
      this.publishedUrl = publishedUrl;
      return (this);
   }



   /*******************************************************************************
    ** Getter for publishedDate
    *******************************************************************************/
   public Instant getPublishedDate()
   {
      return (this.publishedDate);
   }



   /*******************************************************************************
    ** Setter for publishedDate
    *******************************************************************************/
   public void setPublishedDate(Instant publishedDate)
   {
      this.publishedDate = publishedDate;
   }



   /*******************************************************************************
    ** Fluent setter for publishedDate
    *******************************************************************************/
   public CmsBlogPostVersion withPublishedDate(Instant publishedDate)
   {
      this.publishedDate = publishedDate;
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
   public CmsBlogPostVersion withCreateDate(Instant createDate)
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
   public CmsBlogPostVersion withModifyDate(Instant modifyDate)
   {
      this.modifyDate = modifyDate;
      return (this);
   }

}
