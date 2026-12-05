package com.example.bitwise_assignment

import android.content.Context
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.setValue

object UserProfileManager {
    var bioStateVersion by mutableIntStateOf(0)
        private set

    var activeProfileId by mutableIntStateOf(0)
        private set

    private const val PREFS_NAME = "user_profile_prefs"
    private const val KEY_ACTIVE_MEMBER_ID = "active_member_id"
    private const val KEY_BIO_PREFIX = "user_bio_"

    fun init(context: Context) {
        val prefs = context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)
        activeProfileId = prefs.getInt(KEY_ACTIVE_MEMBER_ID, 0)
    }

    fun getActiveMember(context: Context): Member {
        val prefs = context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)
        val activeId = prefs.getInt(KEY_ACTIVE_MEMBER_ID, activeProfileId)
        return MemberData.findById(activeId) ?: MemberData.members.first()
    }

    fun setActiveMember(context: Context, memberId: Int) {
        val prefs = context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)
        prefs.edit().putInt(KEY_ACTIVE_MEMBER_ID, memberId).apply()
        activeProfileId = memberId
        bioStateVersion++
    }

    fun setSelectedProfile(context: Context, memberId: Int) {
        setActiveMember(context, memberId)
    }

    fun getBio(context: Context, memberId: Int): String {
        val prefs = context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)
        val savedBio = prefs.getString(KEY_BIO_PREFIX + memberId, null)
        if (!savedBio.isNullOrBlank()) return savedBio
        val member = MemberData.findById(memberId) ?: MemberData.members.first()
        return member.motto
    }

    fun setBio(context: Context, memberId: Int, bio: String) {
        val prefs = context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)
        prefs.edit().putString(KEY_BIO_PREFIX + memberId, bio).apply()
        bioStateVersion++
    }
}
