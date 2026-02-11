package com.example.phonenumber

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.example.phonenumber.databinding.ItemCountryCodeBinding

class CountryCodeAdapter(
    private val countryCodes: List<CountryCode>,
    private val onCountrySelected: (CountryCode) -> Unit
) : RecyclerView.Adapter<CountryCodeAdapter.ViewHolder>() {

    class ViewHolder(val binding: ItemCountryCodeBinding) : RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val binding = ItemCountryCodeBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return ViewHolder(binding)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val country = countryCodes[position]
        holder.binding.tvCountryName.text = country.countryName
        holder.binding.tvCode.text = country.code.toString()
        holder.binding.root.setOnClickListener {
            onCountrySelected(country)
        }
    }

    override fun getItemCount() = countryCodes.size
}
