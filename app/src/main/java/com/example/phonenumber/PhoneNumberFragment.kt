package com.example.phonenumber

import android.app.AlertDialog
import android.content.Context
import android.os.Bundle
import android.os.Handler
import android.os.Looper
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.phonenumber.databinding.BottomSheetCountryPickerBinding
import com.example.phonenumber.databinding.FragmentPhoneNumberBinding
import com.google.android.material.bottomsheet.BottomSheetDialog

class PhoneNumberFragment : Fragment() {
    private lateinit var binding: FragmentPhoneNumberBinding
    
    private val countryCodes = listOf(
        CountryCode(91, "India"),
        CountryCode(971, "UAE"),
        CountryCode(1, "United States"),
        CountryCode(44, "United Kingdom"),
        CountryCode(61, "Australia"),
        CountryCode(81, "Japan"),
        CountryCode(49, "Germany"),
        CountryCode(33, "France"),
        CountryCode(86, "China"),
        CountryCode(55, "Brazil"),
        CountryCode(7, "Russia")
    )

    private val validator: NumberValidator = NumberValidator()
    private var selectedCountryCode: Int ?= 91

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        binding = FragmentPhoneNumberBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        setUpViews()
    }

    private fun setUpViews() = binding.apply {
        tvCountryCode.setOnClickListener {
            showCountryPicker()
        }

        btnCheckSubmit.setOnClickListener {
            val getPhoneNumber = binding.phoneEditText.text.toString().trim()
            val checkCountryCode = binding.tvCountryCode.text.toString().trim()
            if (getPhoneNumber.isNotEmpty() && checkCountryCode.isNotEmpty()) {
                selectedCountryCode?.let { callingCode ->
                    val isValid = validator.isNumberBlockedOrInvalid(callingCode = callingCode, rawNumber = getPhoneNumber)
                    if (isValid) {
                        context?.let { it1 -> showTimedDialog(it1, "Phone Number Valid") }
                    } else {
                        context?.let { it1 -> showTimedDialog(it1, "Check the format according to country") }
                    }
                }
            } else {
                Toast.makeText(context, "Field cannot be empty", Toast.LENGTH_SHORT).show()
            }
        }
    }

    private fun showCountryPicker() {
        val dialog = BottomSheetDialog(requireContext())
        val bottomSheetBinding = BottomSheetCountryPickerBinding.inflate(layoutInflater)
        dialog.setContentView(bottomSheetBinding.root)

        bottomSheetBinding.rvCountryCodes.apply {
            layoutManager = LinearLayoutManager(requireContext())
            adapter = CountryCodeAdapter(countryCodes) { selectedCountry ->
                binding.tvCountryCode.text = selectedCountry.code.toString()
                selectedCountryCode = selectedCountry.code
                dialog.dismiss()
            }
        }

        dialog.show()
    }

    fun showTimedDialog(context: Context, message: String) {
        val dialog = AlertDialog.Builder(context)
            .setMessage(message)
            .setCancelable(true)
            .create()

        dialog.show()

        // Auto dismiss after 3 seconds
        Handler(Looper.getMainLooper()).postDelayed({
            if (dialog.isShowing) {
                dialog.dismiss()
            }
        }, 3000)
    }
}

data class CountryCode(
    val code: Int? = 0,
    val countryName: String? = null
)
