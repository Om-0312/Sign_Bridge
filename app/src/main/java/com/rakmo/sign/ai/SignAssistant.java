package com.rakmo.sign.ai;

import android.content.Context;
import android.content.SharedPreferences;

import com.rakmo.sign.R;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class SignAssistant {
    private static final String PREFS = "SavedPhrases";
    private final Context context;
    private final HashMap<String, Integer> phraseToVideo;

    public SignAssistant(Context ctx) {
        this.context = ctx;
        phraseToVideo = new HashMap<>();
        loadPhraseMappings();
    }

    private void loadPhraseMappings() {
        // English
        phraseToVideo.put("hello", R.raw.hello);
        phraseToVideo.put("good morning", R.raw.good_morning);
        phraseToVideo.put("good night", R.raw.good_night);
        phraseToVideo.put("thank you", R.raw.thank_you);
        phraseToVideo.put("please", R.raw.please);
        phraseToVideo.put("sorry", R.raw.sorry);
        phraseToVideo.put("excuse me", R.raw.excuse_me);
        phraseToVideo.put("yes", R.raw.yes);
        phraseToVideo.put("no", R.raw.no);
        phraseToVideo.put("help", R.raw.help);
        phraseToVideo.put("water", R.raw.water);
        phraseToVideo.put("food", R.raw.food);
        phraseToVideo.put("toilet", R.raw.toilet);
        phraseToVideo.put("how are you", R.raw.how_are_you);
        phraseToVideo.put("i'm fine", R.raw.im_fine);
        phraseToVideo.put("what's your name", R.raw.whats_your_name);
        phraseToVideo.put("i love you", R.raw.i_love_you);
        phraseToVideo.put("i'm hungry", R.raw.im_hungry);
        phraseToVideo.put("i'm thirsty", R.raw.im_thirsty);
        phraseToVideo.put("i'm lost", R.raw.im_lost);

        // Hindi
        phraseToVideo.put("नमस्ते", R.raw.hello);
        phraseToVideo.put("शुभ पूर्वाह्न", R.raw.good_morning);
        phraseToVideo.put("शुभ रात्रि", R.raw.good_night);
        phraseToVideo.put("धन्यवाद", R.raw.thank_you);
        phraseToVideo.put("कृपया", R.raw.please);
        phraseToVideo.put("मुझे खेद है", R.raw.sorry);
        phraseToVideo.put("माफ़ कीजिये", R.raw.excuse_me);
        phraseToVideo.put("हाँ", R.raw.yes);
        phraseToVideo.put("नहीं", R.raw.no);
        phraseToVideo.put("मदद", R.raw.help);
        phraseToVideo.put("पानी", R.raw.water);
        phraseToVideo.put("भोजन", R.raw.food);
        phraseToVideo.put("शौचालय", R.raw.toilet);
        phraseToVideo.put("कैसे हो", R.raw.how_are_you);
        phraseToVideo.put("मैं ठीक हूँ", R.raw.im_fine);
        phraseToVideo.put("तुम्हारा नाम क्या है", R.raw.whats_your_name);
        phraseToVideo.put("मैं तुमसे प्यार करता हूँ", R.raw.i_love_you);
        phraseToVideo.put("मैं भूखा हूँ", R.raw.im_hungry);
        phraseToVideo.put("मैं प्यासा हूँ", R.raw.im_thirsty);
        phraseToVideo.put("मैं खो गया हूँ", R.raw.im_lost);

        // Marathi
        phraseToVideo.put("नमस्कार", R.raw.hello);
        phraseToVideo.put("शुभ सकाळ", R.raw.good_morning);
        phraseToVideo.put("शुभ रात्र", R.raw.good_night);
        phraseToVideo.put("धन्यवाद", R.raw.thank_you);
        phraseToVideo.put("कृपया", R.raw.please);
        phraseToVideo.put("मला वाईट वाटते", R.raw.sorry);
        phraseToVideo.put("माफ करा", R.raw.excuse_me);
        phraseToVideo.put("हो", R.raw.yes);
        phraseToVideo.put("नाही", R.raw.no);
        phraseToVideo.put("मदत", R.raw.help);
        phraseToVideo.put("पाणी", R.raw.water);
        phraseToVideo.put("अन्न", R.raw.food);
        phraseToVideo.put("शौचालय", R.raw.toilet);
        phraseToVideo.put("तू कसा आहेस", R.raw.how_are_you);
        phraseToVideo.put("मी ठीक आहे", R.raw.im_fine);
        phraseToVideo.put("तुझे नाव काय आहे", R.raw.whats_your_name);
        phraseToVideo.put("मी तुझ्यावर प्रेम करतो", R.raw.i_love_you);
        phraseToVideo.put("मी भुका आहे", R.raw.im_hungry);
        phraseToVideo.put("मी तहानलेला आहे", R.raw.im_thirsty);
        phraseToVideo.put("मी हरवलो आहे", R.raw.im_lost);
    }

    public String interpretPhrase(String input) {
        input = input.toLowerCase().trim();

        // Fuzzy/fallback matching
        for (String key : phraseToVideo.keySet()) {
            if (input.contains(key)) return key;
        }
        return null;
    }

    public int getVideoForPhrase(String phraseKey) {
        return phraseToVideo.getOrDefault(phraseKey, -1);
    }

    public String suggestNextPhrase() {
        SharedPreferences prefs = context.getSharedPreferences(PREFS, Context.MODE_PRIVATE);
        Map<String, ?> saved = prefs.getAll();
        for (String key : phraseToVideo.keySet()) {
            if (!saved.containsKey(key)) {
                return key;
            }
        }
        return "hello";
    }

    public List<String> getAllPhrases() {
        return new ArrayList<>(phraseToVideo.keySet());
    }
}