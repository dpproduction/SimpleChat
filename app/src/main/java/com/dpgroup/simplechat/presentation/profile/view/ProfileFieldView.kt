package com.dpgroup.simplechat.presentation.profile.view

import android.content.Context
import android.util.AttributeSet
import android.view.LayoutInflater
import androidx.constraintlayout.widget.ConstraintLayout
import com.dpgroup.simplechat.databinding.ItemProfileFieldBinding
import com.dpgroup.simplechat.presentation.profile.model.ProfileField
import androidx.core.content.withStyledAttributes
import androidx.core.view.isVisible
import com.dpgroup.simplechat.R
import com.dpgroup.simplechat.utils.hideKeyboard
import com.dpgroup.simplechat.utils.showKeyboard

class ProfileFieldView @JvmOverloads constructor(
    context: Context,
    attrs: AttributeSet? = null,
    defStyleAttr: Int = 0,
) : ConstraintLayout(context, attrs, defStyleAttr) {

    private val binding: ItemProfileFieldBinding = ItemProfileFieldBinding.inflate(
        LayoutInflater.from(context),
        this,
        true
    )

    var field: ProfileField = ProfileField.NAME

    var onUpdate: ((ProfileField, String) -> Unit)? = null

    var onFocusCallback: ((ProfileFieldView) -> Unit)? = null

    private var defaultTextValue: String? = null

    init {
        attrs?.let {
            context.withStyledAttributes(it, R.styleable.ProfileFieldView) {
                binding.title.text = getString(R.styleable.ProfileFieldView_fieldTitle) ?: ""
                val fieldInt = getInt(R.styleable.ProfileFieldView_field, 0)
                field = ProfileField.entries.toTypedArray()[fieldInt]
            }
        }

        binding.clickOverlay.isVisible = true
        binding.clickOverlay.setOnClickListener {
            activate()
        }

        binding.confirm.setOnClickListener { confirm() }
        binding.value.onFocusChangeListener = OnFocusChangeListener { _, hasFocus ->
            if (hasFocus) activate() else deactivate()
        }
    }

    fun setValue(value: String?) {
        binding.value.setText(value)
        defaultTextValue = value
    }

    private fun activate() {
        binding.clickOverlay.isVisible = false
        with(binding.value) {
            isFocusable = true
            isFocusableInTouchMode = true
            requestFocus()
            setSelection(text.length)
            showKeyboard()
        }
        binding.confirm.isVisible = true
        setBackgroundResource(R.drawable.bg_field_edit)
        onFocusCallback?.invoke(this)
    }

    fun deactivate() {
        binding.clickOverlay.isVisible = true
        binding.confirm.isVisible = false
        binding.value.setText(defaultTextValue)
        setBackgroundResource(0)
    }

    fun setEditable(isEditable: Boolean) {
        binding.clickOverlay.isEnabled = isEditable
    }

    private fun confirm() {
        val newValue = binding.value.text.toString()
        defaultTextValue = newValue
        binding.value.clearFocus()
        binding.value.hideKeyboard()
        onUpdate?.invoke(field, newValue)
    }

    fun setCustomCallback(function: () -> Unit) {
        binding.clickOverlay.setOnClickListener {
            function.invoke()
        }
    }
}
