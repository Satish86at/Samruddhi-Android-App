
package in.samruddhi.multiservices

import android.app.Activity
import android.os.Bundle
import android.webkit.WebView
import android.webkit.WebViewClient
import android.graphics.Color
import android.view.Gravity
import android.widget.TextView

class MainActivity : Activity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        try {
            val webView = WebView(this)
            webView.setBackgroundColor(Color.WHITE)
            webView.settings.javaScriptEnabled = true
            webView.settings.domStorageEnabled = true
            webView.webViewClient = WebViewClient()

            webView.loadDataWithBaseURL(
                null,
                """
                <html>
                <body style="background:#f2f6fc;text-align:center;padding:40px;font-family:sans-serif">
                <h1 style="color:#123a72">समृद्धी मल्टी सर्विसेस</h1>
                <h2 style="color:green">टेस्ट यशस्वी!</h2>
                <p>आपले Android ॲप व्यवस्थित सुरू झाले आहे.</p>
                </body>
                </html>
                """.trimIndent(),
                "text/html",
                "UTF-8",
                null
            )

            setContentView(webView)

        } catch (e: Exception) {
            val message = TextView(this)
            message.text = "त्रुटी: ${e.message}"
            message.textSize = 18f
            message.setTextColor(Color.RED)
            message.gravity = Gravity.CENTER
            setContentView(message)
        }
    }
}
