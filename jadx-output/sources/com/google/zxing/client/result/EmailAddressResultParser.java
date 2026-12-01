package com.google.zxing.client.result;

import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.core.net.MailTo;
import com.google.zxing.Result;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public final class EmailAddressResultParser extends ResultParser {
    @Override // com.google.zxing.client.result.ResultParser
    public EmailAddressParsedResult parse(Result result) {
        String str;
        String massagedText = getMassagedText(result);
        String str2 = null;
        if (massagedText.startsWith(MailTo.MAILTO_SCHEME) || massagedText.startsWith("MAILTO:")) {
            String strSubstring = massagedText.substring(7);
            int iIndexOf = strSubstring.indexOf(63);
            if (iIndexOf >= 0) {
                strSubstring = strSubstring.substring(0, iIndexOf);
            }
            String strUrlDecode = urlDecode(strSubstring);
            Map<String, String> nameValuePairs = parseNameValuePairs(massagedText);
            if (nameValuePairs != null) {
                if (strUrlDecode.isEmpty()) {
                    strUrlDecode = nameValuePairs.get(TypedValues.TransitionType.S_TO);
                }
                str2 = nameValuePairs.get("subject");
                str = nameValuePairs.get("body");
            } else {
                str = null;
            }
            return new EmailAddressParsedResult(strUrlDecode, str2, str, massagedText);
        }
        if (!EmailDoCoMoResultParser.isBasicallyValidEmailAddress(massagedText)) {
            return null;
        }
        return new EmailAddressParsedResult(massagedText, null, null, MailTo.MAILTO_SCHEME + massagedText);
    }
}
