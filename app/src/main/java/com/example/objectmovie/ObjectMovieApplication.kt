package com.example.objectmovie

import android.app.Application
import dagger.hilt.android.HiltAndroidApp

@HiltAndroidApp
//  Hilt 의존성 주입을 앱 전체에 활성화하는 어노테이션
class ObjectMovieApplication : Application()
