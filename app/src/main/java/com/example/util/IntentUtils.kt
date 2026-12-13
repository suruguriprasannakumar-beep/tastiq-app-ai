package com.example.util

import android.content.ClipData
import android.content.ClipboardManager
import android.content.Context
import android.content.Intent
import android.net.Uri
import android.widget.Toast
import com.example.data.MenuRepository
import java.net.URLEncoder

object IntentUtils {

    fun dialKitchen(context: Context) {
        val intent = Intent(Intent.ACTION_DIAL, Uri.parse("tel:${MenuRepository.KITCHEN_PHONE}"))
        tryStartActivity(context, intent, "Unable to open phone dialer")
    }

    fun openWhatsAppOrder(context: Context, message: String) {
        val encoded = URLEncoder.encode(message, "UTF-8")
        val url = "https://wa.me/${MenuRepository.WHATSAPP_COUNTRY_PREFIX}${MenuRepository.KITCHEN_PHONE}?text=$encoded"
        val intent = Intent(Intent.ACTION_VIEW, Uri.parse(url))
        val launched = tryStartActivity(context, intent, "Opening WhatsApp...")
        if (!launched) {
            copyToClipboard(context, "TASTIQ Order", message)
            Toast.makeText(
                context,
                "WhatsApp not found. Order details copied—please send to ${MenuRepository.KITCHEN_PHONE}.",
                Toast.LENGTH_LONG
            ).show()
        }
    }

    fun openUpiPayment(context: Context, amount: Int, note: String) {
        val encodedName = Uri.encode(MenuRepository.KITCHEN_NAME)
        val encodedNote = Uri.encode(note)
        val upiUri = Uri.parse(
            "upi://pay?pa=${MenuRepository.KITCHEN_PHONE}@upi&pn=$encodedName&tn=$encodedNote&am=$amount&cu=INR"
        )
        val intent = Intent(Intent.ACTION_VIEW, upiUri)
        val chooser = Intent.createChooser(intent, "Pay ₹$amount via UPI")
        val launched = tryStartActivity(context, chooser, "")
        if (!launched) {
            copyToClipboard(context, "TASTIQ UPI Number", MenuRepository.KITCHEN_PHONE)
            Toast.makeText(
                context,
                "No UPI app found on device. Pay to ${MenuRepository.KITCHEN_PHONE} (copied to clipboard).",
                Toast.LENGTH_LONG
            ).show()
        }
    }

    fun copyToClipboard(context: Context, label: String, text: String) {
        val clipboard = context.getSystemService(Context.CLIPBOARD_SERVICE) as? ClipboardManager
        clipboard?.setPrimaryClip(ClipData.newPlainText(label, text))
    }

    private fun tryStartActivity(context: Context, intent: Intent, fallbackMessage: String): Boolean {
        return try {
            context.startActivity(intent)
            true
        } catch (_: Exception) {
            if (fallbackMessage.isNotBlank()) {
                Toast.makeText(context, fallbackMessage, Toast.LENGTH_SHORT).show()
            }
            false
        }
    }
}
