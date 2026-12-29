---
name: design
description: Agree on how an Android feature looks, feels and moves, from Figma, screenshots or a conversation. Use when a feature has new or changed UI, or when the developer shares a mockup or wants to decide the look of a screen. Not for writing the Compose code.
argument-hint: "[feature name, plus Figma link, screenshots or a description]"
allowed-tools: Read(/${CLAUDE_PLUGIN_ROOT}/**)
---

# Design

Agree on how the feature looks and feels before writing UI code. Optional.

## Objective

`docs/features/<feature>/design.md`, clear enough to build the UI without guessing.

## Step 1: Get the design

Read `requirements.md` and the project's theme and shared components first. Then:

- **Figma link:** read it with the Figma tools. If you can't open it, ask for exported images.
- **Screenshots:** mark values you read from an image with `~`, because they are estimates.
- **Description only:** ask the questions in [references/feel-questions.md](references/feel-questions.md), at most four per round.

## Step 2: Fill the gaps

Mockups usually show only the happy path. Add the loading, empty and error states, long text, and dark mode if the app has it. Name the project's own colors, text styles and components, and mark anything new.

## Step 3: Show it, then write it

Sketch each screen as a text wireframe and adjust until the developer is happy. Write the file with [references/design-template.md](references/design-template.md), short as in [short-docs.md](../flow/references/short-docs.md). If a choice changes behavior, update the criteria in `requirements.md` too.

**Reply:** the wireframes, and anything new in the design system. The next phase is `splitting` if the feature is big, otherwise `planning`.
