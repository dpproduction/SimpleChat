package com.dpgroup.simplechat.data.mapper

import com.dpgroup.simplechat.domain.api.model.ProfileApiModel
import com.dpgroup.simplechat.domain.model.Avatars
import com.dpgroup.simplechat.domain.model.User

fun ProfileApiModel.toLocalUser(baseUrl: String): User = User(
    id = this.id,
    name = this.name,
    phone = this.phone,
    username = this.username,
    birthday = this.birthday,
    city = this.city,
    vk = this.vk,
    instagram = this.instagram,
    status = this.status,
    avatar = this.avatar,
    last = this.last,
    created = this.created,
    completedTask = this.completedTask,
    avatars = this.avatars?.let {
        Avatars(
            baseUrl + this.avatars.avatar,
            baseUrl + this.avatars.bigAvatar,
            baseUrl + this.avatars.miniAvatar
        )
    }
)