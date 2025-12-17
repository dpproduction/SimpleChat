package com.dpgroup.simplechat.domain.model

import android.os.Parcelable
import androidx.room.Embedded
import androidx.room.Entity
import androidx.room.Ignore
import androidx.room.PrimaryKey
import kotlinx.parcelize.IgnoredOnParcel
import kotlinx.parcelize.Parcelize

@Parcelize
@Entity(tableName = "users")
data class User(
    @PrimaryKey val id: Long,
    val name: String,
    val username: String,
    val birthday: String?,
    val city: String?,
    val vk: String?,
    val instagram: String?,
    val status: String?,
    val avatar: String?,
    val last: String?,
    val created: String,
    val phone: String?,
    val completedTask: Int?,
    @Embedded(prefix = "avatars_")
    val avatars: Avatars?,
) : Parcelable {
    @Ignore
    @IgnoredOnParcel
    var online: Boolean = false
}

@Parcelize
data class Avatars(
    val avatar: String?,
    val bigAvatar: String?,
    val miniAvatar: String?,
) : Parcelable
