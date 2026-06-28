package app.utils;

/**
 * Centralized theme constants for the dark UI design.
 * All colors, gradients, and font sizes are defined here.
 *
 * <p>SOLID — SRP: Single responsibility of providing UI theme tokens.</p>
 * <p>Design Pattern — <b>Singleton</b> with static constants for global access.</p>
 *
 * @author BudgetApp Team
 * @version 1.0
 */
public class ThemeManager {

    // ── Background Colors ─────────────────────────────────────────────────────
    public static final String BG_PRIMARY        = "#0F1117";
    public static final String BG_SECONDARY      = "#1A1D2E";
    public static final String BG_CARD           = "#1E2235";
    public static final String BG_SIDEBAR        = "#13151F";
    public static final String BG_INPUT          = "#252840";

    // ── Accent Colors ─────────────────────────────────────────────────────────
    public static final String ACCENT_BLUE       = "#4F8EF7";
    public static final String ACCENT_GREEN      = "#2ECC71";
    public static final String ACCENT_RED        = "#E74C3C";
    public static final String ACCENT_ORANGE     = "#F39C12";
    public static final String ACCENT_PURPLE     = "#9B59B6";

    // ── Text Colors ───────────────────────────────────────────────────────────
    public static final String TEXT_PRIMARY      = "#FFFFFF";
    public static final String TEXT_SECONDARY    = "#8B8FA8";
    public static final String TEXT_MUTED        = "#555870";

    // ── Gradient Strings (for -fx-background-color) ───────────────────────────
    public static final String GRAD_BLUE_PURPLE  =
            "linear-gradient(to right, #4F8EF7, #7B5EA7)";
    public static final String GRAD_GREEN_TEAL   =
            "linear-gradient(to right, #2ECC71, #1ABC9C)";
    public static final String GRAD_RED_ORANGE   =
            "linear-gradient(to right, #E74C3C, #F39C12)";
    public static final String GRAD_PURPLE_PINK  =
            "linear-gradient(to right, #9B59B6, #E91E8C)";
    public static final String GRAD_DARK_CARD    =
            "linear-gradient(to bottom right, #1E2235, #252840)";

    // ── Font Sizes ────────────────────────────────────────────────────────────
    public static final int FONT_XL              = 28;
    public static final int FONT_LG              = 20;
    public static final int FONT_MD              = 15;
    public static final int FONT_SM              = 12;

    // ── Spacing ───────────────────────────────────────────────────────────────
    public static final int PADDING_LG           = 24;
    public static final int PADDING_MD           = 16;
    public static final int PADDING_SM           = 10;
    public static final int RADIUS               = 16;
    public static final int SIDEBAR_WIDTH        = 220;

    private ThemeManager() {}
}