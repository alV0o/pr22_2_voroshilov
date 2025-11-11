package com.example.pr22_1_voroshilov

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import com.spotify.android.appremote.api.ConnectionParams
import com.spotify.android.appremote.api.Connector
import com.spotify.android.appremote.api.SpotifyAppRemote

import com.spotify.protocol.client.Subscription
import com.spotify.protocol.types.PlayerState
import com.spotify.protocol.types.Track


private val clientId = "7ad1d2e87c144bad8cd7c992f6b1b955"
private val redirectUrl = "https://developer.spotify.com"
private var spotifyAppRemote: SpotifyAppRemote? = null

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)


    }
}