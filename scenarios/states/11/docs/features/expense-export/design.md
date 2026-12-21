# Expense export design
Source: conversation with the developer (no Figma, no screenshots). Reference feel: Apple Wallet (calm space, big numbers).

## Feel
| Mood word | Rule it leads to |
|---|---|
| Calm | One accent color (the existing green). 24dp between groups. Fades and slides of about 300ms. No bouncing, no shaking, no flashing. |
| Premium | Big numbers: the total is the largest text on the sheet. Soft surfaces with a large corner radius (28dp). No divider lines and no heavy borders. |
| Quiet feedback | Errors are an inline message in a softened red. No dialogs on top of dialogs. No sound or vibration. |

Focus: the chosen month first, then the total. Export is the only filled button.

## Styles
App is light only, so there is no dark variant.

| Use | Theme token | Value |
|---|---|---|
| Export button, active arrows | `colorScheme.primary` | `0xFF1B5E20` (existing) |
| Sheet background | `colorScheme.surfaceContainerLow` | Material 3 default (existing token, first use in the app) |
| Month label | `typography.headlineSmall` | 24sp (existing) |
| Total amount | `typography.displaySmall` | 36sp (existing) |
| Count line, notes | `typography.bodyMedium`, `colorScheme.onSurfaceVariant` | existing |
| Error text and icon | `colorScheme.error` | Material 3 default (existing). Softened: text uses `error`, the box uses `errorContainer` at no border. |
| Sheet corner radius | `shapes.extraLarge` | 28dp (existing) |
| Space between groups | spacing | 24dp (new, hard-coded; the app has no spacing tokens) |

Nothing new is added to the theme. Spacing is a plain 24dp value in the composable.

## Screens

### 1. Expense list (changed): top bar action
```
+--------------------------------------+
| My expenses                      [⤴] |   <- new icon action "Export"
+--------------------------------------+
|  Coffee beans                  12.99 |
|  FOOD · 2026-12-03                   |
|  ...                                 |
```
- Components: `TopAppBar` (existing) with one `IconButton` in `actions` (new action, existing component). Icon: share/upload (`Icons.Outlined.IosShare` or the closest in the icons set the project has; confirm at build time).
- States: unchanged for loading, empty, error, content. The icon shows in every state (it opens the sheet and the sheet handles empty months).
- Covers: entry point for AC-1.

### 2. Export month sheet (new)
Content, a month with expenses:
```
+--------------------------------------+
|              ───                     |   drag handle
|                                      |
|     [<]    December 2026    [>]      |   [>] disabled (grey) on the current month
|                                      |
|              $482.10                 |   total, 36sp
|           12 expenses                |
|                                      |
|  +--------------------------------+  |
|  |            Export              |  |   filled, full width, 56dp tall
|  +--------------------------------+  |
+--------------------------------------+
```
Content, an exporting state (button shows a small spinner, arrows and drag are disabled, a second tap does nothing):
```
|  +--------------------------------+  |
|  |         (spinner) Export       |  |   spinner 18dp, same label
|  +--------------------------------+  |
```
Empty month (shows as soon as the month is picked):
```
|     [<]    November 2026    [>]      |
|              $0.00                   |
|         Nothing to export for        |
|           November 2026              |
|  +--------------------------------+  |
|  |     Export   (disabled)        |  |
|  +--------------------------------+  |
```
Error (file could not be created):
```
|     [<]    December 2026    [>]      |
|              $482.10                 |
|           12 expenses                |
|  ( ! Could not create the file.  )   |   soft red box, errorContainer
|  ( Check storage and try again.  )   |
|  +--------------------------------+  |
|  |             Retry              |  |   same filled button, label becomes Retry
|  +--------------------------------+  |
```
- Components:
  - `ModalBottomSheet` (existing Material 3 component, first use in the app, so "new to the app").
  - `IconButton` x2 for the arrows (existing).
  - `Text` (existing).
  - `Button` (existing).
  - `CircularProgressIndicator` (existing, small size).
  - The soft red box is a `Surface` with `errorContainer` (existing).
  - The month switcher is a small private composable inside the feature package (new).
