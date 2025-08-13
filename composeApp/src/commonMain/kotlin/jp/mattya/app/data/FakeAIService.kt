package jp.mattya.app.data

import kotlinx.coroutines.delay
import kotlin.random.Random

class FakeAIService {
    
    private val responses = listOf(
        "それは興味深い質問ですね。詳しく教えていただけますか？",
        "お手伝いできることがあれば、遠慮なくお声がけください。",
        "その件について、もう少し具体的な情報を教えていただけますか？",
        "なるほど、それは良いアイデアですね！",
        "申し訳ございませんが、その件についてもう少し詳しく教えていただけますか？",
        "お役に立てて嬉しいです。他に何かご質問はありますか？",
        "それについて、いくつかの方法が考えられますね。",
        "ご質問をありがとうございます。詳しく説明させていただきますね。"
    )
    
    suspend fun getResponse(message: String): String {
        // Simulate API delay
        delay(1000 + Random.nextLong(2000))
        
        return when {
            message.contains("天気") -> "今日は晴れで、気温は25度くらいです。過ごしやすい一日になりそうですね！"
            message.contains("時間") || message.contains("何時") -> 
                "現在の時刻は午後2時30分頃です。"
            message.contains("こんにちは") || message.contains("おはよう") || message.contains("こんばんは") -> 
                "こんにちは！今日はどのようなお手伝いができますでしょうか？"
            message.contains("ありがとう") -> "どういたしまして！お役に立てて嬉しいです。"
            else -> responses.random()
        }
    }
}