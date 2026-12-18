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
 ** A person who writes posts.
 **
 ** The physical table name is the configured prefix plus TABLE_NAME (for
 ** example cms_author); possible-value source names on the fields are
 ** logical and get the same prefix when the table is built.
 *******************************************************************************/
public class CmsAuthor extends QRecordEntity
{
   public static final String TABLE_NAME = "author";

   @QField(isEditable = false, isPrimaryKey = true)
   private Long id;

   @QField(isRequired = true, maxLength = 40, valueTooLongBehavior = ValueTooLongBehavior.ERROR)
   private String name;

   @QField(isRequired = true, maxLength = 20, valueTooLongBehavior = ValueTooLongBehavior.ERROR)
   private String shortName;

   @QField(maxLength = 255, valueTooLongBehavior = ValueTooLongBehavior.ERROR, gridColumns = 12)
   private String description;

   @QField(isRequired = true, maxLength = 40, valueTooLongBehavior = ValueTooLongBehavior.ERROR)
   private String slug;

   @QField(maxLength = 255, valueTooLongBehavior = ValueTooLongBehavior.ERROR, gridColumns = 12)
   private String email;

   @QField(possibleValueSourceName = "media", label = "Profile Media")
   private Long profileMediaId;

   @QField(maxLength = 500, valueTooLongBehavior = ValueTooLongBehavior.ERROR, gridColumns = 12, label = "Profile Image URL")
   private String profileImageUrl;

   @QField(maxLength = 255, valueTooLongBehavior = ValueTooLongBehavior.ERROR, gridColumns = 12)
   private String website;

   @QField(gridColumns = 12)
   private String socialLinks;

   @QField(defaultValue = "true")
   private Boolean isActive;

   @QField
   private Integer displayOrder;

   @QField(isEditable = false, dynamicDefaultValueBehavior = DynamicDefaultValueBehavior.CREATE_DATE)
   private Instant createDate;

   @QField(isEditable = false, dynamicDefaultValueBehavior = DynamicDefaultValueBehavior.MODIFY_DATE)
   private Instant modifyDate;



   /*******************************************************************************
    ** Default constructor
    *******************************************************************************/
   public CmsAuthor()
   {
   }



   /*******************************************************************************
    ** Constructor that takes a QRecord
    *******************************************************************************/
   public CmsAuthor(QRecord record) throws QException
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
   public CmsAuthor withId(Long id)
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
   public CmsAuthor withName(String name)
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
   public CmsAuthor withShortName(String shortName)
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
   public CmsAuthor withDescription(String description)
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
   public CmsAuthor withSlug(String slug)
   {
      this.slug = slug;
      return (this);
   }



   /*******************************************************************************
    ** Getter for email
    *******************************************************************************/
   public String getEmail()
   {
      return (this.email);
   }



   /*******************************************************************************
    ** Setter for email
    *******************************************************************************/
   public void setEmail(String email)
   {
      this.email = email;
   }



   /*******************************************************************************
    ** Fluent setter for email
    *******************************************************************************/
   public CmsAuthor withEmail(String email)
   {
      this.email = email;
      return (this);
   }



   /*******************************************************************************
    ** Getter for profileMediaId
    *******************************************************************************/
   public Long getProfileMediaId()
   {
      return (this.profileMediaId);
   }



   /*******************************************************************************
    ** Setter for profileMediaId
    *******************************************************************************/
   public void setProfileMediaId(Long profileMediaId)
   {
      this.profileMediaId = profileMediaId;
   }



   /*******************************************************************************
    ** Fluent setter for profileMediaId
    *******************************************************************************/
   public CmsAuthor withProfileMediaId(Long profileMediaId)
   {
      this.profileMediaId = profileMediaId;
      return (this);
   }



   /*******************************************************************************
    ** Getter for profileImageUrl
    *******************************************************************************/
   public String getProfileImageUrl()
   {
      return (this.profileImageUrl);
   }



   /*******************************************************************************
    ** Setter for profileImageUrl
    *******************************************************************************/
   public void setProfileImageUrl(String profileImageUrl)
   {
      this.profileImageUrl = profileImageUrl;
   }



   /*******************************************************************************
    ** Fluent setter for profileImageUrl
    *******************************************************************************/
   public CmsAuthor withProfileImageUrl(String profileImageUrl)
   {
      this.profileImageUrl = profileImageUrl;
      return (this);
   }



   /*******************************************************************************
    ** Getter for website
    *******************************************************************************/
   public String getWebsite()
   {
      return (this.website);
   }



   /*******************************************************************************
    ** Setter for website
    *******************************************************************************/
   public void setWebsite(String website)
   {
      this.website = website;
   }



   /*******************************************************************************
    ** Fluent setter for website
    *******************************************************************************/
   public CmsAuthor withWebsite(String website)
   {
      this.website = website;
      return (this);
   }



   /*******************************************************************************
    ** Getter for socialLinks
    *******************************************************************************/
   public String getSocialLinks()
   {
      return (this.socialLinks);
   }



   /*******************************************************************************
    ** Setter for socialLinks
    *******************************************************************************/
   public void setSocialLinks(String socialLinks)
   {
      this.socialLinks = socialLinks;
   }



   /*******************************************************************************
    ** Fluent setter for socialLinks
    *******************************************************************************/
   public CmsAuthor withSocialLinks(String socialLinks)
   {
      this.socialLinks = socialLinks;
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
   public CmsAuthor withIsActive(Boolean isActive)
   {
      this.isActive = isActive;
      return (this);
   }



   /*******************************************************************************
    ** Getter for displayOrder
    *******************************************************************************/
   public Integer getDisplayOrder()
   {
      return (this.displayOrder);
   }



   /*******************************************************************************
    ** Setter for displayOrder
    *******************************************************************************/
   public void setDisplayOrder(Integer displayOrder)
   {
      this.displayOrder = displayOrder;
   }



   /*******************************************************************************
    ** Fluent setter for displayOrder
    *******************************************************************************/
   public CmsAuthor withDisplayOrder(Integer displayOrder)
   {
      this.displayOrder = displayOrder;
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
   public CmsAuthor withCreateDate(Instant createDate)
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
   public CmsAuthor withModifyDate(Instant modifyDate)
   {
      this.modifyDate = modifyDate;
      return (this);
   }

}
