# Shift Drop Block

A small RuneLite plugin that prevents accidental shift-click drops on specific inventory slots or items.

## What it does

When you have the shift-click-to-drop swapper enabled, the plugin intercepts drop actions on configured inventory positions and cancels them silently. Useful for salvaging routines where you're rapidly clearing junk and want to guard against fat-fingering a valuable item.

## Configuration

**Protected slots** — comma-separated inventory slot indices (0–27) to block. Slot numbering is left-to-right, top-to-bottom, starting at 0.

**Protected item IDs** — comma-separated item IDs to block (used when "Protect by item ID" is enabled).

**Protect by item ID** — toggle between slot-based and item-ID-based protection. Item-ID mode survives inventory rearranging.

## License

BSD 2-Clause. See LICENSE.