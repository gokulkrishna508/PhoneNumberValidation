package com.example.phonenumber

import com.google.i18n.phonenumbers.PhoneNumberUtil
import com.google.i18n.phonenumbers.Phonenumber

class NumberValidator {
    private val phoneUtil = PhoneNumberUtil.getInstance()

    /**
     * Checks if a number is valid for a specific calling code.
     * @param callingCode: The country dialing code (e.g., 91, 971)
     * @param rawNumber: The user input (e.g., "000990000", "55512345")
     */
    fun isNumberBlockedOrInvalid(callingCode: Int, rawNumber: String): Boolean {
        // 1. Get the Region Code (e.g., 91 -> "IN", 971 -> "AE")
        // "ZZ" is returned if the code is invalid
        val regionCode = phoneUtil.getRegionCodeForCountryCode(callingCode)
        if (regionCode == "ZZ") {
            println("Invalid Country Code: $callingCode")
            return true // Treat as blocked/invalid
        }

        return try {
            // 2. Parse the number with that region context
            val numberProto = phoneUtil.parse(rawNumber, regionCode)

            // 3. Check STRICT validity
            // This is where "00099..." gets blocked.
            // isValidNumber checks prefix rules, length, and starting digits.
            val isValid = !phoneUtil.isValidNumber(numberProto)

            // If it is NOT valid, it effectively falls into your "blocked" list
            !isValid

        } catch (e: Exception) {
            // If parsing fails (e.g., contains letters), it is invalid
            true
        }
    }
}