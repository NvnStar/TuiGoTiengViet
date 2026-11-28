package com.tuigo.ime

internal data class KeyboardRowFit(
    val keyHeight: Float,
    val gap: Float,
    val padTop: Float,
    val padBottom: Float,
)

internal fun fitKeyboardRows(
    rowCount: Int,
    availableHeight: Float?,
    measurementIsCurrent: Boolean,
    preferredKeyHeight: Float,
    preferredGap: Float,
    preferredPadTop: Float,
    preferredPadBottom: Float,
): KeyboardRowFit {
    val preferred = KeyboardRowFit(
        keyHeight = preferredKeyHeight,
        gap = preferredGap,
        padTop = preferredPadTop,
        padBottom = preferredPadBottom,
    )
    if (!measurementIsCurrent || availableHeight == null || rowCount <= 0) return preferred

    val natural = preferredPadTop + preferredPadBottom +
        rowCount * preferredKeyHeight + (rowCount - 1) * preferredGap
    if (natural <= availableHeight + 0.5f) return preferred

    val header = (preferredPadTop + preferredPadBottom).coerceAtMost(availableHeight * 0.2f)
    val gaps = (rowCount - 1) * preferredGap
    val scale = ((availableHeight - header) / (rowCount * preferredKeyHeight + gaps))
        .coerceAtLeast(0.1f)
    val padding = preferredPadTop + preferredPadBottom
    val padTop = if (padding > 0f) preferredPadTop * (header / padding) else 0f
    return KeyboardRowFit(
        keyHeight = preferredKeyHeight * scale,
        gap = preferredGap * scale,
        padTop = padTop,
        padBottom = header - padTop,
    )
}
