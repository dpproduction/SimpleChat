package com.dpgroup.simplechat.presentation.profile

import android.net.Uri
import android.os.Bundle
import android.view.View
import androidx.activity.result.PickVisualMediaRequest
import androidx.activity.result.contract.ActivityResultContracts
import androidx.core.net.toUri
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.core.view.isVisible
import androidx.fragment.app.viewModels
import androidx.interpolator.view.animation.FastOutSlowInInterpolator
import com.dpgroup.simplechat.R
import com.dpgroup.simplechat.databinding.FragmentProfileBinding
import com.dpgroup.simplechat.domain.model.User
import com.dpgroup.simplechat.presentation.base.BaseFragment
import com.dpgroup.simplechat.presentation.profile.model.AppBarState
import com.dpgroup.simplechat.presentation.profile.model.ProfileField
import com.dpgroup.simplechat.utils.showDatePicker
import com.dpgroup.simplechat.utils.showImage
import dagger.hilt.android.AndroidEntryPoint
import dev.androidbroadcast.vbpd.viewBinding

@AndroidEntryPoint
class ProfileFragment : BaseFragment(R.layout.fragment_profile) {
    private val binding: FragmentProfileBinding by viewBinding(FragmentProfileBinding::bind)

    private val viewModel by viewModels<ProfileViewModel>()

    private var appBarState: AppBarState = AppBarState.IDLE

    private val pickAvatarLauncher =
        registerForActivityResult(ActivityResultContracts.PickVisualMedia()) { uri: Uri? ->
            uri?.let { onAvatarPicked(it) }
        }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        setupInsets(view)
        setupAppBarAnimation()
        binding.itemPhone.setEditable(false)

        listOf(
            binding.itemName,
            binding.itemCity,
            binding.itemVk,
            binding.itemInstagram,
            binding.itemStatus
        ).forEach { fieldView ->
            fieldView.onUpdate = ::onFieldUpdate
        }

        binding.itemBirthday.setCustomCallback {
            showDatePicker { date ->
                binding.itemBirthday.setValue(date)
                viewModel.updateBirthday(date)
            }
        }

        binding.btnChangeAvatar.setOnClickListener {
            pickAvatarLauncher.launch(
                PickVisualMediaRequest(ActivityResultContracts.PickVisualMedia.ImageOnly)
            )
        }

        binding.btnLogout.setOnClickListener {
            viewModel.logout()
        }

        viewModel.profileScreenStateFlow.launchAndCollectInStarted { screenState ->
            when {
                screenState.loading -> binding.loadingContainer.root.isVisible = true
                screenState.user != null -> {
                    binding.loadingContainer.root.isVisible = false
                    displayUserData(screenState.user)
                }
            }
        }
    }

    private fun displayUserData(user: User) = with(binding) {
        usernameSmall.text = user.username
        usernameBig.text = user.username
        itemPhone.setValue(user.phone)
        itemName.setValue(user.name)
        itemCity.setValue(user.city)
        itemBirthday.setValue(user.birthday)
        itemVk.setValue(user.vk)
        itemInstagram.setValue(user.instagram)
        itemStatus.setValue(user.status)
        user.avatars?.let {
            it.bigAvatar?.run { binding.avatarBig.showImage(url = this, circleCrop = false) }
            it.miniAvatar?.run { binding.avatarSmall.showImage(url = this) }
        } ?: user.avatar?.run {
            val avatar = toUri()
            binding.avatarBig.showImage(uri = avatar, circleCrop = false)
            binding.avatarSmall.showImage(uri = avatar)
        }
    }

    private fun onFieldUpdate(field: ProfileField, value: String) {
        when (field) {
            ProfileField.NAME -> viewModel.updateName(value)
            ProfileField.BIRTHDAY -> viewModel.updateBirthday(value)
            ProfileField.CITY -> viewModel.updateCity(value)
            ProfileField.VK -> viewModel.updateVk(value)
            ProfileField.INSTAGRAM -> viewModel.updateInstagram(value)
            ProfileField.STATUS -> viewModel.updateStatus(value)
            else -> {}
        }
    }

    private fun setupInsets(view: View) {
        ViewCompat.setOnApplyWindowInsetsListener(view) { view, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            view.setPadding(
                systemBars.left,
                0,
                systemBars.right,
                systemBars.bottom
            )
            return@setOnApplyWindowInsetsListener insets
        }
    }

    private fun onAvatarPicked(uri: Uri) {
        binding.avatarBig.showImage(uri, circleCrop = false)
        binding.avatarSmall.showImage(uri)
        viewModel.uploadAvatar(uri)
    }

    private fun setupAppBarAnimation() {
        binding.appBar.addOnOffsetChangedListener { appBarLayout, verticalOffset ->

            val totalScroll = appBarLayout.totalScrollRange
            val offset = kotlin.math.abs(verticalOffset)

            when {
                offset == 0 -> {
                    if (appBarState != AppBarState.EXPANDED) {
                        onAppBarExpanded()
                        appBarState = AppBarState.EXPANDED
                    }
                }

                offset >= totalScroll -> {
                    if (appBarState != AppBarState.COLLAPSED) {
                        onAppBarCollapsed()
                        appBarState = AppBarState.COLLAPSED
                    }
                }

                else -> {
                    appBarState = AppBarState.IDLE
                }
            }
        }
    }

    private fun onAppBarCollapsed() = with(binding) {
        avatarSmall.apply {
            visibility = View.VISIBLE
            alpha = 0f
            scaleX = 0.6f
            scaleY = 0.6f

            animate()
                .alpha(1f)
                .scaleX(1f)
                .scaleY(1f)
                .setDuration(200)
                .setInterpolator(FastOutSlowInInterpolator())
                .start()
        }

        usernameSmall.apply {
            visibility = View.VISIBLE
            alpha = 0f
            translationX = -16f

            animate()
                .alpha(1f)
                .translationX(0f)
                .setDuration(200)
                .setInterpolator(FastOutSlowInInterpolator())
                .start()
        }
    }

    private fun onAppBarExpanded() = with(binding) {
        avatarSmall.animate()
            .alpha(0f)
            .scaleX(0.6f)
            .scaleY(0.6f)
            .setDuration(150)
            .setInterpolator(FastOutSlowInInterpolator())
            .withEndAction {
                avatarSmall.visibility = View.GONE
            }
            .start()

        usernameSmall.animate()
            .alpha(0f)
            .translationX(-16f)
            .setDuration(150)
            .setInterpolator(FastOutSlowInInterpolator())
            .withEndAction {
                usernameSmall.visibility = View.GONE
            }
            .start()
    }
}