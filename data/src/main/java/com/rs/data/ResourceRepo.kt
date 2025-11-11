package com.rs.data

import android.content.Context
import androidx.annotation.StringRes
import dagger.hilt.android.qualifiers.ApplicationContext
import jakarta.inject.Singleton
import javax.inject.Inject

interface IResourceRepo{
    fun getString(@StringRes strId: Int): String
    fun getString(@StringRes strId: Int, vararg args: Any): String
}


@Singleton
class ResourceRepo @Inject constructor(@param:ApplicationContext val context: Context )
    : IResourceRepo{

    override fun getString(@StringRes strId: Int) = context.getString(strId)

    override fun getString(
        @StringRes strId: Int,
        vararg args: Any
    ) = context.getString(strId, *args)

}