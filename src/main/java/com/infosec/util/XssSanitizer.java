package com.infosec.util;

import org.apache.commons.text.StringEscapeUtils;
import org.springframework.stereotype.Component;

@Component
public class XssSanitizer {

    public String sanitize(String input) {
        if (input == null) {
            return null;
        }
        return StringEscapeUtils.escapeHtml4(input);
    }

    public String sanitizeForJson(String input) {
        if (input == null) {
            return null;
        }
        String sanitized = StringEscapeUtils.escapeHtml4(input);
        sanitized = sanitized.replace("\n", "\\n")
                            .replace("\r", "\\r")
                            .replace("\t", "\\t");
        return sanitized;
    }
}

