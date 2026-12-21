---
name: design
description: Create a design.md that describes how an Android feature looks, feels and moves, from screenshots, a Figma file, or a conversation about the style the developer wants. Use when a feature has new or changed UI, when the developer shares a mockup, screenshot or Figma link, or when they want to decide the look, mood, layout or transitions of a screen. Optional phase.
argument-hint: "[feature name, plus Figma link, screenshots or a description]"
---

# Design

## Purpose

Agree on how the feature looks and feels before writing any UI code. This phase is optional. Skip it when the feature has no new or changed UI.

## End goals

`docs/features/<feature>/design.md`, clear enough that the UI can be built from it without guessing.

## How to do it

If `design.md` already exists, change only what is different now.

1. **Read first.** `requirements.md` for the flow and criteria, and the project's theme, colors, typography and shared components. New screens should look like they belong to this app.
2. **Get the design** from what the developer has:
   - **Figma link:** read it with the Figma tools: layout, styles, variables, components and every variant. If you can't open it, ask for exported images.
   - **Screenshots:** describe the layout, spacing, colors and type you see. Values read from an image are estimates, so mark them with `~`.
   - **Description only:** ask the feel questions below before you draft anything, at most four per round.
3. **Fill the gaps.** Mockups usually show only the happy path. Work out the loading, empty and error states, long text, large font, small screens, and dark mode if the app has it. Ask when it is a matter of taste.
4. **Map to what exists.** Use the project's theme colors, text styles and components by name. Add a new one only when nothing fits, and say so.
5. **Show it before you finish.** Sketch each screen as a simple text wireframe, ask what feels wrong, adjust, and repeat until the developer is happy.
6. **Write `design.md`.** If a design choice changes or adds behavior, point it out and update the acceptance criteria in `requirements.md` too, so the two files agree.

## Feel questions

Ask only what you still don't know. Offer examples to choose from, because people find it easier to pick than to invent.

- **Mood:** calm or energetic? Formal or casual? Premium or playful?
- **Density:** lots of space, or lots of information?
- **Focus:** what is the one thing the user should notice or do first?
- **Motion:** quick and subtle, or expressive? How does the screen appear and leave?
- **Feedback:** what should success feel like? What should an error feel like?
- **References:** which app or screen do you like, and what about it?

Turn each answer into something that can be built. "Calm" on its own doesn't help. "Calm: one accent color, 24dp between sections, 300ms fades, no bouncing" does.

## Output

```
# <Feature> design
Source: Figma link, screenshots or conversation

## Feel                  mood words, and the rule each one leads to
## Styles                table: use | theme token | value (mark new tokens "new")
## Screens               for each screen, sheet or dialog:
                         - wireframe
                         - components: existing name, or "new"
                         - states: loading, empty, error, content, and any others
                         - acceptance criteria it covers (AC-1, AC-3)
## Interactions          table: user action | what happens | animation and duration
## Text                  the exact words for titles, buttons, messages
## Accessibility         labels, touch size (48dp or more), contrast, large font
## Open points           what still needs a designer or the developer
```

## When finished

Show the wireframes and list anything that is new in the design system. The next phase is `splitting` if the feature is big, otherwise `planning`.
