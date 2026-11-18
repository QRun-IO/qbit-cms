# Changelog

All notable changes to this project are documented here. The format follows Keep a Changelog; versions follow semantic versioning.

## [Unreleased]

### Added
- Repository scaffold: build, CI and repository standard files.
- `CmsQBitProducer` and `CmsQBitConfig`: table prefix `cms_`, name prefix `cms`, permission base `cms`, namespaces for a second install, validation, and a collision check against names already on the instance.
- `CmsFeature` flags with dependencies. `CORE` is implemented; the other features are rejected until they ship.
- CORE tables as standard QQQ tables: site, domain, redirect, redirect type, page, page type, page section, page section type, snippet, menu and menu item. Each comes with a possible-value source, child lists on parent records, associations (`page.sections`, `menu.items`) and field audit when the host has QQQ audit tables.
- The CMS app with one home per area (Sites, Pages, Navigation). The homes show only real data read as the user and are readable at any width.
- Permissions: per-table rules, `CmsRole` bundles, `CmsSecurity.applySessionPermissions`, and `openReads`.
- Startup schema check (`startupMode` `FAIL_FAST`, `DEGRADED`, `SKIP`).
- The content features `MEDIA`, `BLOG`, `PROJECTS` and `PHOTOS`, as standard QQQ tables with the kof22 fields: media and media types; blogs, blog types, authors, blog tags, blog posts, their tags, their media and related versions; project categories, projects and project updates; album folders, photo albums, photos, photo tags and their links. Each table has a possible-value source, child lists on its parents' records, associations (`blog.tags`, `blog_post.tags`, `blog_post.media`, `project.updates`, `photo_album.photos`, `photo.tags`), per-table permission rules and field audit when the host has QQQ audit tables.
- Four more areas in the CMS app, each with its own home: Media, Blogs, Projects and Photos.
- Value lists as possible-value sources named with the table prefix: `media_rendition_format`, `media_cache_class`, `content_channel`, `content_format`, `content_version_status` and `project_status`.
- File previews on the fields that hold an image's or a file's address, and help text on the media type settings (`CmsTableDefinition` `imagePreview`, `filePreview`, `help`).
- A field whose possible-value source is one of these value lists takes only the values of its list: `CmsValueListCheck` puts an error on a record that an insert or an edit gives another value (QQQ offers such a list in a form but accepts any value in a write), and the changelog guards the same columns with check constraints.
- Features depend on each other without being welded together: a feature that is off produces nothing, and a field, a child list or a foreign key that links two features exists only when both are on.
- Not in this version: file upload, storage and renditions (a media record points at a file by its address, and the image address fields of content are plain fields), the publishing processes, the content stream, the Site API, and the lookup filter that limits a project's category to its own site.

### Schema changes
- `1.0.0` baseline: a prefix-parameterized Liquibase changelog (`qbit-cms/db/changelog/qbit-cms.changelog.yaml`, logical path `qbit-cms/changelog`). It creates the CORE tables with the kof22 column types, adds their foreign keys and indexes, and seeds generic reference data. Feature sections are gated by `cms.features`, and a name collision halts the install. Reference DDL is in `docs/ddl/postgres.sql`.
- `1.0.0` content tables, appended to the same changelog: `1.0.0-create-<table>` for the eighteen tables of `MEDIA`, `BLOG`, `PROJECTS` and `PHOTOS`, `1.0.0-constraints-<feature>` for each feature's foreign keys and indexes, `1.0.0-constraints-blog-projects` and `1.0.0-constraints-photos-projects` for the links between two features, and `1.0.0-seed-media_type` and `1.0.0-seed-blog_type` for generic reference data. Each is gated by `cms.features` and by the features it needs. `1.0.0-guard-existing-content-tables` halts the install when a table with one of these names already exists; it runs once, not on every run. Check constraints as in kof22: the value-list columns of `media_type`, `blog_post_version` and `project` (the project status check is new), `media_type.max_file_size_mb` above zero and the focal point of a project's image between 0 and 100. `project_category.section` is optional (kof22 requires it); latitude and longitude columns are `DOUBLE PRECISION` as in kof22. A host that already runs `CORE` gets the content tables at its next migration run unless its `cms.features` leaves them out.
