package insane96mcp.insanesurvivaloverhaul.module.misc.chatformatting;

import net.minecraft.ChatFormatting;
import net.minecraft.network.chat.*;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/**
 * Turns markdown and urls in chat messages into styled components
 */
public class ChatFormatter {
    private static final Pattern URL = Pattern.compile("https?://[-a-zA-Z0-9()@:%_+.~#?&/=]+");
    private static final String URL_TRAILING_PUNCTUATION = ".,;:!?";
    //Urls are replaced by private use characters while parsing markdown, so underscores and asterisks in them aren't parsed
    private static final char PLACEHOLDER_START = '';
    private static final char PLACEHOLDER_END = '';

    private record MarkdownRule(Pattern pattern, ChatFormatting format) {}

    //On ties the first rule wins, so double delimiters must come before the single ones. Underscores must not be inside words (e.g. snake_case)
    private static final List<MarkdownRule> MARKDOWN_RULES = List.of(
            new MarkdownRule(delimited("~~", "~~"), ChatFormatting.STRIKETHROUGH),
            new MarkdownRule(Pattern.compile(delimitedRegex("\\*\\*", "\\*\\*") + "|" + delimitedRegex("(?<!\\w)__", "__(?!\\w)")), ChatFormatting.BOLD),
            new MarkdownRule(delimited("~", "~"), ChatFormatting.UNDERLINE),
            new MarkdownRule(Pattern.compile(delimitedRegex("\\*", "\\*") + "|" + delimitedRegex("(?<!\\w)_", "_(?!\\w)")), ChatFormatting.ITALIC)
    );

    private static Pattern delimited(String open, String close) {
        return Pattern.compile(delimitedRegex(Pattern.quote(open), Pattern.quote(close)));
    }

    /**
     * Text between the delimiters can't start or end with a whitespace, so e.g. "2 * 3 * 4" isn't parsed
     */
    private static String delimitedRegex(String open, String close) {
        return open + "(?!\\s)(.+?)(?<!\\s)" + close;
    }

    private final boolean markdown;
    private final boolean links;
    private final MutableComponent result = Component.empty();
    private boolean changed = false;

    private ChatFormatter(boolean markdown, boolean links) {
        this.markdown = markdown;
        this.links = links;
    }

    /**
     * Returns the content with markdown and/or links applied, or the content itself if there was nothing to format
     */
    public static Component format(Component content, boolean markdown, boolean links) {
        ChatFormatter formatter = new ChatFormatter(markdown, links);
        content.visit((style, text) -> {
            formatter.appendSegment(text, style);
            return Optional.empty();
        }, Style.EMPTY);
        return formatter.changed ? formatter.result : content;
    }

    private void appendSegment(String text, Style style) {
        List<String> urls = new ArrayList<>();
        if (this.links && !containsPlaceholders(text))
            text = this.maskUrls(text, urls);
        if (this.markdown)
            this.appendMarkdown(text, style, urls);
        else
            this.appendText(text, style, urls);
    }

    private static boolean containsPlaceholders(String text) {
        for (int i = 0; i < text.length(); i++) {
            char c = text.charAt(i);
            if (c >= PLACEHOLDER_START && c <= PLACEHOLDER_END)
                return true;
        }
        return false;
    }

    /**
     * Replaces the urls in the text with placeholder characters, adding them to the urls list
     */
    private String maskUrls(String text, List<String> urls) {
        Matcher matcher = URL.matcher(text);
        StringBuilder masked = new StringBuilder();
        int last = 0;
        while (matcher.find() && urls.size() <= PLACEHOLDER_END - PLACEHOLDER_START) {
            String url = trimUrl(matcher.group());
            masked.append(text, last, matcher.start());
            masked.append((char) (PLACEHOLDER_START + urls.size()));
            urls.add(url);
            last = matcher.start() + url.length();
        }
        if (urls.isEmpty())
            return text;
        masked.append(text, last, text.length());
        return masked.toString();
    }

    /**
     * Removes punctuation ending a sentence and unbalanced closing parenthesis from the end of the url
     */
    private static String trimUrl(String url) {
        int end = url.length();
        while (end > 0) {
            char c = url.charAt(end - 1);
            if (URL_TRAILING_PUNCTUATION.indexOf(c) != -1)
                end--;
            else if (c == ')' && url.substring(0, end).chars().filter(ch -> ch == ')').count() > url.substring(0, end).chars().filter(ch -> ch == '(').count())
                end--;
            else
                break;
        }
        return url.substring(0, end);
    }

    private void appendMarkdown(String text, Style style, List<String> urls) {
        Matcher best = null;
        ChatFormatting format = null;
        for (MarkdownRule rule : MARKDOWN_RULES) {
            Matcher matcher = rule.pattern().matcher(text);
            if (matcher.find() && (best == null || matcher.start() < best.start())) {
                best = matcher;
                format = rule.format();
            }
        }
        if (best == null) {
            this.appendText(text, style, urls);
            return;
        }
        this.changed = true;
        this.appendText(text.substring(0, best.start()), style, urls);
        String inner = best.group(1) != null ? best.group(1) : best.group(2);
        this.appendMarkdown(inner, style.applyFormat(format), urls);
        this.appendMarkdown(text.substring(best.end()), style, urls);
    }

    /**
     * Appends the text, turning the url placeholders back into clickable links
     */
    private void appendText(String text, Style style, List<String> urls) {
        int last = 0;
        for (int i = 0; i < text.length(); i++) {
            int index = text.charAt(i) - PLACEHOLDER_START;
            if (index < 0 || index >= urls.size())
                continue;
            this.appendLiteral(text.substring(last, i), style);
            String url = urls.get(index);
            this.result.append(Component.literal(url).withStyle(style
                    .withClickEvent(new ClickEvent(ClickEvent.Action.OPEN_URL, url))
                    .withHoverEvent(new HoverEvent(HoverEvent.Action.SHOW_TEXT, Component.translatable("chat.link.open")))
                    .withColor(ChatFormatting.BLUE)
                    .withUnderlined(true)));
            this.changed = true;
            last = i + 1;
        }
        this.appendLiteral(text.substring(last), style);
    }

    private void appendLiteral(String text, Style style) {
        if (!text.isEmpty())
            this.result.append(Component.literal(text).withStyle(style));
    }
}
