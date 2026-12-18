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


/*******************************************************************************
 ** One tag on one post.
 **
 ** The physical table name is the configured prefix plus TABLE_NAME (for
 ** example cms_blog_post_tag_int); possible-value source names on the fields are
 ** logical and get the same prefix when the table is built.
 *******************************************************************************/
public class CmsBlogPostTag extends QRecordEntity
{
   public static final String TABLE_NAME = "blog_post_tag_int";

   @QField(isEditable = false, isPrimaryKey = true)
   private Long id;

   @QField(isRequired = true, possibleValueSourceName = "blog_post", label = "Blog Post")
   private Long blogPostId;

   @QField(isRequired = true, possibleValueSourceName = "blog_tag", label = "Blog Tag")
   private Long blogTagId;

   @QField(isEditable = false, dynamicDefaultValueBehavior = DynamicDefaultValueBehavior.CREATE_DATE)
   private Instant createDate;

   @QField(isEditable = false, dynamicDefaultValueBehavior = DynamicDefaultValueBehavior.MODIFY_DATE)
   private Instant modifyDate;



   /*******************************************************************************
    ** Default constructor
    *******************************************************************************/
   public CmsBlogPostTag()
   {
   }



   /*******************************************************************************
    ** Constructor that takes a QRecord
    *******************************************************************************/
   public CmsBlogPostTag(QRecord record) throws QException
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
   public CmsBlogPostTag withId(Long id)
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
   public CmsBlogPostTag withBlogPostId(Long blogPostId)
   {
      this.blogPostId = blogPostId;
      return (this);
   }



   /*******************************************************************************
    ** Getter for blogTagId
    *******************************************************************************/
   public Long getBlogTagId()
   {
      return (this.blogTagId);
   }



   /*******************************************************************************
    ** Setter for blogTagId
    *******************************************************************************/
   public void setBlogTagId(Long blogTagId)
   {
      this.blogTagId = blogTagId;
   }



   /*******************************************************************************
    ** Fluent setter for blogTagId
    *******************************************************************************/
   public CmsBlogPostTag withBlogTagId(Long blogTagId)
   {
      this.blogTagId = blogTagId;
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
   public CmsBlogPostTag withCreateDate(Instant createDate)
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
   public CmsBlogPostTag withModifyDate(Instant modifyDate)
   {
      this.modifyDate = modifyDate;
      return (this);
   }

}
