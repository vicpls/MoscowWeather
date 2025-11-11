package com.rs.data

import android.content.Context
import dagger.hilt.android.qualifiers.ApplicationContext
import javax.inject.Inject

interface ICoordinatsProvider{
    val mskCoordinat: String
}

class CoordinatsProvider
@Inject constructor(@ApplicationContext context: Context): ICoordinatsProvider {
    override val mskCoordinat: String by lazy {
        val lat = context.getString(R.string.msk_lat)
        val lon = context.getString(R.string.msk_lon)
        return@lazy context.getString(R.string.coordinates, lat, lon)
    }

}