- States:
  - Loading (reading the month's expenses): the month label shows, the total and count are blank (no shimmer, to stay calm), and the button is disabled. It fades in to the numbers in 200ms.
  - Content: as the first wireframe.
  - Exporting: spinner in button, arrows disabled.
  - Empty: note shown, button disabled, total `$0.00`.
  - Error: error box and Retry.
- Covers: AC-1, AC-10, AC-11, AC-13, AC-14, AC-16, AC-18, AC-19.
- Month rules (AC-16): the right arrow is disabled on the current month (device date). The left arrow always works; no limit on how far back.
- Test tags (per conventions): `export_sheet`, `export_month`, `export_total`, `export_count`, `export_button`, `export_error`, `export_empty`.

## Interactions
| User action | What happens | Animation and duration |
|---|---|---|
| Tap the Export icon in the top bar | Sheet opens on the current month | Slide up and fade in, 300ms, standard ease-out |
| Tap the left arrow | Month goes back by one. Total and count update | Month text cross-fades 200ms. Total counts nothing; it just fades 200ms |
| Tap the right arrow | Month goes forward by one, only if it is not the current month | Same as the left arrow |
| Pick an empty month | Note shows, button disabled | Note fades in 200ms |
| Tap Export | Spinner appears in the button, arrows disabled, file is built | Spinner fades in 150ms |
| Export succeeds | Sheet closes, then the share sheet opens | Sheet slides down 250ms, share sheet opens after it ends |
| Export fails | Error box shows, button becomes Retry | Box fades in 200ms |
| Tap Retry | Same as tapping Export | same |
| Tap Export while exporting | Ignored (AC-14) | none |
| Swipe the sheet down, tap outside, or press back | Sheet closes. If an export is running it finishes or is cancelled cleanly (see requirements) | Slide down 250ms |
| Rotate the device | Sheet stays on the same month and state. No second share sheet (AC-13) | none |

## Text
Add to `strings.xml` with the `export_` prefix.
| Where | Text |
|---|---|
| Top bar icon (content description) | Export expenses |
| Sheet title (screen reader only, not shown) | Export expenses |
| Left arrow (content description) | Previous month |
| Right arrow (content description) | Next month |
| Month label | `December 2026` (device locale month name and year) |
| Total | `$482.10` (always USD, dot as decimal; built from cents). Negative total: `-$5.00` (minus before the `$`) |
| Count | `12 expenses` / `1 expense` / `0 expenses` |
| Empty note | Nothing to export for December 2026 |
| Button | Export |
| Button while exporting | Export (spinner added, label unchanged) |
| Error message | Could not create the file. Check your storage and try again. |
| Retry button | Retry |

## Accessibility
- Every icon has a content description (see Text). The arrows read "Previous month" and "Next month", and the disabled one is announced as disabled.
- Touch targets: top bar icon and both arrows 48dp or more. Export button 56dp tall.
- Month and total are one group read as "December 2026, 482 dollars 10 cents, 12 expenses".
- Live region: the empty note and the error box are announced when they appear.
- Contrast: white on `0xFF1B5E20` is above 4.5:1. Disabled controls are exempt, but the empty note uses `onSurfaceVariant`, which is above 4.5:1 on `surfaceContainerLow`.
- Large font: at 200% the total drops from 36sp to fit on one line (`maxLines = 1`, shrinks to the minimum of 28sp), the sheet scrolls if it gets taller than the screen, and the Export button stays reachable at the bottom.
- Do not rely on color alone for the error: it has an icon and text.

## Open points
- How far back the left arrow may go is not limited. The developer may want a floor (for example the oldest expense), but the app has no data store to ask yet (D-6).
- The exact icon: depends on which icons the project already has (it has no icons dependency listed). If `material-icons-extended` is not there, use a small vector drawable instead.
- The count and total change AC-10 and add AC-18 and AC-19 in `requirements.md` (already updated).
- Wording for the error message was proposed by us. The developer can change it.
